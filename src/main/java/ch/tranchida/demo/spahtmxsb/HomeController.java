package ch.tranchida.demo.spahtmxsb;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home(Model model, @RequestHeader(name = "HX-Request", required = false) boolean hxRequest) {
        return handlePage(hxRequest, model,"home");
    }

    @GetMapping("/admin")
    public String admin(Model model, @RequestHeader(name = "HX-Request", required = false) boolean hxRequest) {
        User user = new User();
        user.setName("John");
        user.setEmail("john@fake.com");
        user.setStatus(false);

        User admin = new User();
        admin.setName("Admin");
        admin.setEmail("admin@fake.com");
        admin.setStatus(true);

        model.addAttribute("users", new User[]{user, admin});
        model.addAttribute("userCount", 123456789);
        model.addAttribute("pageView", 123456789);
        return handlePage(hxRequest, model, "admin");
    }

    @GetMapping("/about")
    public String about(Model model, @RequestHeader(name = "HX-Request", required = false) boolean hxRequest) {
        return handlePage(hxRequest, model, "about");
    }

    private String handlePage(boolean hxRequest, Model model, String page) {

        if (hxRequest) {
            return page;
        } else {
            model.addAttribute("page", page);
            return "index";
        }

    }


}
