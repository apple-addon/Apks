package p721jk;

import java.io.IOException;

/* JADX INFO: renamed from: jk.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC19605z {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");

    public static final a Companion = new a();
    private final String protocol;

    /* JADX INFO: renamed from: jk.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static EnumC19605z m26070a(String str) throws IOException {
            EnumC19605z enumC19605z = EnumC19605z.HTTP_1_0;
            if (str.equals(enumC19605z.protocol)) {
                return enumC19605z;
            }
            EnumC19605z enumC19605z2 = EnumC19605z.HTTP_1_1;
            if (str.equals(enumC19605z2.protocol)) {
                return enumC19605z2;
            }
            EnumC19605z enumC19605z3 = EnumC19605z.H2_PRIOR_KNOWLEDGE;
            if (str.equals(enumC19605z3.protocol)) {
                return enumC19605z3;
            }
            EnumC19605z enumC19605z4 = EnumC19605z.HTTP_2;
            if (str.equals(enumC19605z4.protocol)) {
                return enumC19605z4;
            }
            EnumC19605z enumC19605z5 = EnumC19605z.SPDY_3;
            if (str.equals(enumC19605z5.protocol)) {
                return enumC19605z5;
            }
            EnumC19605z enumC19605z6 = EnumC19605z.QUIC;
            if (str.equals(enumC19605z6.protocol)) {
                return enumC19605z6;
            }
            throw new IOException("Unexpected protocol: ".concat(str));
        }
    }

    EnumC19605z(String str) {
        this.protocol = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.protocol;
    }
}
