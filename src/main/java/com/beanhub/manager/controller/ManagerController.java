package com.beanhub.manager.controller;

import com.beanhub.manager.entity.Distributor;
import com.beanhub.manager.entity.MaintenanceStaff;
import com.beanhub.manager.repository.DistributorRepository;
import com.beanhub.manager.repository.MaintenanceStaffRepository;
import com.beanhub.manager.service.SyncService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ManagerController {

    @Autowired
    private DistributorRepository distributorRepo;

    @Autowired
    private MaintenanceStaffRepository staffRepo;

    @Autowired
    private SyncService syncService;

    
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("distributors", distributorRepo.findAll());
        model.addAttribute("staffList", staffRepo.findAll());
        model.addAttribute("newDistributor", new Distributor());
        model.addAttribute("newStaff", new MaintenanceStaff());
        return "dashboard";
    }

  
    
    @PostMapping("/distributors/add")
    public String addDistributor(@ModelAttribute Distributor distributor) {
        distributorRepo.save(distributor);
        syncService.syncToJakarta(distributor); 
        return "redirect:/dashboard";
    }

    @GetMapping("/distributors/delete/{id}")
    public String deleteDistributor(@PathVariable String id) {
        if(distributorRepo.existsById(id)) {
            distributorRepo.deleteById(id);
            syncService.deleteFromJakarta(id); 
        }
        return "redirect:/dashboard";
    }

    

    @GetMapping("/dashboard/edit/{id}")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        Distributor d = distributorRepo.findById(id).orElse(null);
        
        if (d != null) {
            model.addAttribute("distributor", d);
            return "edit-distributor"; 
        }
        return "redirect:/dashboard";
    }

    @PostMapping("/dashboard/update")
    public String updateDistributor(@ModelAttribute Distributor d) {
        distributorRepo.save(d);
        syncService.updateInJakarta(d);
        return "redirect:/dashboard";
    }

    

    @PostMapping("/staff/add")
    public String addStaff(@ModelAttribute MaintenanceStaff staff) {
        staffRepo.save(staff);
        return "redirect:/dashboard";
    }

    @GetMapping("/staff/delete/{id}")
    public String deleteStaff(@PathVariable Long id) {
        staffRepo.deleteById(id);
        return "redirect:/dashboard";
    }

    
    @GetMapping(value = "/api/xml/staff", produces = MediaType.APPLICATION_XML_VALUE)
    @ResponseBody
    public List<MaintenanceStaff> getStaffXml() {
        return staffRepo.findAll();
    }

    
}