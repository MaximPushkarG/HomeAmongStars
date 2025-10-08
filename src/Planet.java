public class Planet {

    String name;
    int size;
    double distanceToStar;
    int averageTemperature;
    PlanetType type;
    double distanceFromErth;

    public Planet(String name, int size, double distanceToStar, int averageTemperature, PlanetType type, double distanceFromErth) {
        this.name = name;
        this.size = size;
        this.distanceToStar = distanceToStar;
        this.averageTemperature = averageTemperature;
        this.type = type;
        this.distanceFromErth = distanceFromErth;
    }

    public String getName() {
        return name;
    }

    public int getSize() {
        return size;
    }

    public double getDistanceToStar() {
        return distanceToStar;
    }

    public int getAverageTemperature() {
        return averageTemperature;
    }

    public PlanetType getType() {
        return type;
    }

    public double getDistanceFromErth() {
        return distanceFromErth;
    }
}
