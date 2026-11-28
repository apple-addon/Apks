package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements O3.o.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f14474a;

    public i(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f14474a = r1
            return
    }

    @Override // O3.o.b
    public final O3.o a(O3.o.a r4) throws java.io.IOException {
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L7
            goto L17
        L7:
            android.content.Context r3 = r3.f14474a
            if (r3 == 0) goto L4b
            android.content.pm.PackageManager r3 = r3.getPackageManager()
            java.lang.String r0 = "com.amazon.hardware.tv_screen"
            boolean r3 = r3.hasSystemFeature(r0)
            if (r3 == 0) goto L4b
        L17:
            z3.r r3 = r4.f14482c
            java.lang.String r3 = r3.f86915o
            int r3 = p509z3.A.h(r3)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Creating an asynchronous MediaCodec adapter for track type "
            r0.<init>(r1)
            java.lang.String r1 = C3.d0.D(r3)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.f(r0)
            O3.e$a r0 = new O3.e$a
            O3.c r1 = new O3.c
            r1.<init>(r3)
            O3.d r2 = new O3.d
            r2.<init>(r3)
            r0.<init>(r1, r2)
            r3 = 1
            r0.f14443c = r3
            O3.e r3 = r0.b(r4)
            return r3
        L4b:
            O3.A$a r3 = new O3.A$a
            r3.<init>()
            O3.o r3 = r3.a(r4)
            return r3
    }
}
