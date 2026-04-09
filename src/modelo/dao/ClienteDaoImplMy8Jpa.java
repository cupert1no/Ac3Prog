package modelo.dao;


import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery; 


import modelo.entities.Cliente;

public class ClienteDaoImplMy8Jpa implements ClienteDao {
	

	private EntityManagerFactory emf;
    private EntityManager em;
	
	public ClienteDaoImplMy8Jpa() {
		
		this.emf = Persistence.createEntityManagerFactory("Proyectos_FP_2025");
		this.em = emf.createEntityManager();
		
	}

	@Override
	public int insert(Cliente cliente) {
		try {
	        em.getTransaction().begin();
	        em.persist(cliente); 
	        em.getTransaction().commit();
	        return 1;
	    } catch (Exception e) {
	        if (em.getTransaction().isActive()) {
	            em.getTransaction().rollback(); 
	        }
	        return 0;
	    }
	}

	@Override
	public Cliente findById(String cif) {
		return em.find(Cliente.class, cif);
	}

	@Override
	public List<Cliente> findAll() {
		
		TypedQuery<Cliente> query = em.createQuery("SELECT c FROM Cliente c", Cliente.class);
		return query.getResultList();
	}

	@Override
	public int delete(String cif) {
	    Cliente cliente = findById(cif); 
	    if (cliente != null) {
	        try {
	            em.getTransaction().begin();
	            em.remove(cliente);
	            em.getTransaction().commit();
	            return 1; 
	        } catch (Exception e) {
	            return 0; 
	        }
	    }
	    return 0; 
	}

	@Override
	public int update(Cliente cliente) {
		try {
	        em.getTransaction().begin();
	        em.merge(cliente);
	        em.getTransaction().commit();
	        return 1;
	    } catch (Exception e) {
	        if (em.getTransaction().isActive()) {
	            em.getTransaction().rollback();
	        }
	        return 0;
	    }
	}

}
