
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;

enum Move
{
    UP,
    DOWN,
    RIGHT,
    LEFT
}
        
abstract class Battlefield 
{
    protected char mMap[][]; 
    protected int mMapSize;
     
    public Battlefield(String path)
    {
        loadFile(path);
    }
    
    public int getMapSize()
    {
        return mMapSize;
    }
    
    public char[][] getMap()
    {
        return mMap;
    }
    
    protected abstract void loadFile(String path);
    
    protected abstract void movePlayer(Move m);
    
    protected abstract String getLabelInfo();
    
    //protected abstract void forceSpeed();
}

class CanvasTable extends Canvas 
{
   private static final int IMG_SIZE =  40;
   private static final int IMG_NUM  =  7;
   
   private Battlefield mBattlefield;
   private int mMapSize;
   private boolean mIsJedi;
   private Image [] mImages;
   
   public CanvasTable(Battlefield battlefield, boolean isJedi)
   {
       super();    
       mBattlefield = battlefield;
       mMapSize = mBattlefield.getMapSize();
       mIsJedi = isJedi;
       mImages = new Image [IMG_NUM];
       
       mImages[0] = Toolkit.getDefaultToolkit().getImage("build/classes/resources/wall.jpg");      
       mImages[1] = Toolkit.getDefaultToolkit().getImage("build/classes/resources/floor.jpg");   
       mImages[2] = Toolkit.getDefaultToolkit().getImage("build/classes/resources/jedi.jpg");  
       mImages[3] = Toolkit.getDefaultToolkit().getImage("build/classes/resources/sith.jpg");   
       mImages[4] = Toolkit.getDefaultToolkit().getImage("build/classes/resources/jedi_ls.jpg");  
       mImages[5] = Toolkit.getDefaultToolkit().getImage("build/classes/resources/sith_ls.jpg");  
       mImages[6] = Toolkit.getDefaultToolkit().getImage("build/classes/resources/holocrom.jpg");  
   }
 
   @Override
   public void update(Graphics gDevice)
   {
       paint(gDevice);
   }
 
   @Override
   public void paint(Graphics gDevice)
   {
       Image selImage;
       int x,y;
       
       char [][] map = mBattlefield.getMap();
       
       for(int i = 0; i < mMapSize; i++)
       {
            for(int j = 0; j < mMapSize; j++)
            {
                x = j * IMG_SIZE;                                          
                y = i * IMG_SIZE;                                                          
                
                if(map[i][j]=='#') 
                    selImage = mImages[0];
                else if(map[i][j]=='.') 
                    selImage = mImages[1];
                else if(map[i][j]=='E') 
                    selImage = (mIsJedi)? mImages[3]:mImages[2];
                else if(map[i][j]=='P') 
                    selImage = (mIsJedi)? mImages[2]:mImages[3]; 
                else if(map[i][j]=='S') 
                    selImage = (mIsJedi)? mImages[4]:mImages[5]; 
                else  
                    selImage = mImages[6];
                
                gDevice.drawImage(selImage,x,y,null); 
            }
       }
   }
}

class Frame extends java.awt.Frame
{
    private static final int IMG_SIZE = 40;
    
    private Battlefield mBattlefield;
    private java.awt.Canvas mCanvas; 
    private java.awt.Button mExitButton;
    private boolean mIsJedi;
    protected java.awt.Label mInfoLabel;
    
    public Frame(Battlefield battlefield, boolean isJedi) 
    {	
        mBattlefield = battlefield;
        mIsJedi = isJedi;
        initComponents();        
    }	

    public void render()
    {
        mInfoLabel.setText(mBattlefield.getLabelInfo());
        mCanvas.repaint();
    }    
    
    private void initComponents() 
    {
        mCanvas     = new CanvasTable(mBattlefield, mIsJedi);   
        mExitButton = new java.awt.Button();  
        mInfoLabel  = new java.awt.Label();
        
        setTitle("Star Wars The Old Republic");
        setResizable(false);
        
        addWindowListener(new java.awt.event.WindowAdapter() 
        {
            @Override
            public void windowClosing(java.awt.event.WindowEvent evt) 
            {
                exitForm(evt);
            }
        });
        
        mCanvas.addKeyListener(new java.awt.event.KeyAdapter() 
        {
            @Override
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                canvasKeyPressed(evt);
            }
        });

        int size = IMG_SIZE * mBattlefield.getMapSize();
        mCanvas.setSize(size, size);     
        
        add(mCanvas, java.awt.BorderLayout.NORTH); 
        
        mExitButton.setLabel("Exit");                 
        mExitButton.addActionListener(new java.awt.event.ActionListener() 
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) 
            {
                exitButtonActionPerformed(evt);
            }
        });
        
        add(mExitButton, java.awt.BorderLayout.SOUTH); 
        
        mInfoLabel.setBackground(new Color(185,153,104));
        mInfoLabel.setForeground(Color.white);
        mInfoLabel.setFont(new java.awt.Font("Dialog", 0, 12));
        
        add(mInfoLabel, java.awt.BorderLayout.CENTER);
        
        addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(java.awt.event.KeyEvent evt) 
            {
                canvasKeyPressed(evt);
            }
        });

        mExitButton.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(java.awt.event.KeyEvent evt) 
            {
                canvasKeyPressed(evt);
            }
        });
        
        pack(); 
        
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation(dim.width/2-this.getSize().width/2, dim.height/2-this.getSize().height/2);
    }

    private void canvasKeyPressed(java.awt.event.KeyEvent evt) 
    { 
        switch(evt.getKeyCode())              
        {
            case java.awt.event.KeyEvent.VK_LEFT:   
                mBattlefield.movePlayer(Move.LEFT);
            break;
                
            case java.awt.event.KeyEvent.VK_RIGHT:   
                mBattlefield.movePlayer(Move.RIGHT);
            break;
                
            case java.awt.event.KeyEvent.VK_UP:   
                mBattlefield.movePlayer(Move.UP);
            break;
            
            case java.awt.event.KeyEvent.VK_DOWN:   
                mBattlefield.movePlayer(Move.DOWN);
            break;
            
            //If you're a Jedi do something
            case java.awt.event.KeyEvent.VK_Q:   
                //mBattlefield.forceSpeed();
            break;
        }
    }
    
    private void exitButtonActionPerformed(java.awt.event.ActionEvent evt) 
    {
        System.exit(0);  
    }
    
    private void exitForm(java.awt.event.WindowEvent evt) 
    {
        System.exit(0);
    }
}