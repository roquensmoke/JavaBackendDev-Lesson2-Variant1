public class OperationSubtract extends AbstractOperation
{
    public OperationSubtract()
    {
        this.enumOperation = MathExpressionOperationEnum.SUBTRACT;
    }

    @Override
    public Double execute(Double operand1, Double operand2)
    {
        return operand1 - operand2;
    }
}
