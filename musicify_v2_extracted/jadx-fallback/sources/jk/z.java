package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum z extends java.lang.Enum<jk.z> {
    private static final /* synthetic */ jk.z[] $VALUES = null;
    public static final jk.z.a Companion = null;
    public static final jk.z H2_PRIOR_KNOWLEDGE = null;
    public static final jk.z HTTP_1_0 = null;
    public static final jk.z HTTP_1_1 = null;
    public static final jk.z HTTP_2 = null;
    public static final jk.z QUIC = null;

    @p020ai.InterfaceC2824d
    public static final jk.z SPDY_3 = null;
    private final java.lang.String protocol;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static jk.z a(java.lang.String r2) throws java.io.IOException {
                jk.z r0 = jk.z.HTTP_1_0
                java.lang.String r1 = jk.z.a(r0)
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto Ld
                return r0
            Ld:
                jk.z r0 = jk.z.HTTP_1_1
                java.lang.String r1 = jk.z.a(r0)
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L1a
                return r0
            L1a:
                jk.z r0 = jk.z.H2_PRIOR_KNOWLEDGE
                java.lang.String r1 = jk.z.a(r0)
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L27
                return r0
            L27:
                jk.z r0 = jk.z.HTTP_2
                java.lang.String r1 = jk.z.a(r0)
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L34
                return r0
            L34:
                jk.z r0 = jk.z.SPDY_3
                java.lang.String r1 = jk.z.a(r0)
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L41
                return r0
            L41:
                jk.z r0 = jk.z.QUIC
                java.lang.String r1 = jk.z.a(r0)
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L4e
                return r0
            L4e:
                java.io.IOException r0 = new java.io.IOException
                java.lang.String r1 = "Unexpected protocol: "
                java.lang.String r2 = r1.concat(r2)
                r0.<init>(r2)
                throw r0
        }
    }

    static {
            jk.z r0 = new jk.z
            java.lang.String r1 = "http/1.0"
            java.lang.String r2 = "HTTP_1_0"
            r3 = 0
            r0.<init>(r2, r3, r1)
            jk.z.HTTP_1_0 = r0
            jk.z r1 = new jk.z
            java.lang.String r2 = "http/1.1"
            java.lang.String r3 = "HTTP_1_1"
            r4 = 1
            r1.<init>(r3, r4, r2)
            jk.z.HTTP_1_1 = r1
            jk.z r2 = new jk.z
            java.lang.String r3 = "spdy/3.1"
            java.lang.String r4 = "SPDY_3"
            r5 = 2
            r2.<init>(r4, r5, r3)
            jk.z.SPDY_3 = r2
            jk.z r3 = new jk.z
            java.lang.String r4 = "h2"
            java.lang.String r5 = "HTTP_2"
            r6 = 3
            r3.<init>(r5, r6, r4)
            jk.z.HTTP_2 = r3
            jk.z r4 = new jk.z
            java.lang.String r5 = "h2_prior_knowledge"
            java.lang.String r6 = "H2_PRIOR_KNOWLEDGE"
            r7 = 4
            r4.<init>(r6, r7, r5)
            jk.z.H2_PRIOR_KNOWLEDGE = r4
            jk.z r5 = new jk.z
            java.lang.String r6 = "quic"
            java.lang.String r7 = "QUIC"
            r8 = 5
            r5.<init>(r7, r8, r6)
            jk.z.QUIC = r5
            jk.z[] r0 = new jk.z[]{r0, r1, r2, r3, r4, r5}
            jk.z.$VALUES = r0
            jk.z$a r0 = new jk.z$a
            r0.<init>()
            jk.z.Companion = r0
            return
    }

    public z(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.protocol = r3
            return
    }

    public static final /* synthetic */ java.lang.String a(jk.z r0) {
            java.lang.String r0 = r0.protocol
            return r0
    }

    public static jk.z valueOf(java.lang.String r1) {
            java.lang.Class<jk.z> r0 = jk.z.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            jk.z r1 = (jk.z) r1
            return r1
    }

    public static jk.z[] values() {
            jk.z[] r0 = jk.z.$VALUES
            java.lang.Object r0 = r0.clone()
            jk.z[] r0 = (jk.z[]) r0
            return r0
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.protocol
            return r0
    }
}
