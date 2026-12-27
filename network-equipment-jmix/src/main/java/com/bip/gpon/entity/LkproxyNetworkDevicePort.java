@DdlGeneration(value = DdlGeneration.DbScriptGenerationMode.DISABLED)
@JmixEntity
@Store(name = "rxlevel")
@Table(name = "lkproxy_network_device_port")
@Entity(name = "gpon_LkproxyNetworkDevicePort")
public class LkproxyNetworkDevicePort {
    @Column(name = "id", nullable = false)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "device_id", nullable = false)
    private Integer device;
    @Column(name = "ip")
    private String ip;
    @Column(name = "port_number")
    private Long portNumber;
    @Column(name = "port_title")
    private String portTitle;
    @Column(name = "`vendorAndModel`")
    private String vendorAndModel;
    @OneToMany(mappedBy = "port")
    private List<LkproxyNetworkDeviceVport> virtualPorts;
    public List<LkproxyNetworkDeviceVport> getVirtualPorts() {
        return virtualPorts;
    }
    public void setVirtualPorts(List<LkproxyNetworkDeviceVport> virtualPorts) {
        this.virtualPorts = virtualPorts;
    }
    public String getVendorAndModel() {
        return vendorAndModel;
    }
    public void setVendorAndModel(String vendorAndModel) {
        this.vendorAndModel = vendorAndModel;
    }
    public String getPortTitle() {
        return portTitle;
    }
    public void setPortTitle(String portTitle) {
        this.portTitle = portTitle;
    }
    public Long getPortNumber() {
        return portNumber;
    }
    public void setPortNumber(Long portNumber) {
        this.portNumber = portNumber;
    }
    public String getIp() {
        return ip;
    }
    public void setIp(String ip) {
        this.ip = ip;
    }
    public Integer getDevice() {
        return device;
    }
    public void setDevice(Integer device) {
        this.device = device;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
}
