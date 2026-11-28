package jk;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum z {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");

    public static final a Companion = new a();
    private final String protocol;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static z a(String str) throws IOException {
            z zVar = z.HTTP_1_0;
            if (str.equals(zVar.protocol)) {
                return zVar;
            }
            z zVar2 = z.HTTP_1_1;
            if (str.equals(zVar2.protocol)) {
                return zVar2;
            }
            z zVar3 = z.H2_PRIOR_KNOWLEDGE;
            if (str.equals(zVar3.protocol)) {
                return zVar3;
            }
            z zVar4 = z.HTTP_2;
            if (str.equals(zVar4.protocol)) {
                return zVar4;
            }
            z zVar5 = z.SPDY_3;
            if (str.equals(zVar5.protocol)) {
                return zVar5;
            }
            z zVar6 = z.QUIC;
            if (str.equals(zVar6.protocol)) {
                return zVar6;
            }
            throw new IOException("Unexpected protocol: ".concat(str));
        }
    }

    z(String str) {
        this.protocol = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.protocol;
    }
}
