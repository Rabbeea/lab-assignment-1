public class Date {

    private int day;
    private int month;
    private int year;

    // Parameterized constructor
    public Date(int day, int month, int year){
        this.day = day;
        this.month = month;
        this.year = year;
    }

    // Copy constructor
    public Date(Date d){
        this.day = d.day;
        this.month = d.month;
        this.year = d.year;
    }

    // Getters
    public int getDay(){
        return day;
    }

    public int getMonth(){
        return month;
    }

    public int getYear(){
        return year;
    }

    // Setters
    public void setDay(int day){
        this.day = day;
    }

    public void setMonth(int month){
        this.month = month;
    }

    public void setYear(int year){
        this.year = year;
    }

    // toString
    public String toString(){
        return day + "/" + month + "/" + year;
    }

    // equals

    public boolean equals(Date d){
        if(this.day == d.day && this.month == d.month && this.year == d.year)
            return true;
        else
            return false;
    }
}