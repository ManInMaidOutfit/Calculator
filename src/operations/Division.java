package operations;

public class Division implements Operation
{
    @Override
    public double execute(double a, double b) 
    {
        if(b != 0)
        {
            return a / b;
        }
        else
        {
            throw IllegalArgumentException();
        }
        return a / b;
    }
    
    @Override
    public String getSymbol() 
    {
        return "/";
    }
}