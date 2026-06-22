
package club;
import java.util.ArrayList;
import club.Socio.Tipo;

/**
 * Clase que modela un club.
 */
public class Club
{

    // -----------------------------------------------------------------
    // Constantes
    // -----------------------------------------------------------------

    /**
     * Cantidad m�xima de socios VIP que acepta el club.
     */
    public final static int MAXIMO_VIP = 3;

    // -----------------------------------------------------------------
    // Atributos
    // -----------------------------------------------------------------
    /**
     * Lista de socios del club.
     */
    private ArrayList<Socio> socios;

    // -----------------------------------------------------------------
    // Constructor
    // -----------------------------------------------------------------

    /**
     * Constructor de la clase. <br>
     * <b>post: </b> Se inicializ� la lista de socios.
     */
    public Club( )
    {
        this.socios = new ArrayList<Socio>();

    }
        /* socios = new ArrayList<Socio>( )\*.;
    }

    // -----------------------------------------------------------------
    // M�todos
    // -----------------------------------------------------------------

    /**
     * Retorna los socios afiliados al club.
     * @return Lista de socios.
     */
    public ArrayList<Socio> darSocios( )
    {
        return socios;
    }

    /**
     * Afilia un nuevo socio al club. <br>
     * <b>pre: </b> La lista de socios est� inicializada. <br>
     * <b>post: </b> Se ha afiliado un nuevo socio en el club con los datos dados.
     * @param pCedula C�dula del socio a afiliar. pCedula != null && pCedula != "".
     * @param pNombre Nombre del socio a afiliar. pNombre != null && pNombre != "".
     * @param pTipo Es el tipo de subscripci�n del socio. pTipo != null.
     *
     */
    public void afiliarSocio( String pCedula, String pNombre, Tipo pTipo )throws Exception {


        if (buscarSocio(pCedula) != null) {
            throw new Exception("Error: Ya existe un socio afiliado con la cédula " + pCedula);
        }
        if (pTipo == Tipo.VIP) {
            int contadorVip = 0;
            for (Socio s : this.socios) {


                if (s.darTipo() == Tipo.VIP) {
                    contadorVip++;
                }
            }


            if (contadorVip >= MAXIMO_VIP) {
                throw new Exception("Error: El club ya alcanzó el límite máximo de socios VIP (3).");
            }
        }
            Socio nuevoSocio = new Socio(pCedula, pNombre, pTipo);

            this.socios.add(nuevoSocio);






        /*if (pTipo == Tipo.VIP) {
            int contadorVip = 0;
            for (Socio s : socios) {
                if (s.darTipo() == Tipo.VIP) {
                    contadorVip++;
                }
            }
            if (contadorVip >= MAXIMO_VIP) {
                throw new Exception("Error: El club ya alcanzó el límite máximo de socios VIP (3).");
            }
        }

        Socio nuevoSocio = new Socio(pCedula, pNombre, pTipo);
        socios.add(nuevoSocio);*\.

        */

    }

    /**
     * Retorna el socio con la c�dula dada. <br>
     * <b> pre:<b> La lista de socios est� inicializada.<br>
     * @param pCedulaSocio C�dula del socio buscado. pCedulaSocio != null && pCedulaSocio != "".
     * @return El socio buscado, null si el socio buscado no existe.
     */
    public Socio buscarSocio( String pCedulaSocio )
    {

        String cedulaABuscar = pCedulaSocio.trim();



        for (Socio s : socios) {

            String cedulaDeLaLista = s.darCedula().trim();



            if (cedulaDeLaLista.equals(cedulaABuscar)) {

                return s;
            }
        }
        return null;

    }

    /**
     * Retorna la cantidad de socios VIP que tiene el club.<br>
     * <b> pre: </b> La lista de socios est� inicializada.
     * @return N�mero de socios VIP.
     */
    public int contarSociosVIP( )
    {
        int conteo = 0;
        for( Socio socio : this.socios )
        {
            if( socio.darTipo( ) == Tipo.VIP )
            {
                conteo++;
            }
        }
        return conteo;
    }

    /**
     * Retorna la lista de autorizados del socio con la c�dula dada.<br>
     * <b> pre: </b> La lista de socios est� inicializada.<br>
     * El socio buscado existe.
     * @param pCedulaSocio La c�dula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @return La lista de autorizados del socio.
     */
    public ArrayList<String> darAutorizadosSocio( String pCedulaSocio )
    {
        Socio s = buscarSocio( pCedulaSocio );
        ArrayList<String> autorizados = new ArrayList<String>( );

        autorizados.add( s.darNombre( ) );
        autorizados.addAll( s.darAutorizados( ) );

        return autorizados;
    }

    /**
     * Agrega una nueva persona autorizada por el socio con la c�dula dada. <br>
     * <b>pre:<b/> El socio con la c�dula dada existe. <b>post: </b> Se agreg� el nuevo autorizado..
     * @param pCedulaSocio La c�dula del socio al cual se va a agregar el autorizado. pCedulaSocio != null && pCedulaSocio != "".
     * @param pNombreAutorizado El nombre de la persona a autorizar. pNombreAutorizado != null && poNmbre != "".
     *
     */
    public void agregarAutorizadoSocio( String pCedulaSocio, String pNombreAutorizado )
    {
        Socio s = buscarSocio( pCedulaSocio );
        s.agregarAutorizado( pNombreAutorizado );

    }

    /**
     * Elimina la persona autorizada por el socio con la c�dula dada.
     * @param pCedulaSocio La c�dula del socio que autoriz� a la persona a eliminar.pCedulaSocio!= null && pCedulaSocio! ""
     * @param pNombreAutorizado El nombre del autorizado a eliminar. pNombreAutorizado!= null && pNombreAutorizado!=""
     *
     */
    public void eliminarAutorizadoSocio( String pCedulaSocio, String pNombreAutorizado )
    {
        Socio s = buscarSocio( pCedulaSocio );
        s.eliminarAutorizado( pNombreAutorizado );
    }

    /**
     * Registra un consumo a un socio o a su autorizado. <br>
     * <b>post: </b> Se agreg� una nueva factura al vector del socio.
     * @param pCedulaSocio La c�dula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @param pNombreCliente El nombre la persona que realiz� en consumo. pNombreCliente != null && pNombreCliente != "".
     * @param pConcepto El concepto del consumo. pConcepto != null && pConcepto != "".
     * @param pValor El valor del consumo. pValor >= 0.
     *
     */
    public void registrarConsumo( String pCedulaSocio, String pNombreCliente, String pConcepto, double pValor )
    {
        Socio s = buscarSocio( pCedulaSocio );



        s.registrarConsumo( pNombreCliente, pConcepto, pValor );
    }

    /**
     * Retorna la lista de facturas de un socio. <br>
     * <b>pre:<b> Existe el socio con la c�dula dada.
     * @param pCedulaSocio La c�dula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @return La lista de facturas del socio.
     */
    public ArrayList<Factura> darFacturasSocio( String pCedulaSocio )
    {
        return buscarSocio( pCedulaSocio ).darFacturas( );
    }
    /**
     * Realiza el pago de la factura de un socio. <br>
     * <b>post: </b> Se borr� la factura del vector del socio. <br>
     * @param pCedulaSocio La c�dula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @param pFacturaIndice El �ndice de la factura a pagar. pFacturaIndice >= 0.
     *
     */
    public void pagarFacturaSocio( String pCedulaSocio, int pFacturaIndice )
    {
        Socio s = buscarSocio( pCedulaSocio );
        s.pagarFactura( pFacturaIndice );

    }

    /**
     * Aumenta los fondos de un socio en la cantidad dada. <br>
     * <b>post: </b> Los fondos del socio aumentaron en el valor especificado.
     * @param pCedulaSocio La c�dula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @param pValor Valor por el cual se desean aumentar los fondos. pValor >= 0.
     *   */
    public void aumentarFondosSocio( String pCedulaSocio, double pValor )throws Exception {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) {
            throw new Exception("Error: El socio con la cédula " + pCedulaSocio + " no existe.");
        }


        double limiteMaximo = (s.darTipo() == Tipo.VIP) ? 5000.0 : 1000.0;


        if (s.darFondos() + pValor > limiteMaximo) {
            throw new Exception("Error: El monto excede el límite permitido. Su saldo actual es $"
                    + s.darFondos() + " y su límite es $" + limiteMaximo);
        }

        s.aumentarFondos(pValor);
    }

    public double darTotalConsumos( String pCedulaSocio )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            return -1;
        }
        double total = 0;
        ArrayList<Factura> facturasSocio = s.darFacturas( );
        for( Factura factura : facturasSocio )
        {
            total += factura.darValor( );
        }
        return total;
    }

    public boolean sePuedeEliminarSocio( String pCedulaSocio )
    {
        Socio s = buscarSocio( pCedulaSocio );

        if (s == null) System.out.println("-> Fallo: Socio no existe.");
        else {
            System.out.println("-> Existe: Sí");
            System.out.println("-> Es VIP: " + (s.darTipo() == Tipo.VIP));
            System.out.println("-> Tiene Facturas Pendientes: " + !s.darFacturas().isEmpty());
            System.out.println("-> Cantidad Autorizados: " + s.darAutorizados().size());
        }
        if( s == null )
        {
            return false;
        }
        if( s.darTipo( ) == Tipo.VIP )
        {
            return false;
        }
        if( !s.darFacturas( ).isEmpty( ) )
        {
            return false;
        }
        if( s.darAutorizados( ).size( ) > 1 )
        {
            return false;
        }
        return true;
    }

    public boolean eliminarSocio( String pCedulaSocio )
    {
        if( sePuedeEliminarSocio( pCedulaSocio ) )
        {
            Socio s = buscarSocio( pCedulaSocio );
            return socios.remove( s );
        }
        return false;
    }

    // -----------------------------------------------------------------
    // M�todos de Extensi�n
    // -----------------------------------------------------------------

    /**
     * Extensi�n 1.
     * @return Resultado extensi�n 1.
     */
    public String metodo1( )
    {
        return "respuesta1";
    }

    /**
     * Extensi�n 2.
     * @return Resultado extensi�n 2.
     */
    public String metodo2( )
    {
        return "respuesta2";
    }
}