package org.shaydi;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class MainController {

    private final ResultBean resultBean;
    private final AreaService areaService;

    public MainController(ResultBean resultBean, AreaService areaService) {
        this.resultBean = resultBean;
        this.areaService = areaService;
    }

    @GetMapping("/")
    public String stats(Model model){
        long total = resultBean.getResults().size();
        long hits = resultBean.countHits();
        model.addAttribute("total", total);
        model.addAttribute("hits", hits);
        model.addAttribute("misses", total - hits);
        model.addAttribute("lastClear", resultBean.getLastClear());
        return "stats";
    }

    @GetMapping("/main")
    public String main(Model model) {
        model.addAttribute("results", resultBean.getResults());
        return "main";
    }

    @GetMapping("/check")
    public String check(@RequestParam double x, @RequestParam double y, @RequestParam double r) {
        Result result = areaService.check(x,y,r);
        resultBean.addResult(result);
        return "redirect:/main";
    }

    @PostMapping("/clear")
    public String clear(){
        resultBean.clear();
        return "redirect:/";
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public String handleMissing(MissingServletRequestParameterException exception, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("badInput", "Parameter " + exception.getParameterName() + " is required");
        return "redirect:/main";
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public String handleBadInput(MethodArgumentTypeMismatchException exception, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("badInput", "X, Y and R must be numbers");
        return "redirect:/main";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String handleOutOfRange(IllegalArgumentException exception, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("badInput", exception.getMessage());
        return "redirect:/main";
    }
}
