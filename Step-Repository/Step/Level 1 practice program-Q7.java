class volume_of_earth {
    public static void main(String[] args){
        double radius_km = 6378;
        double radius_miles = 6378/1.6f;
        double volume_km = (4.0f/3.0f) * 3.14f * (radius_km * radius_km * radius_km);
        double volume_miles = (4.0f/3.0f) * 3.14f * (radius_miles * radius_miles * radius_miles);
        System.out.printf("The volume of earth in cubic kilometers is %.3f and cubic miles is %.3f", volume_km, volume_miles);
        
    }
}