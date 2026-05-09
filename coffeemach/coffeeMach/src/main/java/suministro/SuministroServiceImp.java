package suministro;

import ingrediente.Ingrediente;
import ingrediente.IngredienteRepositorio;

public class SuministroServiceImp implements SuministroService {

    private final IngredienteRepositorio ingredientes = IngredienteRepositorio.getInstance();

    @Override
    public boolean verificatExistenciaSuministro(String sumId) {
        Ingrediente suministro = ingredientes.findByKey(sumId);
        return suministro != null && suministro.getCantidad() > suministro.getCritico();
    }

    @Override
    public String[] darInsumos() {
        return ingredientes.getkeys().toArray(new String[0]);
    }

    @Override
    public void dispensarSuministro(String sumId) {
        Ingrediente suministro = ingredientes.findByKey(sumId);
        if (suministro == null) {
            return;
        }
        suministro.setCantidad(suministro.getCantidad() - 1);
        ingredientes.addElement(sumId, suministro);
    }
}
