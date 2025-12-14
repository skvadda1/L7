class Student{
    private String name;
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
}
class L7_activity1{
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("Sathvik @Codingal");
        System.out.println(s.getName());
    }
}