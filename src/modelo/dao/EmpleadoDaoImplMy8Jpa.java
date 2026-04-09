package modelo.dao;

import java.util.List;

import modelo.entities.Empleado;

public class EmpleadoDaoImplMy8Jpa implements EmpleadoDao {

	@Override
	public Empleado findById(int idEmpl) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Empleado> findAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int insert(Empleado empleado) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int update(Empleado empleado) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int delete(int idEmpl) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public List<Empleado> empleadosByDepartamento(int idDepar) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Empleado> empleadosBySexo(String sexo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public double salarioTotal() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public double salarioTotal(int idDepar) {
		// TODO Auto-generated method stub
		return 0;
	}

}
