package p148gg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements p040bg.m<p040bg.k, p040bg.k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.logging.Logger f58850a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements p040bg.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p040bg.l<p040bg.k> f58851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f58852b;

        public a(p040bg.l r3) {
                r2 = this;
                r0 = 0
                r2.<init>()
                r1 = 1
                byte[] r1 = new byte[r1]
                r1[r0] = r0
                r2.f58852b = r1
                r2.f58851a = r3
                return
        }

        @Override // p040bg.k
        public final void a(byte[] r8, byte[] r9) throws java.security.GeneralSecurityException {
                r7 = this;
                int r0 = r8.length
                r1 = 5
                if (r0 <= r1) goto L81
                byte[] r0 = java.util.Arrays.copyOf(r8, r1)
                int r2 = r8.length
                byte[] r1 = java.util.Arrays.copyOfRange(r8, r1, r2)
                bg.l<bg.k> r2 = r7.f58851a
                java.util.List r0 = r2.a(r0)
                java.util.Iterator r0 = r0.iterator()
            L17:
                boolean r3 = r0.hasNext()
                if (r3 == 0) goto L5b
                java.lang.Object r3 = r0.next()
                bg.l$a r3 = (bg.l.a) r3
                ig.I r4 = r3.f36141d     // Catch: java.security.GeneralSecurityException -> L3f
                ig.I r5 = p187ig.I.LEGACY     // Catch: java.security.GeneralSecurityException -> L3f
                boolean r4 = r4.equals(r5)     // Catch: java.security.GeneralSecurityException -> L3f
                P r3 = r3.f36138a
                if (r4 == 0) goto L41
                bg.k r3 = (p040bg.k) r3     // Catch: java.security.GeneralSecurityException -> L3f
                byte[] r4 = r7.f58852b     // Catch: java.security.GeneralSecurityException -> L3f
                byte[][] r4 = new byte[][]{r9, r4}     // Catch: java.security.GeneralSecurityException -> L3f
                byte[] r4 = p208jg.f.a(r4)     // Catch: java.security.GeneralSecurityException -> L3f
                r3.a(r1, r4)     // Catch: java.security.GeneralSecurityException -> L3f
                goto L78
            L3f:
                r3 = move-exception
                goto L47
            L41:
                bg.k r3 = (p040bg.k) r3     // Catch: java.security.GeneralSecurityException -> L3f
                r3.a(r1, r9)     // Catch: java.security.GeneralSecurityException -> L3f
                goto L78
            L47:
                java.util.logging.Logger r4 = p148gg.e.f58850a
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "tag prefix matches a key, but cannot verify: "
                r5.<init>(r6)
                r5.append(r3)
                java.lang.String r3 = r5.toString()
                r4.info(r3)
                goto L17
            L5b:
                byte[] r7 = p040bg.b.f36120a
                java.util.List r7 = r2.a(r7)
                java.util.Iterator r7 = r7.iterator()
            L65:
                boolean r0 = r7.hasNext()
                if (r0 == 0) goto L79
                java.lang.Object r0 = r7.next()
                bg.l$a r0 = (bg.l.a) r0
                P r0 = r0.f36138a     // Catch: java.security.GeneralSecurityException -> L65
                bg.k r0 = (p040bg.k) r0     // Catch: java.security.GeneralSecurityException -> L65
                r0.a(r8, r9)     // Catch: java.security.GeneralSecurityException -> L65
            L78:
                return
            L79:
                java.security.GeneralSecurityException r7 = new java.security.GeneralSecurityException
                java.lang.String r8 = "invalid MAC"
                r7.<init>(r8)
                throw r7
            L81:
                java.security.GeneralSecurityException r7 = new java.security.GeneralSecurityException
                java.lang.String r8 = "tag too short"
                r7.<init>(r8)
                throw r7
        }

        @Override // p040bg.k
        public final byte[] b(byte[] r4) throws java.security.GeneralSecurityException {
                r3 = this;
                bg.l<bg.k> r0 = r3.f58851a
                bg.l$a<P> r1 = r0.f36136b
                ig.I r1 = r1.f36141d
                ig.I r2 = p187ig.I.LEGACY
                boolean r1 = r1.equals(r2)
                if (r1 == 0) goto L31
                bg.l$a<P> r1 = r0.f36136b
                byte[] r1 = r1.a()
                bg.l$a<P> r0 = r0.f36136b
                P r0 = r0.f36138a
                bg.k r0 = (p040bg.k) r0
                byte[] r3 = r3.f58852b
                byte[][] r3 = new byte[][]{r4, r3}
                byte[] r3 = p208jg.f.a(r3)
                byte[] r3 = r0.b(r3)
                byte[][] r3 = new byte[][]{r1, r3}
                byte[] r3 = p208jg.f.a(r3)
                return r3
            L31:
                bg.l$a<P> r3 = r0.f36136b
                byte[] r3 = r3.a()
                bg.l$a<P> r0 = r0.f36136b
                P r0 = r0.f36138a
                bg.k r0 = (p040bg.k) r0
                byte[] r4 = r0.b(r4)
                byte[][] r3 = new byte[][]{r3, r4}
                byte[] r3 = p208jg.f.a(r3)
                return r3
        }
    }

    static {
            java.lang.Class<gg.e> r0 = p148gg.e.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            p148gg.e.f58850a = r0
            return
    }

    public e() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p040bg.m
    public final p040bg.k a(p040bg.l<p040bg.k> r1) throws java.security.GeneralSecurityException {
            r0 = this;
            gg.e$a r0 = new gg.e$a
            r0.<init>(r1)
            return r0
    }

    @Override // p040bg.m
    public final java.lang.Class<p040bg.k> b() {
            r0 = this;
            java.lang.Class<bg.k> r0 = p040bg.k.class
            return r0
    }

    @Override // p040bg.m
    public final java.lang.Class<p040bg.k> c() {
            r0 = this;
            java.lang.Class<bg.k> r0 = p040bg.k.class
            return r0
    }
}
