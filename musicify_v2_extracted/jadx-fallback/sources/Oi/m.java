package Oi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends Oi.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f15186h = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p408tj.i f15187g;

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<Oi.m> r1 = Oi.m.class
            java.lang.String r2 = "allValueArguments"
            java.lang.String r3 = "getAllValueArguments()Ljava/util/Map;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r1.g(r0)
            r1 = 1
            vi.l[] r1 = new p445vi.l[r1]
            r1[r4] = r0
            Oi.m.f15186h = r1
            return
    }

    public m(Ui.InterfaceC2500a r2, Qi.i r3) {
            r1 = this;
            java.lang.String r0 = "annotation"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r3, r0)
            dj.c r0 = Bi.s.a.f1541t
            r1.<init>(r3, r2, r0)
            Qi.c r2 = r3.f15907a
            tj.c r2 = r2.f15874a
            Oi.l r3 = new Oi.l
            r0 = 0
            r3.<init>(r1, r0)
            r2.getClass()
            tj.c$h r0 = new tj.c$h
            r0.<init>(r2, r3)
            r1.f15187g = r0
            return
    }

    @Override // Oi.c, Fi.b
    public final java.util.Map<p087dj.f, p190ij.g<java.lang.Object>> a() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = Oi.m.f15186h
            r1 = 0
            r0 = r0[r1]
            tj.i r2 = r2.f15187g
            java.lang.Object r2 = D1.v.f(r2, r0)
            java.util.Map r2 = (java.util.Map) r2
            return r2
    }
}
