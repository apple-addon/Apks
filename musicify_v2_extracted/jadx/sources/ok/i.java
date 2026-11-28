package ok;

import Gj.w;
import java.io.IOException;
import java.net.ProtocolException;
import jk.z;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f67447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f67448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f67449c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static i a(String statusLine) throws IOException {
            z zVar;
            int i10;
            String strSubstring;
            l.g(statusLine, "statusLine");
            if (w.E(statusLine, "HTTP/1.", false)) {
                i10 = 9;
                if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                int iCharAt = statusLine.charAt(7) - '0';
                if (iCharAt == 0) {
                    zVar = z.HTTP_1_0;
                } else {
                    if (iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                    }
                    zVar = z.HTTP_1_1;
                }
            } else {
                if (!w.E(statusLine, "ICY ", false)) {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                zVar = z.HTTP_1_0;
                i10 = 4;
            }
            int i11 = i10 + 3;
            if (statusLine.length() < i11) {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
            try {
                String strSubstring2 = statusLine.substring(i10, i11);
                l.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                int i12 = Integer.parseInt(strSubstring2);
                if (statusLine.length() <= i11) {
                    strSubstring = "";
                } else {
                    if (statusLine.charAt(i11) != ' ') {
                        throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                    }
                    strSubstring = statusLine.substring(i10 + 4);
                    l.f(strSubstring, "this as java.lang.String).substring(startIndex)");
                }
                return new i(zVar, i12, strSubstring);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
        }
    }

    public i(z protocol, int i10, String str) {
        l.g(protocol, "protocol");
        this.f67447a = protocol;
        this.f67448b = i10;
        this.f67449c = str;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f67447a == z.HTTP_1_0) {
            sb2.append("HTTP/1.0");
        } else {
            sb2.append("HTTP/1.1");
        }
        sb2.append(' ');
        sb2.append(this.f67448b);
        sb2.append(' ');
        sb2.append(this.f67449c);
        String string = sb2.toString();
        l.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
