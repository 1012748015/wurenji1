package com.example.drone.controller;

import com.example.drone.entity.DroneFlightRecord;
import com.example.drone.service.DroneFlightRecordService;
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
 * 无人机飞行记录控制器
 */
@Controller
@RequestMapping("/flight")
public class FlightRecordController {
    
    @Autowired
    private DroneFlightRecordService flightRecordService;
    
    @Autowired
    private DroneInfoService droneInfoService;
    
    /**
     * 飞行记录列表页面
     */
    @GetMapping("/list")
    public String list(Model model,
                       @RequestParam(value = "droneId", required = false) Integer droneId,
                       @RequestParam(value = "startDate", required = false) String startDateStr,
                       @RequestParam(value = "endDate", required = false) String endDateStr,
                       @RequestParam(value = "pilotName", required = false) String pilotName,
                       @RequestParam(value = "flightPurpose", required = false) String flightPurpose) {
        
        Map<String, Object> condition = new HashMap<>();
        if (droneId != null) {
            condition.put("droneId", droneId);
        }
        
        // 使用字符串日期，不需要解析为Date对象
        if (startDateStr != null && !startDateStr.trim().isEmpty()) {
            condition.put("startDate", startDateStr.trim());
        }
        if (endDateStr != null && !endDateStr.trim().isEmpty()) {
            condition.put("endDate", endDateStr.trim());
        }
        
        if (pilotName != null && !pilotName.trim().isEmpty()) {
            condition.put("pilotName", pilotName.trim());
        }
        if (flightPurpose != null && !flightPurpose.trim().isEmpty()) {
            condition.put("flightPurpose", flightPurpose.trim());
        }
        
        List<DroneFlightRecord> records = flightRecordService.searchFlightRecords(condition);
        model.addAttribute("records", records);
        model.addAttribute("condition", condition);
        
        // 无人机列表（用于下拉选择）
        model.addAttribute("drones", droneInfoService.getAllDrones());
        
        // 统计信息
        model.addAttribute("statistics", flightRecordService.getFlightStatistics());
        
        return "flight/list";
    }
    
    /**
     * 添加飞行记录页面
     */
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("flightRecord", new DroneFlightRecord());
        model.addAttribute("drones", droneInfoService.getAllDrones());
        return "flight/add";
    }
    
    /**
     * 处理添加飞行记录请求
     */
    @PostMapping("/add")
    public String addSubmit(@Valid @ModelAttribute("flightRecord") DroneFlightRecord record,
                           BindingResult bindingResult,
                           Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("drones", droneInfoService.getAllDrones());
            return "flight/add";
        }
        
        try {
            flightRecordService.addFlightRecord(record);
            return "redirect:/flight/list";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("drones", droneInfoService.getAllDrones());
            return "flight/add";
        }
    }
    
    /**
     * 编辑飞行记录页面
     */
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        DroneFlightRecord record = flightRecordService.getFlightRecordById(id);
        if (record == null) {
            return "redirect:/flight/list";
        }
        model.addAttribute("flightRecord", record);
        model.addAttribute("drones", droneInfoService.getAllDrones());
        return "flight/edit";
    }
    
    /**
     * 处理编辑飞行记录请求
     */
    @PostMapping("/edit/{id}")
    public String editSubmit(@PathVariable Integer id,
                            @Valid @ModelAttribute("flightRecord") DroneFlightRecord record,
                            BindingResult bindingResult,
                            Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("drones", droneInfoService.getAllDrones());
            return "flight/edit";
        }
        
        record.setId(id);
        try {
            flightRecordService.updateFlightRecord(record);
            return "redirect:/flight/list";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("drones", droneInfoService.getAllDrones());
            return "flight/edit";
        }
    }
    
    /**
     * 删除飞行记录
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        flightRecordService.deleteFlightRecord(id);
        return "redirect:/flight/list";
    }
    
    /**
     * 查看飞行记录详情
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        DroneFlightRecord record = flightRecordService.getFlightRecordById(id);
        if (record == null) {
            return "redirect:/flight/list";
        }
        model.addAttribute("record", record);
        return "flight/detail";
    }
    
    /**
     * 获取无人机飞行统计（AJAX接口）
     */
    @GetMapping("/droneStatistics/{droneId}")
    @ResponseBody
    public Map<String, Object> getDroneStatistics(@PathVariable Integer droneId) {
        return flightRecordService.getDroneFlightStatistics(droneId);
    }
    
    /**
     * 获取飞行统计图表数据（AJAX接口）
     */
    @GetMapping("/chartData")
    @ResponseBody
    public Map<String, Object> getChartData() {
        Map<String, Object> chartData = new HashMap<>();
        
        // 月度飞行次数
        chartData.put("monthlyFlights", flightRecordService.getFlightStatistics().get("monthlyFlights"));
        
        // 无人机飞行次数排名
        chartData.put("droneFlightRanking", flightRecordService.getFlightStatistics().get("droneFlightRanking"));
        
        return chartData;
    }
}