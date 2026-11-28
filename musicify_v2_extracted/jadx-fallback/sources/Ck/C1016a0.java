package Ck;

/* JADX INFO: renamed from: Ck.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1016a0 implements Ck.InterfaceC1028m<V.InterfaceC2523n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V.E f2297a;

    public C1016a0(V.E r1) {
            r0 = this;
            r0.<init>()
            r0.f2297a = r1
            return
    }

    @Override // Ck.InterfaceC1028m
    public final O.D0 a() {
            r0 = this;
            V.E r0 = r0.f2297a
            O.D0 r0 = r0.a()
            return r0
    }

    @Override // Ck.InterfaceC1028m
    public final boolean b() {
            r0 = this;
            V.E r0 = r0.f2297a
            boolean r0 = r0.b()
            return r0
    }

    @Override // Ck.InterfaceC1028m
    public final long c() {
            r2 = this;
            V.E r2 = r2.f2297a
            long r0 = r2.c()
            return r0
    }

    @Override // Ck.InterfaceC1028m
    public final int d() {
            r0 = this;
            V.E r0 = r0.f2297a
            int r0 = r0.d()
            return r0
    }

    @Override // Ck.InterfaceC1028m
    public final java.util.ArrayList h() {
            r3 = this;
            V.E r3 = r3.f2297a
            java.util.List r3 = r3.h()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r3, r1)
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        L17:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r3.next()
            V.n r1 = (V.InterfaceC2523n) r1
            Ck.Z r2 = new Ck.Z
            r2.<init>(r1)
            r0.add(r2)
            goto L17
        L2c:
            return r0
    }

    @Override // Ck.InterfaceC1028m
    public final java.util.List<Ck.InterfaceC1027l<V.InterfaceC2523n>> i(Ck.C1015a r3) {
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
