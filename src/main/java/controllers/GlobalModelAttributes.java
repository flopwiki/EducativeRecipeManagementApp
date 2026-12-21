package controllers;

import org.manage.recipe.config.AppProperties;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.manage.recipe.EducativeRecipeManagement.*;

import static java.awt.SystemColor.text;

@ControllerAdvice
public class GlobalModelAttributes {

    private final AppProperties props;

    public GlobalModelAttributes(AppProperties props) {
        this.props = props;
    }

    @ModelAttribute("app")
    public AppProperties app() {
        return props;
    }

}
