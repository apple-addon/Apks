package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 implements Ck.InterfaceC1028m<U.InterfaceC2412l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U.w f2389a;

    public p0(U.w r1) {
            r0 = this;
            r0.<init>()
            r0.f2389a = r1
            return
    }

    @Override // Ck.InterfaceC1028m
    public final O.D0 a() {
            r0 = this;
            U.w r0 = r0.f2389a
            O.D0 r0 = r0.a()
            return r0
    }

    @Override // Ck.InterfaceC1028m
    public final boolean b() {
            r0 = this;
            U.w r0 = r0.f2389a
            boolean r0 = r0.b()
            return r0
    }

    @Override // Ck.InterfaceC1028m
    public final long c() {
            r2 = this;
            U.w r2 = r2.f2389a
            long r0 = r2.c()
            return r0
    }

    @Override // Ck.InterfaceC1028m
    public final int d() {
            r0 = this;
            U.w r0 = r0.f2389a
            int r0 = r0.d()
            return r0
    }

    @Override // Ck.InterfaceC1028m
    public final java.util.ArrayList h() {
            r5 = this;
            U.w r5 = r5.f2389a
            java.util.List r0 = r5.h()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L17:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L30
            java.lang.Object r2 = r0.next()
            U.l r2 = (U.InterfaceC2412l) r2
            O.D0 r3 = r5.a()
            Ck.o0 r4 = new Ck.o0
            r4.<init>(r2, r3)
            r1.add(r4)
            goto L17
        L30:
            return r1
    }

    @Override // Ck.InterfaceC1028m
    public final java.util.List<Ck.InterfaceC1027l<U.InterfaceC2412l>> i(Ck.C1015a r3) {
            r2 = this;
            java.lang.String r0 = "padding"
            kotlin.jvm.internal.l.g(r3, r0)
            O.D0 r0 = r2.a()
            boolean r1 = r2.b()
            Ck.b r3 = Ck.C1017b.a.a(r0, r3, r1)
            java.util.ArrayList r2 = Ck.InterfaceC1028m.a.a(r2, r3)
            return r2
    }

    @Override // Ck.InterfaceC1028m
    public final Ck.s0 j(Ck.C1017b r1) {
            r0 = this;
            Ck.s0 r0 = Ck.InterfaceC1028m.a.c(r0, r1)
            return r0
    }

    @Override // Ck.InterfaceC1028m
    public final int k() {
            r0 = this;
            int r0 = Ck.InterfaceC1028m.a.b(r0)
            return r0
    }

    @Override // Ck.InterfaceC1028m
    public final Ck.s0 l(Ck.C1015a r3) {
            r2 = this;
            java.lang.String r0 = "padding"
            kotlin.jvm.internal.l.g(r3, r0)
            O.D0 r0 = r2.a()
            boolean r1 = r2.b()
            Ck.b r3 = Ck.C1017b.a.a(r0, r3, r1)
            Ck.s0 r2 = r2.j(r3)
            return r2
    }
}
