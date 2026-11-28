package p481xg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements p481xg.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.nio.charset.Charset f83886c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.File f83887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p481xg.i f83888b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f83889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f83890b;

        public a(byte[] r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f83889a = r1
                r0.f83890b = r2
                return
        }
    }

    static {
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            p481xg.k.f83886c = r0
            return
    }

    public k(java.io.File r1) {
            r0 = this;
            r0.<init>()
            r0.f83887a = r1
            return
    }

    @Override // p481xg.d
    public final void a() {
            r1 = this;
            xg.i r0 = r1.f83888b
            p443vg.C6353h.b(r0)
            r0 = 0
            r1.f83888b = r0
            return
    }

    @Override // p481xg.d
    public final java.lang.String b() {
            r2 = this;
            byte[] r2 = r2.c()
            if (r2 == 0) goto Le
            java.lang.String r0 = new java.lang.String
            java.nio.charset.Charset r1 = p481xg.k.f83886c
            r0.<init>(r2, r1)
            return r0
        Le:
            r2 = 0
            return r2
    }

    @Override // p481xg.d
    public final byte[] c() {
            r5 = this;
            java.io.File r0 = r5.f83887a
            boolean r1 = r0.exists()
            r2 = 0
            r3 = 0
            if (r1 != 0) goto Lc
        La:
            r5 = r2
            goto L3b
        Lc:
            xg.i r1 = r5.f83888b
            if (r1 != 0) goto L1b
            xg.i r1 = new xg.i     // Catch: java.io.IOException -> L18
            r1.<init>(r0)     // Catch: java.io.IOException -> L18
            r5.f83888b = r1     // Catch: java.io.IOException -> L18
            goto L1b
        L18:
            java.util.Objects.toString(r0)
        L1b:
            xg.i r0 = r5.f83888b
            if (r0 != 0) goto L20
            goto La
        L20:
            int[] r1 = new int[]{r3}
            int r0 = r0.n()
            byte[] r0 = new byte[r0]
            xg.i r5 = r5.f83888b     // Catch: java.io.IOException -> L34
            xg.j r4 = new xg.j     // Catch: java.io.IOException -> L34
            r4.<init>(r0, r1)     // Catch: java.io.IOException -> L34
            r5.c(r4)     // Catch: java.io.IOException -> L34
        L34:
            xg.k$a r5 = new xg.k$a
            r1 = r1[r3]
            r5.<init>(r0, r1)
        L3b:
            if (r5 != 0) goto L3e
            return r2
        L3e:
            int r0 = r5.f83890b
            byte[] r1 = new byte[r0]
            byte[] r5 = r5.f83889a
            java.lang.System.arraycopy(r5, r3, r1, r3, r0)
            return r1
    }

    @Override // p481xg.d
    public final void d() {
            r0 = this;
            r0.a()
            java.io.File r0 = r0.f83887a
            r0.delete()
            return
    }

    @Override // p481xg.d
    public final void e(long r5, java.lang.String r7) {
            r4 = this;
            java.io.File r0 = r4.f83887a
            xg.i r1 = r4.f83888b
            if (r1 != 0) goto L11
            xg.i r1 = new xg.i     // Catch: java.io.IOException -> Le
            r1.<init>(r0)     // Catch: java.io.IOException -> Le
            r4.f83888b = r1     // Catch: java.io.IOException -> Le
            goto L11
        Le:
            java.util.Objects.toString(r0)
        L11:
            java.lang.String r0 = " "
            java.lang.String r1 = "..."
            xg.i r2 = r4.f83888b
            if (r2 != 0) goto L1a
            goto L7a
        L1a:
            if (r7 != 0) goto L1e
            java.lang.String r7 = "null"
        L1e:
            int r2 = r7.length()     // Catch: java.io.IOException -> L7a
            r3 = 16384(0x4000, float:2.2959E-41)
            if (r2 <= r3) goto L3b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L7a
            r2.<init>(r1)     // Catch: java.io.IOException -> L7a
            int r1 = r7.length()     // Catch: java.io.IOException -> L7a
            int r1 = r1 - r3
            java.lang.String r7 = r7.substring(r1)     // Catch: java.io.IOException -> L7a
            r2.append(r7)     // Catch: java.io.IOException -> L7a
            java.lang.String r7 = r2.toString()     // Catch: java.io.IOException -> L7a
        L3b:
            java.lang.String r1 = "\r"
            java.lang.String r7 = r7.replaceAll(r1, r0)     // Catch: java.io.IOException -> L7a
            java.lang.String r1 = "\n"
            java.lang.String r7 = r7.replaceAll(r1, r0)     // Catch: java.io.IOException -> L7a
            java.util.Locale r0 = java.util.Locale.US     // Catch: java.io.IOException -> L7a
            java.lang.String r1 = "%d %s%n"
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.io.IOException -> L7a
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r7}     // Catch: java.io.IOException -> L7a
            java.lang.String r5 = java.lang.String.format(r0, r1, r5)     // Catch: java.io.IOException -> L7a
            java.nio.charset.Charset r6 = p481xg.k.f83886c     // Catch: java.io.IOException -> L7a
            byte[] r5 = r5.getBytes(r6)     // Catch: java.io.IOException -> L7a
            xg.i r6 = r4.f83888b     // Catch: java.io.IOException -> L7a
            r6.a(r5)     // Catch: java.io.IOException -> L7a
        L62:
            xg.i r5 = r4.f83888b     // Catch: java.io.IOException -> L7a
            boolean r5 = r5.h()     // Catch: java.io.IOException -> L7a
            if (r5 != 0) goto L7a
            xg.i r5 = r4.f83888b     // Catch: java.io.IOException -> L7a
            int r5 = r5.n()     // Catch: java.io.IOException -> L7a
            r6 = 65536(0x10000, float:9.1835E-41)
            if (r5 <= r6) goto L7a
            xg.i r5 = r4.f83888b     // Catch: java.io.IOException -> L7a
            r5.k()     // Catch: java.io.IOException -> L7a
            goto L62
        L7a:
            return
    }
}
