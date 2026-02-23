package proyecto;

import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class servidor extends Thread
{
    // Atributos de la clase Servidor
    private int versionServer;             //   Version que maneja el servidor
    private final int maxUpgrade;          //   Cantidad maxima de actualizaciones
    private final int tiempoServidor;      //   Tiempo que le toma al server actualizarse   
    private final int cantClientes;        //   Cantidad de clientes
    public boolean actualizando;
    public int clientesUp[];
    public int clientesEr[];
    public File fichero = new File("estadisticas.txt");
    
    //  Metodos get de la clase servidor
    public int getVersion(){return versionServer;}
    public int getMaxUp(){return maxUpgrade;}
    public int getTiempoS(){return tiempoServidor;}
    public int getClientes(){return cantClientes;}
    
    //  Metodos set de la clase servidor
    public void setVersion(int myver){this.versionServer = myver;}
    
    //  Constructor por defecto de la clase servidor
    public servidor()
    {
        this.versionServer = 0;
        this.maxUpgrade = 0;
        this.tiempoServidor = 0;
        this.cantClientes = 0;
        this.actualizando = false;
        this.clientesUp = new int[0];
        this.clientesEr = new int[0];
    }
    
    // Constructor por parametros de la clase servidor
    public servidor(int ver,int kup, int tiempos,int clientes,boolean upgrade)
    {
        this.versionServer = ver;
        this.maxUpgrade = kup;
        this.tiempoServidor = tiempos;
        this.cantClientes = clientes;
        this.actualizando = upgrade;
        this.clientesUp = new int[clientes];
        this.clientesEr = new int[clientes];
    }
    
    // metodod del monitor para escribir la estadistica del log
    public synchronized void escribirEstadistica(String linea) throws IOException
    {
        while(actualizando)
        {
            try {this.wait();} catch (InterruptedException ex) {}
        }
        //System.out.println(linea);
        //File fichero = new File("estadisticas.txt");
        try
        {
            FileWriter w = new FileWriter(fichero);
            BufferedWriter bw = new BufferedWriter(w);
            bw.write(linea);
        }catch(IOException e){}
        this.notify();
    }
   
    // metodo del monitor que recibe una peticion de actualizar y retorna la version
    public synchronized int enviarPregunta(int id,String mensaje,int verCliente)
    {
        while(actualizando)
        {    
            try {this.wait();} catch (InterruptedException ex) {}
        }
        try
        {
            FileWriter w = new FileWriter(fichero);
            BufferedWriter bw = new BufferedWriter(w);
            bw.write(mensaje);
        }catch(IOException e){}
        //System.out.println(mensaje);
        int res = versionServer-verCliente;
        if(res !=0 )
        {
            clientesUp[id-1]++;
            return verCliente+res;
        }else
        {
            return verCliente;
        }
    }
    
    // metodo del monitor que recibe un error y retorna la version correspondiente
    public synchronized int enviarError(int id, int verCliente)
    {
       while(actualizando)
       {
           try {this.wait();} catch (InterruptedException ex) {}
       }
       //System.out.println("entre");
       //clientesEr[id-1]=clientesEr[id-1]+1;
       int res = versionServer-verCliente;
       if(res !=0 )
       {
           clientesUp[id-1]++;
           return verCliente+res;
       }
       else
       {
           return verCliente;
       }
    }
    

    public synchronized final void imprimirSalida() throws IOException
    {
        String salida;
        int totalErrores = 0;
        int totalUp= 0;
        File archivo = new File("salida.out");
        try
        {
            FileWriter w = new FileWriter(archivo);
            try (BufferedWriter bw = new BufferedWriter(w)) {
                for(int i=0;i<cantClientes;i++)
                {
                    salida = (i+1)+": Numero de errores = "+clientesEr[i]+" : Numero de actualizaciones = "+clientesUp[i]+"\n";
                    bw.write(salida);
                    //System.out.println(salida);
                    // imprimo por archivo el string salida
                }
                for(int i=0;i<cantClientes;i++){totalErrores+=clientesEr[i];}
                for(int i=0;i<cantClientes;i++){totalUp+=clientesUp[i];}
                salida = "Numero total de errores = "+totalErrores+"\n";
                bw.write(salida);
                //System.out.println(salida);
                // imprimo la salida en el archivo
                salida = "Numero total de actualizaciones = "+totalUp+"\n";
                bw.write(salida);
                //System.out.println(salida);
                //  imprimo esto tambien al archivo de salida
            }
            System.exit(0);
        }catch(IOException e){}
    }
    
    public synchronized void upgradeServer() throws IOException
    {
        actualizando = true;
        if(versionServer < maxUpgrade){versionServer++;}
        else{imprimirSalida();}
        actualizando = false; 
        this.notify();
    }
    
    // metodo run del servidor
    public void run()
    {
        int tiempoServer = tiempoServidor*1000;  
        while(true)
        {   
            try 
            {
                Thread.sleep(tiempoServer);
            } catch (InterruptedException ex)
            {Logger.getLogger(servidor.class.getName()).log(Level.SEVERE, null, ex);}
            try {
                upgradeServer();
            } catch (IOException ex) {
                Logger.getLogger(servidor.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
}
