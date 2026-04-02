package modelo.dto;

public class ClienteDTO {
	private String Documento;
	private String nombre;
    private String apellido;
    private int    edad;
    private String telefono;
    private String tipo;       


    public ClienteDTO() {}
    
    
    public ClienteDTO(String documento,String nombre, String apellido, int edad, int teléfono, String tipo) {
    	this.Documento = Documento;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad=edad;
        this.telefono=telefono;
        this.tipo=tipo;

    }
    
    public String getDocumento() {
		return Documento;
	}
	public void setDocumento(String documento) {
		this.Documento = documento;
	}
	public String getNombre()        
    { return nombre; }
    
    public void   setNombre(String nombre) 
    { this.nombre = nombre; }

    public String getApellido()      
    { return apellido; }
    
    public void   setApellido(String apellido)
    { this.apellido = apellido; }

    public int    getEdad()      
    { return edad; }
    
    public void   setEdad(int v)    
    { this.edad = v; }

    public String getTelefono()       
    { return telefono; }
    
    public void   setTelefono(String telefono) 
    { this.telefono = telefono; }

    public String getTipo()      
    { return tipo; }
    
    public void   setTipo(String v) 
    { this.tipo = v; }
 }

