import java.io.Serializable;

public class HolidayRequest implements Serializable{
    String id;
    String name;
    String reason;
    String details;
    String date;
    int check;

    HolidayRequest(String id, String name, String reason, String details, String date) {
        this.id = id;
        this.name = name;
        this.reason = reason;
        this.details = details;
        this.date = date;
        check = -1;
    }

    @Override
    public String toString() {
        String check= "No Response";
        switch (this.check) {
            case 1:
            check = "Accepted";
                break;
            case 0:
            check = "Rejected";
                break;
        }
        return "ID: " + id + " || " + "Name: " + name + " || " + "Reason: " + reason + " || " + "Details: " + details
                + " || " + "Date: " + date + " || " + "Check: " + check;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getReason() {
        return reason;
    }

    public String getDetails() {
        return details;
    }

    public String getDate() {
        return date;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getId() {
        return id;
    }
    public int getCheck() {
        return check;
    }
    public void setCheck(int check) {
        this.check = check;
    }

}
