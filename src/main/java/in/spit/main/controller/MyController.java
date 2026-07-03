package in.spit.main.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController 
{
	@GetMapping("/profilepage")
   public String openprofile(Model model) 
   {
		String nameString="Ritik Bahurashi";
		model.addAttribute("Name", nameString);
	    return "profile";
   }
	
	@GetMapping("/condition")
	public String checkCondition(Model model) 
	{
		int num1 =10; int num2=4;
		
		model.addAttribute("number1", num1);
		model.addAttribute("number2", num2);
		
		return "conditionpage";
	}
	
	@GetMapping("/lopping")
	public String iteratoer(Model model) 
	{
		List<Integer> numnList =List.of(1,9,6,7,5,6,8,4,2,8,8,7,7);
		
		model.addAttribute("number1", numnList);
		
		return "loppingpage";
	}
}
