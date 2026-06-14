package com.example.drone.controller;

import com.example.drone.entity.DroneInfo;
import com.example.drone.service.DroneInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 无人机信息控制器
 */
@Controller
@RequestMapping("")
public class DroneController {

    @Autowired
    private DroneInfoService droneInfoService;

    /**
     * 无人机列表页面
     */
    @GetMapping("/list")
    public String list(Model model,
                       @RequestParam(value = "droneName", required = false) String droneName,
                       @RequestParam(value = "droneSn", required = false) String droneSn,
                       @RequestParam(value = "manufacturer", required = false) String manufacturer,
                       @RequestParam(value = "status", required = false) Integer status) {

        Map<String, Object> condition = new HashMap<>();
        if (droneName != null && !droneName.trim().isEmpty()) {
            condition.put("droneName", droneName.trim());
        }
        if (droneSn != null && !droneSn.trim().isEmpty()) {
            condition.put("droneSn", droneSn.trim());
        }
        if (manufacturer != null && !manufacturer.trim().isEmpty()) {
            condition.put("manufacturer", manufacturer.trim());
        }
        if (status != null) {
            condition.put("status", status);
        }

        List<DroneInfo> drones = droneInfoService.searchDrones(condition);
        model.addAttribute("drones", drones);
        model.addAttribute("condition", condition);

        // 统计信息
        Map<String, Object> statistics = droneInfoService.getDroneStatistics();
        if (statistics == null) {
            statistics = new HashMap<>();
            statistics.put("total", 0);
            statistics.put("active", 0);
            statistics.put("inactive", 0);
        }
        model.addAttribute("statistics", statistics);

        return "drone/list";
    }

    /**
     * 添加无人机页面
     */
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("droneInfo", new DroneInfo());
        return "drone/add";
    }

    /**
     * 处理添加无人机请求
     */
    @PostMapping("/add")
    public String addSubmit(@Valid @ModelAttribute DroneInfo droneInfo,
                           BindingResult bindingResult,
                           Model model) {
        if (bindingResult.hasErrors()) {
            return "drone/add";
        }

        try {
            droneInfoService.addDrone(droneInfo);
            return "redirect:/list";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "drone/add";
        }
    }

    /**
     * 编辑无人机页面
     */
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        DroneInfo droneInfo = droneInfoService.getDroneById(id);
        if (droneInfo == null) {
            return "redirect:/list";
        }
        model.addAttribute("droneInfo", droneInfo);
        return "drone/edit";
    }

    /**
     * 处理编辑无人机请求
     */
    @PostMapping("/edit/{id}")
    public String editSubmit(@PathVariable Integer id,
                            @Valid @ModelAttribute DroneInfo droneInfo,
                            BindingResult bindingResult,
                            Model model) {
        if (bindingResult.hasErrors()) {
            return "drone/edit";
        }

        droneInfo.setId(id);
        try {
            droneInfoService.updateDrone(droneInfo);
            return "redirect:/list";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "drone/edit";
        }
    }

    /**
     * 删除无人机
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        droneInfoService.deleteDrone(id);
        return "redirect:/list";
    }

    /**
     * 查看无人机详情
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        DroneInfo droneInfo = droneInfoService.getDroneById(id);
        if (droneInfo == null) {
            return "redirect:/drone/list";
        }
        model.addAttribute("droneInfo", droneInfo);
        return "drone/detail";
    }

    /**
     * 检查序列号是否可用（AJAX接口）
     */
    @GetMapping("/checkDroneSn")
    @ResponseBody
    public Map<String, Object> checkDroneSn(@RequestParam String droneSn,
                                           @RequestParam(required = false) Integer excludeId) {
        Map<String, Object> result = new HashMap<>();
        boolean available = droneInfoService.isDroneSnAvailable(droneSn, excludeId);
        result.put("available", available);
        result.put("message", available ? "序列号可用" : "序列号已存在");
        return result;
    }

    /**
     * 生成AI属性（AJAX接口）
     */
    @PostMapping("/generateAiProperties")
    @ResponseBody
    public Map<String, Object> generateAiProperties(@RequestBody DroneInfo droneInfo) {
        Map<String, Object> result = new HashMap<>();
        try {
            String aiProperties = droneInfoService.generateAiProperties(droneInfo);
            result.put("success", true);
            result.put("aiProperties", aiProperties);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        return result;
    }
}