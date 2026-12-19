package AssignmentNetworkPacketQueueManagement;


public class Packet {

    private static int idNumber = 101;

    private String packetId;
    private String sourceIP;
    private String destinationIP;
    private String protocol;

    public Packet(String sourceIP, String destinationIP, String protocol) {
        this.packetId = "P" + idNumber++;
        this.sourceIP = sourceIP;
        this.destinationIP = destinationIP;
        this.protocol = protocol;
    }

    public String getPacketId() {
        return packetId;
    }

    public boolean isValidIP(String ip) {

        String[] parts = ip.split("\\.", -1);

        if (parts.length != 4) {
            return false;
        }

        for (String part : parts) {

            if (!part.matches("\\d{1,3}")) {
                return false;
            }

            int number = Integer.parseInt(part);

            if (number < 0 || number > 255) {
                return false;
            }
        }

        return true;
    }

    public boolean isValidProtocol(String protocol) {
        return protocol.equals("TCP") ||
                protocol.equals("UDP") ||
                protocol.equals("ICMP");
    }

    @Override
    public String toString() {
        return packetId + " | " + sourceIP + " | "
                + destinationIP + " | " + protocol;
    }
}
