package Logger2Ejerciciio;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

import base.Calculator;

public class MainLoggerBasic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

    	Logger logger= Logger.getLogger(MainLoggerBasic.class.getName());
    	//2 crear el filehandler apra que los logs vayan al fichero
    	FileHandler fileHandler=null;
    	try {
    		fileHandler=new FileHandler("logs/Calculadora.log",true);
    		fileHandler.setLevel(Level.ALL);
    		fileHandler.setFormatter(new SimpleFormatter());
    		logger.addHandler(fileHandler);
    	}catch(IOException e) {
    		System.out.println("No se pudo crear el fichero de log: "+ e.getMessage());
    		return;
    	}
    	logger.setLevel(Level.ALL);
    	Calculator calc =new Calculator();

	}

}
