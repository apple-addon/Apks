package F3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B implements F3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F3.f f3708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G3.b f3709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3711d;

    public B(F3.f r1, G3.b r2) {
            r0 = this;
            r0.<init>()
            r0.f3708a = r1
            r2.getClass()
            r0.f3709b = r2
            return
    }

    @Override // F3.f
    public final void a(F3.C r1) {
            r0 = this;
            r1.getClass()
            F3.f r0 = r0.f3708a
            r0.a(r1)
            return
    }

    @Override // F3.f
    public final long b(F3.n r9) throws java.io.IOException {
            r8 = this;
            F3.f r0 = r8.f3708a
            long r0 = r0.b(r9)
            r8.f3711d = r0
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Lf
            return r2
        Lf:
            long r4 = r9.f3765g
            r6 = -1
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L1f
            int r4 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r4 == 0) goto L1f
            F3.n r9 = r9.b(r2, r0)
        L1f:
            r0 = 1
            r8.f3710c = r0
            G3.b r0 = r8.f3709b
            r0.getClass()
            java.lang.String r1 = r9.f3766h
            r1.getClass()
            long r4 = r9.f3765g
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            int r4 = r9.f3767i
            if (r1 != 0) goto L3d
            r1 = r4 & 2
            r5 = 2
            if (r1 != r5) goto L3d
            r9 = 0
            r0.f4546d = r9
            goto L52
        L3d:
            r0.f4546d = r9
            r1 = 4
            r4 = r4 & r1
            if (r4 != r1) goto L46
            long r4 = r0.f4544b
            goto L4b
        L46:
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L4b:
            r0.f4547e = r4
            r0.f4551i = r2
            r0.c(r9)     // Catch: java.io.IOException -> L55
        L52:
            long r8 = r8.f3711d
            return r8
        L55:
            r8 = move-exception
            G3.b$a r9 = new G3.b$a
            r9.<init>(r8)
            throw r9
    }

    @Override // F3.f
    public final void close() throws java.io.IOException {
            r4 = this;
            G3.b r0 = r4.f3709b
            r1 = 0
            F3.f r2 = r4.f3708a     // Catch: java.lang.Throwable -> L12
            r2.close()     // Catch: java.lang.Throwable -> L12
            boolean r2 = r4.f3710c
            if (r2 == 0) goto L11
            r4.f3710c = r1
            r0.a()
        L11:
            return
        L12:
            r2 = move-exception
            boolean r3 = r4.f3710c
            if (r3 == 0) goto L1c
            r4.f3710c = r1
            r0.a()
        L1c:
            throw r2
    }

    @Override // F3.f
    public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            F3.f r0 = r0.f3708a
            java.util.Map r0 = r0.getResponseHeaders()
            return r0
    }

    @Override // F3.f
    public final android.net.Uri getUri() {
            r0 = this;
            F3.f r0 = r0.f3708a
            android.net.Uri r0 = r0.getUri()
            return r0
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] r10, int r11, int r12) throws java.io.IOException {
            r9 = this;
            long r0 = r9.f3711d
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto La
            r9 = -1
            return r9
        La:
            F3.f r0 = r9.f3708a
            int r12 = r0.read(r10, r11, r12)
            if (r12 <= 0) goto L60
            G3.b r0 = r9.f3709b
            F3.n r1 = r0.f4546d
            if (r1 != 0) goto L19
            goto L54
        L19:
            r2 = 0
        L1a:
            if (r2 >= r12) goto L54
            long r3 = r0.f4550h     // Catch: java.io.IOException -> L4d
            long r5 = r0.f4547e     // Catch: java.io.IOException -> L4d
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L2a
            r0.b()     // Catch: java.io.IOException -> L4d
            r0.c(r1)     // Catch: java.io.IOException -> L4d
        L2a:
            int r3 = r12 - r2
            long r3 = (long) r3     // Catch: java.io.IOException -> L4d
            long r5 = r0.f4547e     // Catch: java.io.IOException -> L4d
            long r7 = r0.f4550h     // Catch: java.io.IOException -> L4d
            long r5 = r5 - r7
            long r3 = java.lang.Math.min(r3, r5)     // Catch: java.io.IOException -> L4d
            int r3 = (int) r3     // Catch: java.io.IOException -> L4d
            java.io.OutputStream r4 = r0.f4549g     // Catch: java.io.IOException -> L4d
            int r5 = C3.d0.f1720a     // Catch: java.io.IOException -> L4d
            int r5 = r11 + r2
            r4.write(r10, r5, r3)     // Catch: java.io.IOException -> L4d
            int r2 = r2 + r3
            long r4 = r0.f4550h     // Catch: java.io.IOException -> L4d
            long r6 = (long) r3     // Catch: java.io.IOException -> L4d
            long r4 = r4 + r6
            r0.f4550h = r4     // Catch: java.io.IOException -> L4d
            long r3 = r0.f4551i     // Catch: java.io.IOException -> L4d
            long r3 = r3 + r6
            r0.f4551i = r3     // Catch: java.io.IOException -> L4d
            goto L1a
        L4d:
            r9 = move-exception
            G3.b$a r10 = new G3.b$a
            r10.<init>(r9)
            throw r10
        L54:
            long r10 = r9.f3711d
            r0 = -1
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 == 0) goto L60
            long r0 = (long) r12
            long r10 = r10 - r0
            r9.f3711d = r10
        L60:
            return r12
    }
}
