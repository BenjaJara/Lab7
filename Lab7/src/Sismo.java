public class Sismo {
    private String region;
    private String epicentro;
    private Float magnitud;

    public Sismo(String region, String epicentro, Float magnitud) {
        this.region = region;
        this.epicentro = epicentro;
        this.magnitud = magnitud;
    }

    @Override
    public String toString() {
        return "Sismo [Región=" + region + ", Epicentro=" + epicentro + ", Magnitud=" + magnitud + "]";
    }
}