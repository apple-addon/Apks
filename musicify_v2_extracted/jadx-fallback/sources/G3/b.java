package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G3.a f4543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public F3.n f4546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.io.File f4548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.io.OutputStream f4549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4551i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public G3.p f4552j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends G3.a.C0053a {
    }

    public b(G3.a r3) {
            r2 = this;
            r2.<init>()
            r3.getClass()
            r2.f4543a = r3
            r0 = 5242880(0x500000, double:2.590327E-317)
            r2.f4544b = r0
            r3 = 20480(0x5000, float:2.8699E-41)
            r2.f4545c = r3
            return
    }

    public final void a() throws G3.b.a {
            r1 = this;
            F3.n r0 = r1.f4546d
            if (r0 != 0) goto L5
            return
        L5:
            r1.b()     // Catch: java.io.IOException -> L9
            return
        L9:
            r1 = move-exception
            G3.b$a r0 = new G3.b$a
            r0.<init>(r1)
            throw r0
    }

    public final void b() throws java.io.IOException {
            r4 = this;
            java.io.OutputStream r0 = r4.f4549g
            if (r0 != 0) goto L5
            return
        L5:
            r1 = 0
            r0.flush()     // Catch: java.lang.Throwable -> L1c
            java.io.OutputStream r0 = r4.f4549g
            C3.d0.h(r0)
            r4.f4549g = r1
            java.io.File r0 = r4.f4548f
            r4.f4548f = r1
            G3.a r1 = r4.f4543a
            long r2 = r4.f4550h
            r1.commitFile(r0, r2)
            return
        L1c:
            r0 = move-exception
            java.io.OutputStream r2 = r4.f4549g
            C3.d0.h(r2)
            r4.f4549g = r1
            java.io.File r2 = r4.f4548f
            r4.f4548f = r1
            r2.delete()
            throw r0
    }

    public final void c(F3.n r11) throws java.io.IOException {
            r10 = this;
            long r0 = r11.f3765g
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto La
        L8:
            r8 = r2
            goto L14
        La:
            long r2 = r10.f4551i
            long r0 = r0 - r2
            long r2 = r10.f4547e
            long r2 = java.lang.Math.min(r0, r2)
            goto L8
        L14:
            int r0 = C3.d0.f1720a
            long r0 = r11.f3764f
            long r2 = r10.f4551i
            long r6 = r0 + r2
            G3.a r4 = r10.f4543a
            java.lang.String r5 = r11.f3766h
            java.io.File r11 = r4.startFile(r5, r6, r8)
            r10.f4548f = r11
            java.io.FileOutputStream r11 = new java.io.FileOutputStream
            java.io.File r0 = r10.f4548f
            r11.<init>(r0)
            int r0 = r10.f4545c
            if (r0 <= 0) goto L45
            G3.p r1 = r10.f4552j
            if (r1 != 0) goto L3d
            G3.p r1 = new G3.p
            r1.<init>(r11, r0)
            r10.f4552j = r1
            goto L40
        L3d:
            r1.a(r11)
        L40:
            G3.p r11 = r10.f4552j
            r10.f4549g = r11
            goto L47
        L45:
            r10.f4549g = r11
        L47:
            r0 = 0
            r10.f4550h = r0
            return
    }
}
