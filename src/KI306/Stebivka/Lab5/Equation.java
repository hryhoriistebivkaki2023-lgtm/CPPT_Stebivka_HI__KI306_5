package KI306.Stebivka.Lab5;

/**
 * Class <code>Equations</code> implements method for y=1/sin(x)) expression
 * calculation
 * @author Stebivka Hryhorii
 * @version 1.0
 */
class Equation
{
    /**
     * Method calculates the y=1/sin(x) expression
     * @param <code>x</code> Angle in degrees
     * @throws CalcException
     */
    public double calculate_Equation(double x) throws CalcException
    {
        double y, rad;
        rad = x * Math.PI / 180.0;

        try
        {
            y = (1 / Math.sin(rad));
            // Якщо результат не є числом, то генеруємо виключення
            if (Double.isNaN(y) || y==Double.NEGATIVE_INFINITY || y==Double.POSITIVE_INFINITY || rad % Math.PI == 0 )
                throw new ArithmeticException();
        }
        catch (ArithmeticException ex)
        {
// створимо виключення вищого рівня з поясненням причини
/** Причини помилки: х == 0; I якщо rad при ділені на пі не дає остачі */
            if (x == 0)
                throw new CalcException("Exception reason: x == 0");
            else if (0 == rad % Math.PI || 0 == rad % -Math.PI)
                throw new CalcException("Exception reason: Illegal value of X for sinus calculation");
            else
                throw new CalcException("Unknown reason of the exception during exception calculation");
        }

        return y;
    }
}