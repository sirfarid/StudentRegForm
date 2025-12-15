package controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import formbeans.Student;

public class StudentRegController extends Action {

	public StudentRegController() {
		System.out.println("StudentRegController object....");
	}
	
	@Override
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		Student student = (Student) form;
		System.out.println(student.getName());
		System.out.println(student.getEmail());
		System.out.println(student.getAddress());
		form.reset(mapping, request);
		return mapping.findForward("success");
	}
}
