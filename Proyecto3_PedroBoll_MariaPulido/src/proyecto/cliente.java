package proyecto;

import java.io.IOException;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;


public class cliente extends Thread
{
    //  Atributos de la clase
    private int idCliente;                     //  Id del cliente del navegador
    private int versionCliente;                //  Version del navegador
    private final int tiempoPregunta;         //  Tiempo en hacer pregunta al server
    private final int tiempoNavegacion;       //  Tiempo de navegacion del cliente
    private final int maxError;         //  Cantidad limite de errores
    public servidor server;
    
    //  Metodos get
    public int getIdCliente(){return idCliente;}
    public int getVersion(){return versionCliente;}
    public int getTiempoP(){return tiempoPregunta;}
    public int getTiempoN(){return tiempoNavegacion;}
    public int getMaxError(){return maxError;}
    
   //   Metodos Set
    public void setVersion(int myversion){this.versionCliente = myversion;}
    
   //   Constructor de la clase por defecto
   public cliente()
   {
       this.idCliente = 0;
       this.versionCliente = 0;
       this.tiempoPregunta = 0;
       this.tiempoNavegacion = 0;
       this.maxError = 0;
       this.server = null;
   }
   
   //   Constructor por argumento
   public cliente(int myid,int ver, int tp,int tn, int le, servidor server)
   {
       this.idCliente = myid;
       this.versionCliente = ver;
       this.tiempoPregunta = tp;
       this.tiempoNavegacion = tn;
       this.maxError = le;
       this.server=server;
   }
   
   //   Metodo que retorna el mensaje de un error al azar
   public String error()
   {
       Random rand = new Random();
       int i= rand.nextInt(3)+1;
       String er = "";
       switch(i)
       {
           case 1: er = "La pagina no pudo ser cargada";
               break;
           case 2: er = "No hay conexion";
               break;
           case 3: er = "El navegador no responde"; 
               break;
           default:
               break;
       }
       return "<T1,"+this.idCliente+","+er+">\n";
   }
   
   //   Metodo que retorna el mensaje de pedido de actualizacion
   public String solicitarActualizacion()
   {
       return "<T2,"+this.idCliente+",Solicito una actualizacion de version>\n";
   }
   
   //   Metodo que retorna el mensaje de actualizacion realizada
   public String actualiazacionCompletada()
   {
       return "<T3,"+this.idCliente+",Se realizo una actualizacion de version>\n";
   }
   
        
   //   Metodo del run del cliente
   public void run()
   {
       /*       System.out.println("comenzo el cliente "+idCliente+"\n");*/
       int segundosNav = this.tiempoNavegacion*1000;
       int segundosPre = this.tiempoNavegacion*1000;
       int verActual = versionCliente;
       int num_error;
       int numUp;
       num_error = numUp = 0;
       while(true)
       {    
           //   Tiempo de navegacion
           try{Thread.sleep(segundosNav-segundosPre);}  // Tiempo de navegacion
           catch(InterruptedException ex){Thread.currentThread().interrupt();}
         
           // Pregunto por actualizacion de version   
           String pregunta = this.solicitarActualizacion();
           setVersion(server.enviarPregunta(idCliente,pregunta,versionCliente));
           if(getVersion() > verActual)
           {
               numUp++;
               verActual=getVersion();
               String actualizado = this.actualiazacionCompletada();
               try {server.escribirEstadistica(actualizado);} catch (IOException ex) {}
           }
           
           //   Tiempo de error
           try{Thread.sleep(segundosPre);}  // Tiempo de navegacion
           catch(InterruptedException ex){Thread.currentThread().interrupt();}
           
           //   Ocurre un error y se genera la pregunta
           String error = this.error();
           num_error++;
           server.clientesEr[idCliente-1]++;
           try {
               server.escribirEstadistica(error);
           } catch (IOException ex) {
               Logger.getLogger(cliente.class.getName()).log(Level.SEVERE, null, ex);
           }
           if(num_error == maxError)
           {
                setVersion(server.enviarError(idCliente,versionCliente));
                if(getVersion() > verActual)
                {
                    verActual=getVersion();
                    numUp++;
                    String actualizado = this.actualiazacionCompletada();
                    try {server.escribirEstadistica(actualizado);} catch (IOException ex) {}
                    num_error=0;
                }
           }
           //if()
       }
   }
}
