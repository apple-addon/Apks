package F3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends F3.AbstractC1119b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public F3.n f3735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f3736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3738h;

    @Override // F3.f
    public final long b(F3.n r8) throws java.io.IOException {
            r7 = this;
            r7.e(r8)
            r7.f3735e = r8
            android.net.Uri r0 = r8.f3759a
            android.net.Uri r0 = r0.normalizeScheme()
            java.lang.String r1 = r0.getScheme()
            java.lang.String r2 = "data"
            boolean r2 = r2.equals(r1)
            java.lang.String r3 = "Unsupported scheme: %s"
            F3.m.q(r2, r3, r1)
            java.lang.String r1 = r0.getSchemeSpecificPart()
            int r2 = C3.d0.f1720a
            r2 = -1
            java.lang.String r3 = ","
            java.lang.String[] r1 = r1.split(r3, r2)
            int r2 = r1.length
            r3 = 0
            r4 = 1
            r5 = 2
            r6 = 0
            if (r2 != r5) goto L95
            r0 = r1[r4]
            r1 = r1[r3]
            java.lang.String r2 = ";base64"
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L4e
            byte[] r1 = android.util.Base64.decode(r0, r3)     // Catch: java.lang.IllegalArgumentException -> L41
            r7.f3736f = r1     // Catch: java.lang.IllegalArgumentException -> L41
            goto L60
        L41:
            r7 = move-exception
            java.lang.String r8 = "Error while parsing Base64 encoded string: "
            java.lang.String r8 = A.b.e(r8, r0)
            z3.B r0 = new z3.B
            r0.<init>(r8, r7, r4, r3)
            throw r0
        L4e:
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.US_ASCII
            java.lang.String r1 = r1.name()
            java.lang.String r0 = java.net.URLDecoder.decode(r0, r1)
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r0 = r0.getBytes(r1)
            r7.f3736f = r0
        L60:
            byte[] r0 = r7.f3736f
            int r1 = r0.length
            long r1 = (long) r1
            long r3 = r8.f3764f
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 > 0) goto L8b
            int r1 = (int) r3
            r7.f3737g = r1
            int r0 = r0.length
            int r0 = r0 - r1
            r7.f3738h = r0
            r1 = -1
            long r3 = r8.f3765g
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 == 0) goto L81
            long r5 = (long) r0
            long r5 = java.lang.Math.min(r5, r3)
            int r0 = (int) r5
            r7.f3738h = r0
        L81:
            r7.f(r8)
            if (r1 == 0) goto L87
            return r3
        L87:
            int r7 = r7.f3738h
            long r7 = (long) r7
            return r7
        L8b:
            r7.f3736f = r6
            F3.k r7 = new F3.k
            r8 = 2008(0x7d8, float:2.814E-42)
            r7.<init>(r8)
            throw r7
        L95:
            java.lang.String r7 = "Unexpected URI format: "
            java.lang.String r7 = J3.C.e(r0, r7)
            z3.B r8 = new z3.B
            r8.<init>(r7, r6, r4, r3)
            throw r8
    }

    @Override // F3.f
    public final void close() {
            r2 = this;
            byte[] r0 = r2.f3736f
            r1 = 0
            if (r0 == 0) goto La
            r2.f3736f = r1
            r2.d()
        La:
            r2.f3735e = r1
            return
    }

    @Override // F3.f
    public final android.net.Uri getUri() {
            r0 = this;
            F3.n r0 = r0.f3735e
            if (r0 == 0) goto L7
            android.net.Uri r0 = r0.f3759a
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] r3, int r4, int r5) {
            r2 = this;
            if (r5 != 0) goto L4
            r2 = 0
            return r2
        L4:
            int r0 = r2.f3738h
            if (r0 != 0) goto La
            r2 = -1
            return r2
        La:
            int r5 = java.lang.Math.min(r5, r0)
            byte[] r0 = r2.f3736f
            int r1 = C3.d0.f1720a
            int r1 = r2.f3737g
            java.lang.System.arraycopy(r0, r1, r3, r4, r5)
            int r3 = r2.f3737g
            int r3 = r3 + r5
            r2.f3737g = r3
            int r3 = r2.f3738h
            int r3 = r3 - r5
            r2.f3738h = r3
            r2.c(r5)
            return r5
    }
}
