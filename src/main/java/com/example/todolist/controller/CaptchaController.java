package com.example.todolist.controller;

import com.example.todolist.common.ApiResponse;
import org.springframework.web.bind.annotation.*;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

/**
 * 验证码控制器
 * 提供验证码生成和验证功能
 */
@RestController
@RequestMapping("/api/captcha")
@CrossOrigin
public class CaptchaController {

    /**
     * 生成验证码图片
     * GET /api/captcha/generate
     */
    @GetMapping("/generate")
    public void generateCaptcha(HttpSession session, HttpServletResponse response) throws IOException {
        // 生成4位随机验证码
        String captchaCode = generateRandomCode(4);
        
        // 存入session，5分钟有效
        session.setAttribute("captcha", captchaCode);
        session.setMaxInactiveInterval(300); // 5分钟
        
        System.out.println("生成验证码: " + captchaCode); // 开发时方便调试
        
        // 生成验证码图片
        BufferedImage image = createCaptchaImage(captchaCode);
        
        // 设置响应头
        response.setContentType("image/png");
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);
        
        // 输出图片
        ImageIO.write(image, "png", response.getOutputStream());
    }
    
    /**
     * 验证验证码
     * POST /api/captcha/verify?code=xxxx
     */
    @PostMapping("/verify")
    public ApiResponse<Boolean> verifyCaptcha(@RequestParam String code, HttpSession session) {
        String sessionCaptcha = (String) session.getAttribute("captcha");
        
        if (sessionCaptcha == null) {
            return ApiResponse.error("验证码已过期，请刷新");
        }
        
        if (!sessionCaptcha.equalsIgnoreCase(code.trim())) {
            return ApiResponse.error("验证码错误");
        }
        
        // 验证成功后，标记为已验证（一次性使用）
        session.setAttribute("captchaVerified", true);
        // 清除验证码，防止重复验证
        session.removeAttribute("captcha");
        
        return ApiResponse.success(true);
    }
    
    /**
     * 生成随机验证码
     * @param length 验证码长度
     * @return 随机验证码字符串
     */
    private String generateRandomCode(int length) {
        // 不包含容易混淆的字符：0/O, 1/I/l
        String chars = "23456789ABCDEFGHJKMNPQRSTUVWXYZabcdefghjkmnpqrstuvwxyz";
        Random random = new Random();
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < length; i++) {
            code.append(chars.charAt(random.nextInt(chars.length())));
        }
        return code.toString();
    }
    
    /**
     * 创建验证码图片
     * @param code 验证码内容
     * @return BufferedImage 图片对象
     */
    private BufferedImage createCaptchaImage(String code) {
        int width = 120;
        int height = 40;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        
        // 开启抗锯齿
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 设置背景色（浅灰色渐变）
        GradientPaint gp = new GradientPaint(0, 0, new Color(240, 240, 240), 
                                              0, height, new Color(250, 250, 250));
        g.setPaint(gp);
        g.fillRect(0, 0, width, height);
        
        // 绘制边框
        g.setColor(new Color(200, 200, 200));
        g.drawRect(0, 0, width - 1, height - 1);
        
        Random random = new Random();
        
        // 绘制干扰线
        g.setColor(new Color(180, 180, 180));
        for (int i = 0; i < 5; i++) {
            int x1 = random.nextInt(width);
            int y1 = random.nextInt(height);
            int x2 = random.nextInt(width);
            int y2 = random.nextInt(height);
            g.drawLine(x1, y1, x2, y2);
        }
        
        // 绘制干扰点
        for (int i = 0; i < 50; i++) {
            int x = random.nextInt(width);
            int y = random.nextInt(height);
            g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
            g.fillOval(x, y, 2, 2);
        }
        
        // 绘制验证码字符
        g.setFont(new Font("Arial", Font.BOLD, 28));
        for (int i = 0; i < code.length(); i++) {
            // 随机颜色（深色）
            g.setColor(new Color(random.nextInt(100), random.nextInt(100), random.nextInt(100)));
            
            // 随机旋转角度
            int degree = random.nextInt(30) - 15;
            
            // 字符位置
            int x = 20 + i * 25;
            int y = 28;
            
            // 保存当前变换
            g.rotate(Math.toRadians(degree), x, y);
            g.drawString(String.valueOf(code.charAt(i)), x, y);
            g.rotate(-Math.toRadians(degree), x, y); // 恢复
        }
        
        g.dispose();
        return image;
    }
}

