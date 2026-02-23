package proyecto;

import java.awt.Component;
import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.*;
import javax.swing.JFileChooser;

public class Proyecto 
{
    public static void main(String[] args) throws FileNotFoundException 
    {
        int vs,k,ts,n,id,v,tp,tn,le;
        JFileChooser abrir = new JFileChooser();
        Component area = null;
        int s = abrir.showOpenDialog(area);
        if(s == JFileChooser.APPROVE_OPTION)
        {
            try
            {
                //  Aperturamos el archivo entrada.in con los datos de los 
                //  clientes y los servidores
                File archivo = abrir.getSelectedFile();
                FileReader fr = new FileReader(archivo);
                BufferedReader br = new BufferedReader(fr);
                
                //  Tomamos los datos del servidor y lo creamos
                String datos_servidor = br.readLine();
                StringTokenizer tokens = new StringTokenizer(datos_servidor);
                vs = Integer.parseInt(tokens.nextToken());
                k = Integer.parseInt(tokens.nextToken());
                ts = Integer.parseInt(tokens.nextToken());
                n = Integer.parseInt(tokens.nextToken());
                servidor server = new servidor(vs,k,ts,n,false);
                
                //  Creamos los clientes que se conectan
                cliente [] clientes = new cliente[n];
                String datos_cliente;        
               
                //  Inicializamos a los n clientes que se conectan
                for(int i=0;i<n;i++)
                {
                     datos_cliente= br.readLine();
                     tokens = new StringTokenizer(datos_cliente);
                     id = Integer.parseInt(tokens.nextToken());
                     v = Integer.parseInt(tokens.nextToken());
                     tp = Integer.parseInt(tokens.nextToken());
                     tn = Integer.parseInt(tokens.nextToken());
                     le = Integer.parseInt(tokens.nextToken());
                     clientes[i] = new cliente(id,v,tp,tn,le,server);
                }
                
                 // Iniciamos los hilos de los clientes
                for(int i=0;i<n;i++){clientes[i].start();}
                server.start();
                
            }catch (IOException ex) {Logger.getLogger(Proyecto.class.getName()).log(Level.SEVERE, null, ex);}
        }
    }   
}
