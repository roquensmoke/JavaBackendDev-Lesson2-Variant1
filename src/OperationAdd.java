public class OperationAdd extends AbstractOperation
{
    public OperationAdd()
    {
        this.enumOperation = MathExpressionOperationEnum.ADD;
    }

    @Override
    public Double execute(Double operand1, Double operand2)
    {
        return operand1 + operand2;
    }
}
