package ra.edu.hnks24cntt2_phamvietan_004.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.hnks24cntt2_phamvietan_004.model.Device;
import ra.edu.hnks24cntt2_phamvietan_004.repository.DeviceRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeviceService {
    @Autowired
    private DeviceRepository deviceRepository;

    public List<Device> searchDevices(String searchText) {
        if (searchText == null || searchText.isEmpty()) {
            return deviceRepository.findAll();
        }

    return deviceRepository.findAll().stream()
            .filter(d -> d.getDeviceName().toLowerCase().contains(searchText.toLowerCase())
                    || d.getBrand().toLowerCase().contains(searchText.toLowerCase()))
            .toList();
    }

    public void saveDevice(Device device) {
        deviceRepository.save(device);
    }
    public void deleteDevice(Long deviceId) {
        deviceRepository.delete(deviceId);
    }
    public Device findById(Long id) {
        return deviceRepository.findById(id);
    }
}
