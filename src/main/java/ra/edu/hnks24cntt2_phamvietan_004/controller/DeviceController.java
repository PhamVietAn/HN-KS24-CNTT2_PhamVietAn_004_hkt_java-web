package ra.edu.hnks24cntt2_phamvietan_004.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ra.edu.hnks24cntt2_phamvietan_004.model.Device;
import ra.edu.hnks24cntt2_phamvietan_004.service.DeviceService;

import java.io.File;

@Controller
@RequestMapping(value = {"/device","/"})
public class DeviceController {
    @Autowired
    private DeviceService deviceService;

    @GetMapping
    public String showDevice(Model model, @RequestParam(name = "keyword", required = false) String keyword) {
        model.addAttribute("devices", deviceService.searchDevices(keyword));
        model.addAttribute("keyword", keyword);
        return "list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("device", new Device());
        return "form";
    }

    @PostMapping("/save")
    public String saveForm(@Valid @ModelAttribute Device device, BindingResult result, @RequestParam("file") MultipartFile file) {
        if (result.hasErrors()) {
            return "form";
        }

        if (!file.isEmpty()) {
            String fileName = file.getOriginalFilename();
            try {
                file.transferTo(new File("uploads/" + fileName));
                device.setDeviceImage(fileName);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        deviceService.saveDevice(device);
        return "redirect:/device";
    }
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        model.addAttribute("device", deviceService.findById(id));
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        deviceService.deleteDevice(id);
        return "redirect:/device";
    }
}
