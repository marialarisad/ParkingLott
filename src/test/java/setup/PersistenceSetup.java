package setup;

import de.hilling.junit.cdi.annotations.GlobalTestImplementation;
import de.hilling.junit.cdi.jee.jpa.EntityManagerResourcesProvider;
import de.hilling.junit.cdi.scope.TestSuiteScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@TestSuiteScoped
public class PersistenceSetup {
    @Inject
    private EntityManagerResourcesProvider entityManagerResourcesProvider;

    @Produces
    @GlobalTestImplementation
    @RequestScoped
    protected EntityManager provideTestEntityManager() {
        return entityManagerResourcesProvider.resolveEntityManager("test-persistence");
    }
}