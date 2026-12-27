@DdlGeneration(value = DdlGeneration.DbScriptGenerationMode.DISABLED)
@JmixEntity
@Store(name = "rxlevel")
@Table(name = "lkproxy_network_device_vport")
@Entity(name = "gpon_LkproxyNetworkDeviceVport")
public class LkproxyNetworkDeviceVport {
    @Column(name = "id", nullable = false)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "`OltRxSignal`")
    private String oltRxSignal;
    @Column(name = "`OltTxSignal`")
    private String oltTxSignal;
    @Column(name = "`OnuRxSignal`")
    private String onuRxSignal;
    @Column(name = "`OnuTxSignal`")
    private String onuTxSignal;
    @JoinColumn(name = "port_id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private LkproxyNetworkDevicePort port;
    @Column(name = "virtual_port", nullable = false)
    private Integer virtualPort;

    public Integer getVirtualPort() {
        return virtualPort;
    }
    public void setVirtualPort(Integer virtualPort) {
        this.virtualPort = virtualPort;
    }
    public LkproxyNetworkDevicePort getPort() {
        return port;
    }
    public void setPort(LkproxyNetworkDevicePort port) {
        this.port = port;
    }
    public String getOnuTxSignal() {
        return onuTxSignal;
    }
    public void setOnuTxSignal(String onuTxSignal) {
        this.onuTxSignal = onuTxSignal;
    }
    public String getOnuRxSignal() {
        return onuRxSignal;
    }
    public void setOnuRxSignal(String onuRxSignal) {
        this.onuRxSignal = onuRxSignal;
    }
    public String getOltTxSignal() {
        return oltTxSignal;
    }
    public void setOltTxSignal(String oltTxSignal) {
        this.oltTxSignal = oltTxSignal;
    }
    public String getOltRxSignal() {
        return oltRxSignal;
    }
    public void setOltRxSignal(String oltRxSignal) {
        this.oltRxSignal = oltRxSignal;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
}
