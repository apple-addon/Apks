package p252m1;

/* JADX INFO: renamed from: m1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5455l implements p252m1.Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p252m1.InterfaceC5472u f64988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Enum f64989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Enum f64990d;

    public /* synthetic */ C5455l(p252m1.InterfaceC5472u r1, java.lang.Enum r2, java.lang.Enum r3, int r4) {
            r0 = this;
            r0.f64987a = r4
            r0.f64988b = r1
            r0.f64989c = r2
            r0.f64990d = r3
            r0.<init>()
            return
    }

    @Override // p252m1.InterfaceC5472u
    public final java.lang.Object d() {
            r1 = this;
            int r0 = r1.f64987a
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            m1.u r1 = r1.f64988b
            java.lang.Object r1 = r1.d()
            return r1
        Lc:
            m1.u r1 = r1.f64988b
            java.lang.Object r1 = r1.d()
            return r1
    }

    @Override // p252m1.InterfaceC5472u
    public final int f(int r2) {
            r1 = this;
            int r0 = r1.f64987a
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            m1.u r1 = r1.f64988b
            int r1 = r1.f(r2)
            return r1
        Lc:
            m1.u r1 = r1.f64988b
            int r1 = r1.f(r2)
            return r1
    }

    @Override // p252m1.InterfaceC5472u
    public final int o(int r2) {
            r1 = this;
            int r0 = r1.f64987a
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            m1.u r1 = r1.f64988b
            int r1 = r1.o(r2)
            return r1
        Lc:
            m1.u r1 = r1.f64988b
            int r1 = r1.o(r2)
            return r1
    }

    @Override // p252m1.InterfaceC5472u
    public final int v(int r2) {
            r1 = this;
            int r0 = r1.f64987a
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            m1.u r1 = r1.f64988b
            int r1 = r1.v(r2)
            return r1
        Lc:
            m1.u r1 = r1.f64988b
            int r1 = r1.v(r2)
            return r1
    }

    @Override // p252m1.InterfaceC5472u
    public final int x(int r2) {
            r1 = this;
            int r0 = r1.f64987a
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            m1.u r1 = r1.f64988b
            int r1 = r1.x(r2)
            return r1
        Lc:
            m1.u r1 = r1.f64988b
            int r1 = r1.x(r2)
            return r1
    }

    @Override // p252m1.Z
    public final p252m1.y0 z(long r5) {
            r4 = this;
            int r0 = r4.f64987a
            switch(r0) {
                case 0: goto L61;
                default: goto L5;
            }
        L5:
            o1.j0 r0 = p291o1.EnumC5570j0.Width
            java.lang.Enum r1 = r4.f64990d
            o1.j0 r1 = (p291o1.EnumC5570j0) r1
            r2 = 32767(0x7fff, float:4.5916E-41)
            java.lang.Enum r3 = r4.f64989c
            o1.i0 r3 = (p291o1.EnumC5568i0) r3
            m1.u r4 = r4.f64988b
            if (r1 != r0) goto L3b
            o1.i0 r0 = p291o1.EnumC5568i0.Max
            if (r3 != r0) goto L22
            int r0 = O1.a.g(r5)
            int r4 = r4.x(r0)
            goto L2a
        L22:
            int r0 = O1.a.g(r5)
            int r4 = r4.v(r0)
        L2a:
            boolean r0 = O1.a.c(r5)
            if (r0 == 0) goto L34
            int r2 = O1.a.g(r5)
        L34:
            m1.n r5 = new m1.n
            r6 = 1
            r5.<init>(r4, r2, r6)
            goto L60
        L3b:
            o1.i0 r0 = p291o1.EnumC5568i0.Max
            if (r3 != r0) goto L48
            int r0 = O1.a.h(r5)
            int r4 = r4.f(r0)
            goto L50
        L48:
            int r0 = O1.a.h(r5)
            int r4 = r4.o(r0)
        L50:
            boolean r0 = O1.a.d(r5)
            if (r0 == 0) goto L5a
            int r2 = O1.a.h(r5)
        L5a:
            m1.n r5 = new m1.n
            r6 = 1
            r5.<init>(r2, r4, r6)
        L60:
            return r5
        L61:
            m1.x r0 = p252m1.EnumC5478x.Width
            java.lang.Enum r1 = r4.f64990d
            m1.x r1 = (p252m1.EnumC5478x) r1
            r2 = 32767(0x7fff, float:4.5916E-41)
            java.lang.Enum r3 = r4.f64989c
            m1.w r3 = (p252m1.EnumC5476w) r3
            m1.u r4 = r4.f64988b
            if (r1 != r0) goto L97
            m1.w r0 = p252m1.EnumC5476w.Max
            if (r3 != r0) goto L7e
            int r0 = O1.a.g(r5)
            int r4 = r4.x(r0)
            goto L86
        L7e:
            int r0 = O1.a.g(r5)
            int r4 = r4.v(r0)
        L86:
            boolean r0 = O1.a.c(r5)
            if (r0 == 0) goto L90
            int r2 = O1.a.g(r5)
        L90:
            m1.n r5 = new m1.n
            r6 = 0
            r5.<init>(r4, r2, r6)
            goto Lbc
        L97:
            m1.w r0 = p252m1.EnumC5476w.Max
            if (r3 != r0) goto La4
            int r0 = O1.a.h(r5)
            int r4 = r4.f(r0)
            goto Lac
        La4:
            int r0 = O1.a.h(r5)
            int r4 = r4.o(r0)
        Lac:
            boolean r0 = O1.a.d(r5)
            if (r0 == 0) goto Lb6
            int r2 = O1.a.h(r5)
        Lb6:
            m1.n r5 = new m1.n
            r6 = 0
            r5.<init>(r2, r4, r6)
        Lbc:
            return r5
    }
}
