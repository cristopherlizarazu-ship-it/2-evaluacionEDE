package base;

import java.io.IOException;
import java.util.logging.*;

public class MainLoggerBasic {
	
    public static void main(String[] args) {

    	//1. crear instanciia Logger
    	Logger logger= Logger.getLogger(MainLoggerBasic.class.getName());
    	//2 evitar duplicado con el logger raiz
    	logger.setUseParentHandlers(false);
    	FileHandler fileHandler=null;
    	try {
    		fileHandler=new FileHandler("./log/ficheroLog.log",true);
    		fileHandler.setLevel(Level.ALL);
    		fileHandler.setFormatter(new SimpleFormatter());
    		logger.addHandler(fileHandler);
    	}catch(IOException e) {
    		System.out.println("No se pudo crear el fichero de log: "+ e.getMessage());
    		return;
    	}
    	//3 crea consoleHandler
    	/*Handler handler=new ConsoleHandler();
    	logger.addHandler(handler);*/
    	//4 definir nivel
    	logger.setLevel(Level.ALL);
    	
    	logger.info("iniciando programa");
    	
    	
    	
    	
              	Calculator calc = new Calculator();
              	
              	logger.info("suma de 3+4");

               	double r1 = calc.add(3, 4);
               	
               	logger.info("resultado sema"+ r1);
               	
              	double r4 = calc.sub(7, 4);
              	
              	logger.info("resta de 7 + 4");
        	double r2 = calc.mul(5, 2);
        	
        	logger.info("resultado resta "+ r4);
        	
//        	try {
        		
        	
               // calc.div(10, 0);
        	//} catch(Arti)
           }
}