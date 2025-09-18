public class MathExpressionService
{
    protected String expression;
    protected String lastError = "";
    protected boolean bValidated = false;
    protected MathExpressionErrorEnum enumError;
    protected AbstractOperation obOperation;
    protected Double[] arArgs;

    public MathExpressionService(String expression)
    {
        this.expression = expression.trim();
        this.arArgs = new Double[]{null, null};
        this.parse().validate();
    }

    protected MathExpressionService parse()
    {
        if (!this.checkExpressionByRegex()) {
            return this;
        }

        int operationPosition = -1;
        if (this.expression.contains("+")) {
            this.obOperation = new OperationAdd();
            operationPosition = this.expression.indexOf("+");
        }
        if (this.expression.contains("-")) {
            this.obOperation = new OperationSubtract();
            operationPosition = this.expression.indexOf("-");
        }
        if (this.expression.contains("*")) {
            this.obOperation = new OperationMultiply();
            operationPosition = this.expression.indexOf("*");
        }
        if (this.expression.contains("/")) {
            this.obOperation = new OperationDivide();
            operationPosition = this.expression.indexOf("/");
        }
        var operand1 = this.expression.substring(0, operationPosition).trim();
        var operand2 = this.expression.substring(operationPosition + 1).trim();
        try {
            this.arArgs[0] = Double.parseDouble(operand1);
        } catch (Exception _) {}
        try {
            this.arArgs[1] = Double.parseDouble(operand2);
        } catch (Exception _) {}

        return this;
    }

    protected boolean checkExpressionByRegex()
    {
        return this.expression.matches("^(\\d+(\\.\\d+)?\\s*)?[+\\-*/](\\s*\\d+(\\.\\d+)?)?$");
    }

    protected MathExpressionService validate()
    {
        this.enumError = MathExpressionErrorEnum.NO_ERROR;

        if (!this.checkExpressionByRegex()) {
            this.enumError = MathExpressionErrorEnum.INCORRECT_EXPRESSION;
        } else if (
            this.obOperation == null
            || this.obOperation.getOperation() == MathExpressionOperationEnum.NO_OPERATION
        ) {
            this.enumError = MathExpressionErrorEnum.NO_OPERATION;
        } else if (this.arArgs[0] == null) {
            this.enumError = MathExpressionErrorEnum.NO_FIRST_ARGUMENT;
        } else if (this.arArgs[1] == null) {
            this.enumError = MathExpressionErrorEnum.NO_SECOND_ARGUMENT;
        } else if (this.arArgs[1] == 0 && this.obOperation.getOperation() == MathExpressionOperationEnum.DIVIDE) {
            this.enumError = MathExpressionErrorEnum.DIVISION_BY_ZERO;
        }

        this.lastError = this.enumError.getTitle();
        this.bValidated = this.lastError.isEmpty();
        return this;
    }

    public boolean getValidated()
    {
        return bValidated;
    }

    public String getLastError()
    {
        return this.lastError;
    }

    public double calculate()
    {
        if (this.bValidated) {
            return this.obOperation.execute(this.arArgs[0], this.arArgs[1]);
        }
        return 0;
    }

    @Override
    public String toString()
    {
        if (this.bValidated) {
            return this.arArgs[0] + this.obOperation.getOperation().getPresentation() + this.arArgs[1];
        }
        return "Ошибка";
    }
}
