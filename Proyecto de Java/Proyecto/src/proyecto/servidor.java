package proyecto;

public class servidor 
{
    // Atributos de la clase Servidor
    private int versionServer;             //   Version que maneja el servidor
    private final int maxUpgrade;          //   Cantidad maxima de actualizaciones
    private final int tiempoServidor;      //   Tiempo que le toma al server actualizarse   
    
    //  Metodos get de la clase servidor
    public int getVersion(){return versionServer;}
    public int getMaxUp(){return maxUpgrade;}
    public int getTiempoS(){return tiempoServidor;}
    
    //  Metodos set de la clase servidor
    public void setVersion(int myver){this.versionServer = myver;}
    
    //  Constructor por defecto de la clase servidor
    public servidor()
    {
        this.versionServer = 0;
        this.maxUpgrade = 0;
        this.tiempoServidor = 0;
    }
    
    // Constructor por parametros de la clase servidor
    public servidor(int ver,int kup, int tiempos)
    {
        this.versionServer = ver;
        this.maxUpgrade = kup;
        this.tiempoServidor = tiempos;
    }
}
