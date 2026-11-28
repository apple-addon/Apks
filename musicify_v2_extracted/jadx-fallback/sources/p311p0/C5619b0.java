package p311p0;

/* JADX INFO: renamed from: p0.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5619b0 implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p311p0.C5619b0 f67579a = null;

    static {
            p0.b0 r0 = new p0.b0
            r0.<init>()
            p311p0.C5619b0.f67579a = r0
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r7, java.util.List<? extends p252m1.Z> r8, long r9) {
            r6 = this;
            java.util.ArrayList r6 = new java.util.ArrayList
            int r0 = r8.size()
            r6.<init>(r0)
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
            r2 = r1
            r3 = r2
        L13:
            if (r1 >= r0) goto L31
            java.lang.Object r4 = r8.get(r1)
            m1.Z r4 = (p252m1.Z) r4
            m1.y0 r4 = r4.z(r9)
            int r5 = r4.f65019a
            int r2 = java.lang.Math.max(r2, r5)
            int r5 = r4.f65020b
            int r3 = java.lang.Math.max(r3, r5)
            r6.add(r4)
            int r1 = r1 + 1
            goto L13
        L31:
            D0.g r8 = new D0.g
            r9 = 9
            r8.<init>(r6, r9)
            bi.y r6 = p042bi.y.f36259a
            m1.b0 r6 = r7.G0(r2, r3, r6, r8)
            return r6
    }
}
