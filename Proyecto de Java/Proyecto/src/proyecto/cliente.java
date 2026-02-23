package proyecto;

public class cliente 
{
    //  Atributos de la clase
    private int idCliente;                     //  Id del cliente del navegador
    private int versionCliente;                //  Version del navegador
    private final int tiempoPregunta;         //  Tiempo en hacer pregunta al server
    private final int tiempoNavegacion;       //  Tiempo de navegacion del cliente
    private final int maxError;         //  Cantidad limite de errores
    
    //  Metodos get
    public int getId(){return idCliente;}
    public int getVersion(){return versionCliente;}
    public int getTiempoP(){return tiempoPregunta;}
    public int getTiempoN(){return tiempoNavegacion;}
    public int getMaxError(){return maxError;}
    
   //   Metodos Set
    public void setId(int myid){this.idCliente = myid;}
    public void setVersion(int myversion){this.versionCliente = myversion;}
    
   //   Constructor de la clase por defecto
   public cliente()
   {
       this.idCliente = 0;
       this.versionCliente = 0;
       this.tiempoPregunta = 0;
       this.tiempoNavegacion = 0;
       this.maxError = 0;
   }
   
   //   Constructor por argumento
   public cliente(int myid,int ver, int tp,int tn, int le)
   {
       this.idCliente = myid;
       this.versionCliente = ver;
       this.tiempoPregunta = tp;
       this.tiempoNavegacion = tn;
       this.maxError = le;
   }
   
   //   Metodo del cliente
}
