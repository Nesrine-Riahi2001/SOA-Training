package graphql;

import business.ModuleBusiness;
import business.UniteEnseignementBusiness;
import com.coxautodev.graphql.tools.GraphQLRootResolver;
import entities.Module;
import entities.UniteEnseignement;

import java.util.List;

public class QueryResolver implements GraphQLRootResolver {

    public UniteEnseignementBusiness helper;
    public ModuleBusiness moduleBusiness;

    public QueryResolver() {
        helper = new UniteEnseignementBusiness();
        moduleBusiness = new ModuleBusiness();
    }

    // --------- UE Queries ---------
    public List<UniteEnseignement> allUEs() {
        return helper.getListeUE();
    }

    public UniteEnseignement searchByCode(int code) {
        return helper.getUEByCode(code);
    }

    public boolean deleteUE(int code) {
        return helper.deleteUniteEnseignement(code);
    }

    public boolean updateUE(UniteEnseignement ue) {
        return helper.updateUniteEnseignement(ue.getCode(), ue);
    }

    // --------- Module Queries ---------
    public List<Module> allModules() {
        return moduleBusiness.getAllModules();
    }

    public Module searchModuleByMatricule(String matricule) {
        return moduleBusiness.getModuleByMatricule(matricule);
    }

    public boolean deleteModule(String matricule) {
        return moduleBusiness.deleteModule(matricule);
    }
}
