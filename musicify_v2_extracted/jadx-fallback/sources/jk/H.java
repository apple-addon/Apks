package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum H extends java.lang.Enum<jk.H> {
    private static final /* synthetic */ jk.H[] $VALUES = null;
    public static final jk.H.a Companion = null;
    public static final jk.H SSL_3_0 = null;
    public static final jk.H TLS_1_0 = null;
    public static final jk.H TLS_1_1 = null;
    public static final jk.H TLS_1_2 = null;
    public static final jk.H TLS_1_3 = null;
    private final java.lang.String javaName;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static jk.H a(java.lang.String r2) {
                java.lang.String r0 = "javaName"
                kotlin.jvm.internal.l.g(r2, r0)
                int r0 = r2.hashCode()
                r1 = 79201641(0x4b88569, float:4.338071E-36)
                if (r0 == r1) goto L43
                r1 = 79923350(0x4c38896, float:4.5969714E-36)
                if (r0 == r1) goto L38
                switch(r0) {
                    case -503070503: goto L2d;
                    case -503070502: goto L22;
                    case -503070501: goto L17;
                    default: goto L16;
                }
            L16:
                goto L4e
            L17:
                java.lang.String r0 = "TLSv1.3"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L4e
                jk.H r2 = jk.H.TLS_1_3
                return r2
            L22:
                java.lang.String r0 = "TLSv1.2"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L4e
                jk.H r2 = jk.H.TLS_1_2
                return r2
            L2d:
                java.lang.String r0 = "TLSv1.1"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L4e
                jk.H r2 = jk.H.TLS_1_1
                return r2
            L38:
                java.lang.String r0 = "TLSv1"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L4e
                jk.H r2 = jk.H.TLS_1_0
                return r2
            L43:
                java.lang.String r0 = "SSLv3"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L4e
                jk.H r2 = jk.H.SSL_3_0
                return r2
            L4e:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Unexpected TLS version: "
                java.lang.String r2 = r1.concat(r2)
                r0.<init>(r2)
                throw r0
        }
    }

    static {
            jk.H r0 = new jk.H
            java.lang.String r1 = "TLSv1.3"
            java.lang.String r2 = "TLS_1_3"
            r3 = 0
            r0.<init>(r2, r3, r1)
            jk.H.TLS_1_3 = r0
            jk.H r1 = new jk.H
            java.lang.String r2 = "TLSv1.2"
            java.lang.String r3 = "TLS_1_2"
            r4 = 1
            r1.<init>(r3, r4, r2)
            jk.H.TLS_1_2 = r1
            jk.H r2 = new jk.H
            java.lang.String r3 = "TLSv1.1"
            java.lang.String r4 = "TLS_1_1"
            r5 = 2
            r2.<init>(r4, r5, r3)
            jk.H.TLS_1_1 = r2
            jk.H r3 = new jk.H
            java.lang.String r4 = "TLSv1"
            java.lang.String r5 = "TLS_1_0"
            r6 = 3
            r3.<init>(r5, r6, r4)
            jk.H.TLS_1_0 = r3
            jk.H r4 = new jk.H
            java.lang.String r5 = "SSLv3"
            java.lang.String r6 = "SSL_3_0"
            r7 = 4
            r4.<init>(r6, r7, r5)
            jk.H.SSL_3_0 = r4
            jk.H[] r0 = new jk.H[]{r0, r1, r2, r3, r4}
            jk.H.$VALUES = r0
            jk.H$a r0 = new jk.H$a
            r0.<init>()
            jk.H.Companion = r0
            return
    }

    public H(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.javaName = r3
            return
    }

    public static jk.H valueOf(java.lang.String r1) {
            java.lang.Class<jk.H> r0 = jk.H.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            jk.H r1 = (jk.H) r1
            return r1
    }

    public static jk.H[] values() {
            jk.H[] r0 = jk.H.$VALUES
            java.lang.Object r0 = r0.clone()
            jk.H[] r0 = (jk.H[]) r0
            return r0
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.javaName
            return r0
    }
}
