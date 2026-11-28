package p062cg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p040bg.m<p040bg.a, p040bg.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.logging.Logger f37288a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements p040bg.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p040bg.l<p040bg.a> f37289a;

        public a(p040bg.l r1) {
                r0 = this;
                r0.<init>()
                r0.f37289a = r1
                return
        }

        @Override // p040bg.a
        public final byte[] a(byte[] r2, byte[] r3) throws java.security.GeneralSecurityException {
                r1 = this;
                bg.l<bg.a> r1 = r1.f37289a
                bg.l$a<P> r0 = r1.f36136b
                byte[] r0 = r0.a()
                bg.l$a<P> r1 = r1.f36136b
                P r1 = r1.f36138a
                bg.a r1 = (p040bg.a) r1
                byte[] r1 = r1.a(r2, r3)
                byte[][] r1 = new byte[][]{r0, r1}
                byte[] r1 = p208jg.f.a(r1)
                return r1
        }

        @Override // p040bg.a
        public final byte[] b(byte[] r7, byte[] r8) throws java.security.GeneralSecurityException {
                r6 = this;
                int r0 = r7.length
                bg.l<bg.a> r6 = r6.f37289a
                r1 = 5
                if (r0 <= r1) goto L46
                r0 = 0
                byte[] r0 = java.util.Arrays.copyOfRange(r7, r0, r1)
                int r2 = r7.length
                byte[] r1 = java.util.Arrays.copyOfRange(r7, r1, r2)
                java.util.List r0 = r6.a(r0)
                java.util.Iterator r0 = r0.iterator()
            L18:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L46
                java.lang.Object r2 = r0.next()
                bg.l$a r2 = (bg.l.a) r2
                P r2 = r2.f36138a     // Catch: java.security.GeneralSecurityException -> L2d
                bg.a r2 = (p040bg.a) r2     // Catch: java.security.GeneralSecurityException -> L2d
                byte[] r6 = r2.b(r1, r8)     // Catch: java.security.GeneralSecurityException -> L2d
                return r6
            L2d:
                r2 = move-exception
                java.util.logging.Logger r3 = p062cg.b.f37288a
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r5 = "ciphertext prefix matches a key, but cannot decrypt: "
                r4.<init>(r5)
                java.lang.String r2 = r2.toString()
                r4.append(r2)
                java.lang.String r2 = r4.toString()
                r3.info(r2)
                goto L18
            L46:
                byte[] r0 = p040bg.b.f36120a
                java.util.List r6 = r6.a(r0)
                java.util.Iterator r6 = r6.iterator()
            L50:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto L65
                java.lang.Object r0 = r6.next()
                bg.l$a r0 = (bg.l.a) r0
                P r0 = r0.f36138a     // Catch: java.security.GeneralSecurityException -> L50
                bg.a r0 = (p040bg.a) r0     // Catch: java.security.GeneralSecurityException -> L50
                byte[] r6 = r0.b(r7, r8)     // Catch: java.security.GeneralSecurityException -> L50
                return r6
            L65:
                java.security.GeneralSecurityException r6 = new java.security.GeneralSecurityException
                java.lang.String r7 = "decryption failed"
                r6.<init>(r7)
                throw r6
        }
    }

    static {
            java.lang.Class<cg.b> r0 = p062cg.b.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            p062cg.b.f37288a = r0
            return
    }

    public b() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p040bg.m
    public final p040bg.a a(p040bg.l<p040bg.a> r1) throws java.security.GeneralSecurityException {
            r0 = this;
            cg.b$a r0 = new cg.b$a
            r0.<init>(r1)
            return r0
    }

    @Override // p040bg.m
    public final java.lang.Class<p040bg.a> b() {
            r0 = this;
            java.lang.Class<bg.a> r0 = p040bg.a.class
            return r0
    }

    @Override // p040bg.m
    public final java.lang.Class<p040bg.a> c() {
            r0 = this;
            java.lang.Class<bg.a> r0 = p040bg.a.class
            return r0
    }
}
