package co.sena.ganaderia.modelo;

/** Representa un animal registrado en el sistema ganadero. */
public class Animal {
    private int id;
    private String identificacion;
    private String raza;
    private String sexo;
    private String fechaNacimiento;

    public Animal() { }

    public Animal(int id, String identificacion, String raza, String sexo, String fechaNacimiento) {
        this.id = id;
        this.identificacion = identificacion;
        this.raza = raza;
        this.sexo = sexo;
        this.fechaNacimiento = fechaNacimiento;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }
    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
}
