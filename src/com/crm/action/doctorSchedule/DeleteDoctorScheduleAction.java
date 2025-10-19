package com.crm.action.doctorSchedule;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import com.crm.action.Action;
import com.crm.model.ManageDoctorDAO;

public class DeleteDoctorScheduleAction implements Action {
    @Override
    public String execute(HttpServletRequest req) throws ServletException, IOException {
        String doctorScheduleNo = req.getParameter("doctorScheduleNo");
        ManageDoctorDAO dao = new ManageDoctorDAO();
        int result = dao.deleteDoctorSchedule(doctorScheduleNo);

        req.setAttribute("result", result > 0 ? "success" : "fail");
        return "/WEB-INF/json/result.jsp";
    }
}
