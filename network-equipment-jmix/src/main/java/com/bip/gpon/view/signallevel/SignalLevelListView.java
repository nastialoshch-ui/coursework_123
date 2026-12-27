public class SignalLevelListView extends StandardListView<SignalLevel> {
    @Autowired
    DataManager dataManager;
    @Autowired
    NetworkDeviceService networkDeviceService;
    @Autowired
    LkproxyNetworkDevicePortRepository lkproxyNetworkDevicePortRepository;

    @Install(to = "signalLevelsDl", target = Target.DATA_LOADER)
    protected List<SignalLevel> signalLevelsDlLoadDelegate(LoadContext<SignalLevel> loadContext) {
        LinkedList<SignalLevel> linkedList = new LinkedList<>();
        Iterable<NetworkDevice> devices = networkDeviceService.findAllNetworkDevices();
        devices.forEach(device -> {
            SignalLevel deviceDTO = dataManager.create(SignalLevel.class);
            deviceDTO.setDescription(device.getIpAddress());
            linkedList.add(deviceDTO);
            List<LkproxyNetworkDevicePort> ports = lkproxyNetworkDevicePortRepository.findByIp(device.getIpAddress());
            ports.forEach(port -> {
                SignalLevel phPortDTO = dataManager.create(SignalLevel.class);
                phPortDTO.setDescription(port.getPortTitle());
                phPortDTO.setParent(deviceDTO);
                deviceDTO.getParents().add(phPortDTO);
                linkedList.add(phPortDTO);
                port.getVirtualPorts().forEach(virtualPort -> {
                    SignalLevel vPortDTO = dataManager.create(SignalLevel.class);
                    vPortDTO.setDescription(virtualPort.getPort().getPortNumber().toString());
                    vPortDTO.setLevel(virtualPort.getOltRxSignal().toString());
                    vPortDTO.setParent(phPortDTO);
                    linkedList.add(vPortDTO);
                });
            });
        });
        return linkedList;
    }
}
