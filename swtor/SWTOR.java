
import java.awt.Toolkit;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

class BattlefieldExt extends Battlefield 
{
    private int mPlayerPosi, mPlayerPosj;
    
    public BattlefieldExt(String path) 
    {
        super(path);
        initPos();
    }
    
    private void initPos()
    {
        for (int i = 0; i < mMapSize; i++)
        {
            for (int j = 0; j < mMapSize; j++)
            {
                if (mMap[i][j] == 'P')
                {
                    mPlayerPosi = i;
                    mPlayerPosj = j;
                }
            }
        }
    }
    
    @Override
    protected void loadFile(String path)
    {
        try
        {
            Scanner sc = new Scanner(new FileReader(path));
            mMapSize = sc.nextInt(); 
            mMap = new char[mMapSize][mMapSize]; 

            //Read the rest of the data here
            
            sc.nextLine();
	 
            for(int i = 0; i < mMapSize; i++)                                         
            {
                String s = sc.nextLine();
                
                for(int j = 0; j < mMapSize; j++) 
                {
                    mMap[i][j] = s.charAt(j);
                }               
            }
         }catch(IOException io)                
         {
            System.out.println("Error loading the file: " + path);
         }
    }
    
        
    @Override
    protected void movePlayer(Move m)
    {
        int playerPosi, playerPosj;
        playerPosi = mPlayerPosi;
        playerPosj = mPlayerPosj;
        
        switch(m)
        {
            case UP:
                 playerPosi--;
            break;
                
            case DOWN:
                playerPosi++;
            break;
                
            case RIGHT:
                playerPosj++;
            break;
                
            case LEFT:
                playerPosj--;
            break;
        }
        
        if (playerPosi<mMapSize && playerPosj<mMapSize && playerPosi>=0 && playerPosj>=0)
        {
            mMap[playerPosi][playerPosj]   = 'P';
            mMap[mPlayerPosi][mPlayerPosj] = '.';
            
            mPlayerPosi = playerPosi;
            mPlayerPosj = playerPosj;
        }else
        {
            Toolkit.getDefaultToolkit().beep();
        }
    }
    
    //protected void forceSpeed()
    {
        
    }
    
    @Override
    protected String getLabelInfo()
    {
        return "Number of lives: 3";
    }
}

public class SWTOR 
{
    public static void main(String[] args) 
    {
        BattlefieldExt b = new BattlefieldExt("build/classes/resources/battleground.in"); 
        elegirBando caracter = new elegirBando();
        caracter.setVisible(true);
        boolean isJedi=caracter.esJedi;
        Frame f = new Frame (b,isJedi);
        f.show();
        while(true){f.render();}
    }
}
