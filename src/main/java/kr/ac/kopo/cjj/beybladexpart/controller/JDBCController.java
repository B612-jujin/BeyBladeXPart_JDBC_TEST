package kr.ac.kopo.cjj.beybladexpart.controller;

import kr.ac.kopo.cjj.beybladexpart.domin.Beybladepart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/exam01")
public class JDBCController {
    @Autowired
    JdbcTemplate jdbcTemplate;

    @GetMapping
    public String RequestMethod(Model model) {
        String sql = "select * from beyblade";
        List<Beybladepart> BeybladeList = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Beybladepart.class));
        System.out.printf("%s", BeybladeList);
        model.addAttribute("BeybladeList", BeybladeList);
        return "viewPage01";
    }

}