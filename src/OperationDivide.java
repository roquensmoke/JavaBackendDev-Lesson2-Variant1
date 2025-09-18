public class OperationDivide extends AbstractOperation
{
    public OperationDivide()
    {
        this.enumOperation = MathExpressionOperationEnum.DIVIDE;
    }

    @Override
    public Double execute(Double operand1, Double operand2)
    {
        return operand1 / operand2;
    }
}
