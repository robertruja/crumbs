package org.crumbs.core.util;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class IOUtils {
    private IOUtils() {
    }

    public static byte[] readInputStream(InputStream is) {
        try {
            int buffLen = 1024;
            byte[] buff = new byte[buffLen];
            byte[] res = new byte[buffLen];

            int totalBytesRead = 0;
            int lastRead = 0;
            int offset = 0;

            while(lastRead > -1) {
                lastRead = is.read(buff, 0, buff.length);
                if(lastRead > 0) {
                    totalBytesRead = totalBytesRead + lastRead;
                }
                // ensure capacity
                if(totalBytesRead > res.length) {
                    byte[] tmp = new byte[totalBytesRead*2];
                    System.arraycopy(tmp, 0, res, 0, res.length);
                    res = tmp;
                }
                if (lastRead >= 0) System.arraycopy(buff, 0, res, offset, lastRead);
                offset = offset + lastRead;
            }
            byte[] tmp2 = new byte[totalBytesRead];
            System.arraycopy(res, 0, tmp2, 0, totalBytesRead);
            return tmp2;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void writeToOutputStream(byte[] input, OutputStream out) throws IOException {
        ByteArrayInputStream bais = new ByteArrayInputStream(input);
        writeIO(bais, out);
    }

    public static void writeIO(InputStream payloadInput, OutputStream out) throws IOException {
        byte[] buf = new byte[8192];
        int length;
        while ((length = payloadInput.read(buf)) > 0) {
            out.write(buf, 0, length);
        }
        out.close();
    }
}
