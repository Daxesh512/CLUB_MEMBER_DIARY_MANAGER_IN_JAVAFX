package loginapp;


public enum option {
    Admin, Member;
    private option(){}
    public String value(){
        return name();
    }
    public static option fromvalue(String v){
        return valueOf(v);
    }
}
