import java.util.Date;

public class GeometricObject {
    private String color;
    private boolean filled;
    private Date dateCreated;

    public GeometricObject(){
        this.color = "white";
        this.filled = false;
        this.dateCreated = new Date();
    }

    public GeometricObject(String color, boolean filled){
        this.color = color;
        this.filled = filled;
    }

    public String getColor(){
        return color;
    }

    public void setColor(String color){
        this.color = color;
    }

    public boolean isFilled(){
        return filled;
    }

    public void setFilled(boolean filled){
        this.filled  = filled;
    }

    public Date getDateCreated(){
        return dateCreated;
    }

    @Override
    public String toString(){
        return String.format("Soy una figura de color: %s, \n llena: %b \n creada el : %s",this.color,this.filled,this.dateCreated);
    }


}



