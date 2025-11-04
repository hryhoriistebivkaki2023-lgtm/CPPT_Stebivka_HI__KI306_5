package KI306.Stebivka.Lab5;


/**
 * Class <code>CalcException</code> more precises ArithmeticException
 * @author Stebivka Hryhorii
 * @version 1.0
 */
class CalcException extends ArithmeticException
{
    public CalcException(){}

    public CalcException(String cause)
    {
        super(cause);
    }
}