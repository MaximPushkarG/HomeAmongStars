import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var planets = PlanetsRepository.getPlanets();
        System.out.println(planets);

        long planetsCount = planets.stream()
                .count();
        Planet theBiggestPlanet = planets.stream()
                .max(Comparator.comparing(Planet::getSize))
                .get();

        Planet theHottestPlanet = planets.stream()
                .max(Comparator.comparing(Planet::getAverageTemperature))
                .get();

        Planet theColdestPlanet = planets.stream()
                .min(Comparator.comparing(Planet::getAverageTemperature))
                .get();

        List<Planet> topTenMostHabitable = planets.stream()
                .filter(planet -> planet.getType().equals(PlanetType.SOLID))
                //.sorted(Comparator.comparing(planet -> (planet.getAverageTemperature() - 15)))
                .sorted(Comparator.comparing((Planet p) -> Math.abs(p.getAverageTemperature() - 15))
                        .thenComparing(Planet::getDistanceFromErth)
                        .thenComparing((Planet p) -> Math.abs(p.getDistanceToStar() - 0.00001581)))
                .limit(10)
                .toList();

        System.out.println("The number of planets: " + planetsCount);
        System.out.println("The biggest planet: " + theBiggestPlanet.getName() + " " + theBiggestPlanet.getSize() + "km.");
        System.out.println("The hottest planet: " + theHottestPlanet.getName() + " " + theHottestPlanet.getAverageTemperature());
        System.out.println("The coldest planet: " + theColdestPlanet.getName() + " " + theColdestPlanet.getAverageTemperature());

        for (int i = 0; i < topTenMostHabitable.size(); i++) {
            var planet = topTenMostHabitable.get(i);
            System.out.println(planet.getName()
                    + " " + planet.getAverageTemperature()
                    + " " + planet.getDistanceFromErth()
                    + " " + planet.getDistanceToStar());
        }
    }
}