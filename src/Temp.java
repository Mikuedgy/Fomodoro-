import javax.swing.Timer;
import java.awt.event.ActionListener;

public class Temp {

    private int work;
    private int pause;
    private int longpause;
    
    private int totalwork;
    private int totalpause;

    private int pomo_count; // (1-4)
    private int mega_pomo_count;

    private int resec;
    private Timer clock;
    private Ruler ruler;

    private String state;

//Builder
    public Temp (){

        this.work = 30*60;
        this.pause = 5*60;
        this.longpause = 15*60;

        this.totalwork = 0;
        this.totalpause = 0;

        this.pomo_count = 0;
        this.mega_pomo_count = 0;

        this.state = "work";
        this.resec = 0;
        this.clock = new Timer(1000, e -> clockTick());

    }
//Methods

    private void clockTick(){
        resec --;

        if (ruler != null){
            ruler.update(resec);
        }

        if (resec == 0 && state.equals("work")){

            clock.stop(); 
            pomo_count ++;//Increase

                if (pomo_count == 4){
                    startLongpause();
                }else{
                    startPause();
                }

        }

        if (resec == 0 && (state.equals ("pause") || state.equals("longpause"))){

            clock.stop();

            if (pomo_count == 4){

                mega_pomo_count ++;
                pomo_count = 0;
            }
            
            startWork();
        }


    }

    private void startCount(int sec){
        this.resec = sec;
        this.clock.start();
    }

    public void startWork(){
        state = "work";
        startCount(work);
    }

     public void startPause(){
         state = "pause";
        startCount(pause);
    }

     public void startLongpause(){
         state = "longpause";
        startCount(longpause);
    }
    


//Setter
    public void setRuler(Ruler r){
        this.ruler = r;
    }

}
