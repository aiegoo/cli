public class Rq {
    private final String command;

    public Rq(String command) {
        this.command = command.trim();
    }

    public String getAction() {
        return command.split(" ")[0];
    }

    public int getIntParam(int index, int defaultValue) {
        String[] parts = command.split(" ");
        if (parts.length <= index) return defaultValue;

        try {
            return Integer.parseInt(parts[index]);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}
