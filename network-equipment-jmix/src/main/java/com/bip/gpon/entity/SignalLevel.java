@JmixEntity(name = "gpon_SignalLevel")
public class SignalLevel {
    @JmixGeneratedValue
    @JmixId
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    private String description;

    public SignalLevel() {
        this.parents = new LinkedList<>();
    }

    private SignalLevel parent;

    private List<SignalLevel> parents;

    private String level;

    public List<SignalLevel> getParents() {
        return parents;
    }

    public void setParents(List<SignalLevel> parents) {
        this.parents = parents;
    }

    public SignalLevel getParent() {
        return parent;
    }

    public void setParent(SignalLevel parent) {
        this.parent = parent;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
