class Solution {
    public String validIPAddress(String queryIP) {
       
        if (queryIP.indexOf('.') != -1) {
            String[] a = queryIP.split("\\.", -1);

            if (a.length != 4) return "Neither";

            for (String x : a) {
                if (x.length() == 0 || x.length() > 3) return "Neither";

                if (x.length() > 1 && x.charAt(0) == '0') return "Neither";

                for (int i = 0; i < x.length(); i++) {
                    if (!Character.isDigit(x.charAt(i))) return "Neither";
                }

                if (Integer.parseInt(x) > 255) return "Neither";
            }

            return "IPv4";
        }

        if (queryIP.indexOf(':') != -1) {
            String[] a = queryIP.split(":", -1);

            if (a.length != 8) return "Neither";

            for (String x : a) {
                if (x.length() == 0 || x.length() > 4) return "Neither";

                for (int i = 0; i < x.length(); i++) {
                    char c = x.charAt(i);

                    if (!Character.isDigit(c) &&
                        !(c >= 'a' && c <= 'f') &&
                        !(c >= 'A' && c <= 'F')) {
                        return "Neither";
                    }
                }
            }

            return "IPv6";
        }

        return "Neither";
    }
}
    