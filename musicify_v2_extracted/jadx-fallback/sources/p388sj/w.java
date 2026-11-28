package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends Hi.AbstractC1211j implements p388sj.p {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Wi.p f75790H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p426uj.H f75791L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p426uj.H f75792M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.util.List<? extends Ei.g0> f75793Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p426uj.H f75794T;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Yi.q f75795k;
    public final p021aj.c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p021aj.g f75796x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p021aj.h f75797y;

    public w(p408tj.c r2, Ei.InterfaceC1078k r3, Fi.g r4, p087dj.f r5, Ei.AbstractC1083p r6, Yi.q r7, p021aj.c r8, p021aj.g r9, p021aj.h r10, Wi.p r11) {
            r1 = this;
            java.lang.String r0 = "storageManager"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "containingDeclaration"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "visibility"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "versionRequirementTable"
            kotlin.jvm.internal.l.g(r10, r0)
            r1.<init>(r2, r3, r4, r5, r6)
            r1.f75795k = r7
            r1.l = r8
            r1.f75796x = r9
            r1.f75797y = r10
            r1.f75790H = r11
            return
    }

    @Override // p388sj.p
    public final p021aj.g G() {
            r0 = this;
            aj.g r0 = r0.f75796x
            return r0
    }

    @Override // Ei.f0
    public final p426uj.H H() {
            r0 = this;
            uj.H r0 = r0.f75792M
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "expandedType"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // p388sj.p
    public final p021aj.c I() {
            r0 = this;
            aj.c r0 = r0.l
            return r0
    }

    @Override // p388sj.p
    public final p388sj.o J() {
            r0 = this;
            Wi.p r0 = r0.f75790H
            return r0
    }

    @Override // Hi.AbstractC1211j
    public final java.util.List<Ei.g0> M0() {
            r0 = this;
            java.util.List<? extends Ei.g0> r0 = r0.f75793Q
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "typeConstructorParameters"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final void N0(java.util.List<? extends Ei.g0> r2, p426uj.H r3, p426uj.H r4) {
            r1 = this;
            java.lang.String r0 = "underlyingType"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "expandedType"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.f6507g = r2
            r1.f75791L = r3
            r1.f75792M = r4
            java.util.List r2 = Ei.k0.g(r1)
            r1.f75793Q = r2
            Ei.e r2 = r1.r()
            if (r2 == 0) goto L22
            nj.l r2 = r2.W()
            if (r2 != 0) goto L24
        L22:
            nj.l$b r2 = nj.l.b.f66134b
        L24:
            Hi.h r3 = new Hi.h
            r4 = 0
            r3.<init>(r1, r4)
            wj.i r4 = p426uj.m0.f77065a
            boolean r4 = wj.l.f(r1)
            if (r4 == 0) goto L41
            wj.k r2 = wj.k.UNABLE_TO_SUBSTITUTE_TYPE
            java.lang.String r3 = r1.toString()
            java.lang.String[] r3 = new java.lang.String[]{r3}
            wj.i r2 = wj.l.c(r2, r3)
            goto L49
        L41:
            uj.Y r4 = r1.i()
            uj.H r2 = p426uj.m0.l(r4, r2, r3)
        L49:
            r1.f75794T = r2
            return
    }

    @Override // Ei.d0
    public final Ei.InterfaceC1079l b(p426uj.k0 r13) {
            r12 = this;
            java.lang.String r0 = "substitutor"
            kotlin.jvm.internal.l.g(r13, r0)
            uj.g0 r0 = r13.f77062a
            boolean r0 = r0.e()
            if (r0 == 0) goto Le
            return r12
        Le:
            sj.w r1 = new sj.w
            Ei.k r3 = r12.d()
            java.lang.String r0 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            Fi.g r4 = r12.getAnnotations()
            java.lang.String r0 = "<get-annotations>(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            dj.f r5 = r12.getName()
            java.lang.String r0 = "getName(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            tj.c r2 = r12.f6505e
            aj.c r8 = r12.l
            aj.g r9 = r12.f75796x
            Ei.p r6 = r12.f6506f
            Yi.q r7 = r12.f75795k
            aj.h r10 = r12.f75797y
            Wi.p r11 = r12.f75790H
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.util.List r0 = r12.n()
            uj.H r2 = r12.s0()
            uj.p0 r3 = p426uj.p0.INVARIANT
            uj.z r2 = r13.h(r2, r3)
            uj.H r2 = p426uj.i0.a(r2)
            uj.H r12 = r12.H()
            uj.z r12 = r13.h(r12, r3)
            uj.H r12 = p426uj.i0.a(r12)
            r1.N0(r0, r2, r12)
            return r1
    }

    @Override // p388sj.p
    public final p109ej.p d0() {
            r0 = this;
            Yi.q r0 = r0.f75795k
            return r0
    }

    @Override // Ei.InterfaceC1075h
    public final p426uj.H m() {
            r0 = this;
            uj.H r0 = r0.f75794T
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "defaultTypeImpl"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.f0
    public final Ei.InterfaceC1072e r() {
            r1 = this;
            uj.H r0 = r1.H()
            boolean r0 = p133g1.c.l(r0)
            if (r0 == 0) goto Lb
            goto L1e
        Lb:
            uj.H r1 = r1.H()
            uj.Y r1 = r1.n0()
            Ei.h r1 = r1.d()
            boolean r0 = r1 instanceof Ei.InterfaceC1072e
            if (r0 == 0) goto L1e
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            return r1
        L1e:
            r1 = 0
            return r1
    }

    @Override // Ei.f0
    public final p426uj.H s0() {
            r0 = this;
            uj.H r0 = r0.f75791L
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "underlyingType"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }
}
