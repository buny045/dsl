package CalcApp;

public interface CalcOperations 
{
  float sum (float a, float b);
  float sub (float a, float b);
  float mul (float a, float b);
  float div (float a, float b) throws CalcApp.CalcPackage.DivisionByZero;
}
