public abstract class AbstractOperation
{
    protected MathExpressionOperationEnum enumOperation;

    public MathExpressionOperationEnum getOperation()
    {
        return this.enumOperation;
    }

    abstract public Double execute(Double operand1, Double operand2);
}
