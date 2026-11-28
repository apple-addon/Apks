package p252m1;

/* JADX INFO: renamed from: m1.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5481z implements p252m1.InterfaceC5440d0, p252m1.InterfaceC5474v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p252m1.InterfaceC5474v f65025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O1.n f65026b;

    public C5481z(p252m1.InterfaceC5474v r1, O1.n r2) {
            r0 = this;
            r0.<init>()
            r0.f65025a = r1
            r0.f65026b = r2
            return
    }

    @Override // O1.c
    public final float A1(float r1) {
            r0 = this;
            m1.v r0 = r0.f65025a
            float r0 = r0.A1(r1)
            return r0
    }

    @Override // O1.c
    public final long B(float r1) {
            r0 = this;
            m1.v r0 = r0.f65025a
            long r0 = r0.B(r1)
            return r0
    }

    @Override // O1.c
    public final long C(long r1) {
            r0 = this;
            m1.v r0 = r0.f65025a
            long r0 = r0.C(r1)
            return r0
    }

    @Override // O1.c
    public final float H0(long r1) {
            r0 = this;
            m1.v r0 = r0.f65025a
            float r0 = r0.H0(r1)
            return r0
    }

    @Override // O1.c
    public final float K(long r1) {
            r0 = this;
            m1.v r0 = r0.f65025a
            float r0 = r0.K(r1)
            return r0
    }

    @Override // O1.c
    public final long U(float r1) {
            r0 = this;
            m1.v r0 = r0.f65025a
            long r0 = r0.U(r1)
            return r0
    }

    @Override // O1.c
    public final long U1(long r1) {
            r0 = this;
            m1.v r0 = r0.f65025a
            long r0 = r0.U1(r1)
            return r0
    }

    @Override // p252m1.InterfaceC5440d0
    public final p252m1.InterfaceC5436b0 e2(int r1, int r2, java.util.Map r3, androidx.compose.ui.platform.a.C0347a.c r4, p308oi.l r5) {
            r0 = this;
            r0 = 0
            if (r1 >= 0) goto L4
            r1 = r0
        L4:
            if (r2 >= 0) goto L7
            r2 = r0
        L7:
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r5 = r1 & r0
            if (r5 != 0) goto L11
            r0 = r0 & r2
            if (r0 != 0) goto L11
            goto L2f
        L11:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "Size("
            r0.<init>(r5)
            r0.append(r1)
            java.lang.String r5 = " x "
            r0.append(r5)
            r0.append(r2)
            java.lang.String r5 = ") is out of range. Each dimension must be between 0 and 16777215."
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            p234l1.a.b(r0)
        L2f:
            m1.y r0 = new m1.y
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // O1.c
    public final float getDensity() {
            r0 = this;
            m1.v r0 = r0.f65025a
            float r0 = r0.getDensity()
            return r0
    }

    @Override // p252m1.InterfaceC5474v
    public final O1.n getLayoutDirection() {
            r0 = this;
            O1.n r0 = r0.f65026b
            return r0
    }

    @Override // p252m1.InterfaceC5474v
    public final boolean k0() {
            r0 = this;
            m1.v r0 = r0.f65025a
            boolean r0 = r0.k0()
            return r0
    }

    @Override // O1.c
    public final float q1(int r1) {
            r0 = this;
            m1.v r0 = r0.f65025a
            float r0 = r0.q1(r1)
            return r0
    }

    @Override // O1.c
    public final float r1(float r1) {
            r0 = this;
            m1.v r0 = r0.f65025a
            float r0 = r0.r1(r1)
            return r0
    }

    @Override // O1.c
    public final int x0(float r1) {
            r0 = this;
            m1.v r0 = r0.f65025a
            int r0 = r0.x0(r1)
            return r0
    }

    @Override // O1.c
    public final float y1() {
            r0 = this;
            m1.v r0 = r0.f65025a
            float r0 = r0.y1()
            return r0
    }
}
