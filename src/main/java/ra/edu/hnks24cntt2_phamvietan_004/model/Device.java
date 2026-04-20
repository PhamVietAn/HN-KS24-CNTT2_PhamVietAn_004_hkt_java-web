package ra.edu.hnks24cntt2_phamvietan_004.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Device {
    private Long id;

    @NotBlank(message = "Tên không được để trống")
    @Size(min = 3, max = 100,message = "Độ dài tên phải từ 3 đến 100 ký tự")
    private String deviceName;

    @NotBlank(message = "Thương hiệu không được để trống")
    private String brand;

    @Size(min = 1, max = 9999, message = "Giá phải lớn hơn 0 và nhỏ hơn 10000")
    private Double price;
    private String deviceImage;


    public Device() {
    }

    public Device(String deviceName, Long id, String brand, Double price, String deviceImage) {
        this.deviceName = deviceName;
        this.id = id;
        this.brand = brand;
        this.price = price;
        this.deviceImage = deviceImage;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDeviceImage() {
        return deviceImage;
    }

    public void setDeviceImage(String deviceImage) {
        this.deviceImage = deviceImage;
    }
}
