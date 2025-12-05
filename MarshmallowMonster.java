public class MarshmallowMonster{
    private int arms;
    private int eyes;
    private int buttons;
    private String name;

    public MarshmallowMonster(int a, int e, int b, String n){
        arms = a;
        buttons =b;
        eyes = e;
        name = n;
    }
    public MarshmallowMonster(){
        arms = 0;
        buttons = 0;
        eyes = 0;
        name = "";
    }
    public void setArms(int a){
        arms = a;
    }
    public void setButtons(int b){
        buttons = b;
    }
    public void setEyes(int e){
        eyes = e;
    }
    public void setName(String n){
        name = n;
    }

    public int getArms(){
        return arms;
    }
    public int getButtons(){
        return buttons;
    }
    public int getEyes(){
        return eyes;
    }
    public String getName(){
        return name;
    }
    
}