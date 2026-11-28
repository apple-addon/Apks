package p252m1;

/* JADX INFO: renamed from: m1.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5444f0 implements p252m1.Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p252m1.InterfaceC5472u f64971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p252m1.EnumC5448h0 f64972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p252m1.EnumC5450i0 f64973c;

    public C5444f0(p252m1.InterfaceC5472u r1, p252m1.EnumC5448h0 r2, p252m1.EnumC5450i0 r3) {
            r0 = this;
            r0.<init>()
            r0.f64971a = r1
            r0.f64972b = r2
            r0.f64973c = r3
            return
    }

    @Override // p252m1.InterfaceC5472u
    public final java.lang.Object d() {
            r0 = this;
            m1.u r0 = r0.f64971a
            java.lang.Object r0 = r0.d()
            return r0
    }

    @Override // p252m1.InterfaceC5472u
    public final int f(int r1) {
            r0 = this;
            m1.u r0 = r0.f64971a
            int r0 = r0.f(r1)
            return r0
    }

    @Override // p252m1.InterfaceC5472u
    public final int o(int r1) {
            r0 = this;
            m1.u r0 = r0.f64971a
            int r0 = r0.o(r1)
            return r0
    }

    @Override // p252m1.InterfaceC5472u
    public final int v(int r1) {
            r0 = this;
            m1.u r0 = r0.f64971a
            int r0 = r0.v(r1)
            return r0
    }

    @Override // p252m1.InterfaceC5472u
    public final int x(int r1) {
            r0 = this;
            m1.u r0 = r0.f64971a
            int r0 = r0.x(r1)
            return r0
    }

    @Override // p252m1.Z
    public final p252m1.y0 z(long r5) {
            r4 = this;
            m1.i0 r0 = p252m1.EnumC5450i0.Width
            m1.i0 r1 = r4.f64973c
            r2 = 32767(0x7fff, float:4.5916E-41)
            m1.h0 r3 = r4.f64972b
            m1.u r4 = r4.f64971a
            if (r1 != r0) goto L31
            m1.h0 r0 = p252m1.EnumC5448h0.Max
            if (r3 != r0) goto L19
            int r0 = O1.a.g(r5)
            int r4 = r4.x(r0)
            goto L21
        L19:
            int r0 = O1.a.g(r5)
            int r4 = r4.v(r0)
        L21:
            boolean r0 = O1.a.c(r5)
            if (r0 == 0) goto L2b
            int r2 = O1.a.g(r5)
        L2b:
            m1.g0 r5 = new m1.g0
            r5.<init>(r4, r2)
            return r5
        L31:
            m1.h0 r0 = p252m1.EnumC5448h0.Max
            if (r3 != r0) goto L3e
            int r0 = O1.a.h(r5)
            int r4 = r4.f(r0)
            goto L46
        L3e:
            int r0 = O1.a.h(r5)
            int r4 = r4.o(r0)
        L46:
            boolean r0 = O1.a.d(r5)
            if (r0 == 0) goto L50
            int r2 = O1.a.h(r5)
        L50:
            m1.g0 r5 = new m1.g0
            r5.<init>(r2, r4)
            return r5
    }
}
