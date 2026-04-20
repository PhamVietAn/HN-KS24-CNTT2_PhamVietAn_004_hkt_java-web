package ra.edu.hnks24cntt2_phamvietan_004.repository;

import org.springframework.stereotype.Repository;
import ra.edu.hnks24cntt2_phamvietan_004.model.Device;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DeviceRepository {
    private final List<Device> devices = new ArrayList<>();
    private Long idCounter = 1L;

    public DeviceRepository() {
        devices.add(new Device("iPhone 13", idCounter++, "Apple", 999.99, "iphone13.jpg"));
        devices.add(new Device("Galaxy S21", idCounter++, "Samsung", 799.99, "galaxys21.jpg"));
        devices.add(new Device("Pixel 6", idCounter++, "Google", 599.99, "pixel6.jpg"));
    }

    public List<Device> findAll() {
        return devices;
    }

    public void save(Device d) {
        if (d.getId() == null) {
            d.setId(idCounter++);
            devices.add(d);
        } else {
            update(d);
        }
    }

    public void update(Device d) {
        for (Device d2 : devices) {
            if (d2.getId().equals(d.getId())) {
                d2.setDeviceName(d.getDeviceName());
                d2.setBrand(d.getBrand());
                d2.setPrice(d.getPrice());
                d2.setDeviceImage(d.getDeviceImage());
                return;
            }
        }
    }

    public Device findById(Long id) {
        return devices.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst().orElse(null);
    }

    public void delete(Long id) {
        devices.removeIf(d -> d.getId().equals(id));
    }
}
