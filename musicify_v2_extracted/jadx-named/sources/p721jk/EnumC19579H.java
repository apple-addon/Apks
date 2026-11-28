package p721jk;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: jk.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC19579H {
    TLS_1_3("TLSv1.3"),
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");

    public static final a Companion = new a();
    private final String javaName;

    /* JADX INFO: renamed from: jk.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: a */
        public static EnumC19579H m25983a(String javaName) {
            C19981l.m26525g(javaName, "javaName");
            int iHashCode = javaName.hashCode();
            if (iHashCode != 79201641) {
                if (iHashCode != 79923350) {
                    switch (iHashCode) {
                        case -503070503:
                            if (javaName.equals("TLSv1.1")) {
                                return EnumC19579H.TLS_1_1;
                            }
                            break;
                        case -503070502:
                            if (javaName.equals("TLSv1.2")) {
                                return EnumC19579H.TLS_1_2;
                            }
                            break;
                        case -503070501:
                            if (javaName.equals("TLSv1.3")) {
                                return EnumC19579H.TLS_1_3;
                            }
                            break;
                    }
                } else if (javaName.equals("TLSv1")) {
                    return EnumC19579H.TLS_1_0;
                }
            } else if (javaName.equals("SSLv3")) {
                return EnumC19579H.SSL_3_0;
            }
            throw new IllegalArgumentException("Unexpected TLS version: ".concat(javaName));
        }
    }

    EnumC19579H(String str) {
        this.javaName = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m25982a() {
        return this.javaName;
    }
}
