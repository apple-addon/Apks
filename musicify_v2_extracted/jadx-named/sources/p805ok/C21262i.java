package p805ok;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p721jk.EnumC19605z;

/* JADX INFO: renamed from: ok.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21262i {

    /* JADX INFO: renamed from: a */
    public final EnumC19605z f69125a;

    /* JADX INFO: renamed from: b */
    public final int f69126b;

    /* JADX INFO: renamed from: c */
    public final String f69127c;

    /* JADX INFO: renamed from: ok.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C21262i m28040a(String statusLine) throws IOException {
            EnumC19605z enumC19605z;
            int i10;
            String strSubstring;
            C19981l.m26525g(statusLine, "statusLine");
            if (C1732w.m2973E(statusLine, "HTTP/1.", false)) {
                i10 = 9;
                if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                int iCharAt = statusLine.charAt(7) - '0';
                if (iCharAt == 0) {
                    enumC19605z = EnumC19605z.HTTP_1_0;
                } else {
                    if (iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                    }
                    enumC19605z = EnumC19605z.HTTP_1_1;
                }
            } else {
                if (!C1732w.m2973E(statusLine, "ICY ", false)) {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                enumC19605z = EnumC19605z.HTTP_1_0;
                i10 = 4;
            }
            int i11 = i10 + 3;
            if (statusLine.length() < i11) {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
            try {
                String strSubstring2 = statusLine.substring(i10, i11);
                C19981l.m26524f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                int i12 = Integer.parseInt(strSubstring2);
                if (statusLine.length() <= i11) {
                    strSubstring = "";
                } else {
                    if (statusLine.charAt(i11) != ' ') {
                        throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                    }
                    strSubstring = statusLine.substring(i10 + 4);
                    C19981l.m26524f(strSubstring, "this as java.lang.String).substring(startIndex)");
                }
                return new C21262i(enumC19605z, i12, strSubstring);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
        }
    }

    public C21262i(EnumC19605z protocol, int i10, String str) {
        C19981l.m26525g(protocol, "protocol");
        this.f69125a = protocol;
        this.f69126b = i10;
        this.f69127c = str;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f69125a == EnumC19605z.HTTP_1_0) {
            sb2.append("HTTP/1.0");
        } else {
            sb2.append("HTTP/1.1");
        }
        sb2.append(' ');
        sb2.append(this.f69126b);
        sb2.append(' ');
        sb2.append(this.f69127c);
        String string = sb2.toString();
        C19981l.m26524f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
