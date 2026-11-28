package Oi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c implements Pi.g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f15164f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.c f15165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ei.b0 f15166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p408tj.i f15167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ui.InterfaceC2501b f15168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f15169e;

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<Oi.c> r1 = Oi.c.class
            java.lang.String r2 = "type"
            java.lang.String r3 = "getType()Lorg/jetbrains/kotlin/types/SimpleType;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r1.g(r0)
            r1 = 1
            vi.l[] r1 = new p445vi.l[r1]
            r1[r4] = r0
            Oi.c.f15164f = r1
            return
    }

    public c(Qi.i r2, Ui.InterfaceC2500a r3, p087dj.c r4) {
            r1 = this;
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f15165a = r4
            Qi.c r4 = r2.f15907a
            if (r3 == 0) goto L1a
            Ji.k r0 = r4.f15883j
            Ji.k$a r0 = r0.a(r3)
            goto L1c
        L1a:
            Ei.b0$a r0 = Ei.b0.f3431a
        L1c:
            r1.f15166b = r0
            tj.c r4 = r4.f15874a
            Oi.b r0 = new Oi.b
            r0.<init>(r2, r1)
            r4.getClass()
            tj.c$h r2 = new tj.c$h
            r2.<init>(r4, r0)
            r1.f15167c = r2
            if (r3 == 0) goto L3c
            java.util.ArrayList r2 = r3.getArguments()
            java.lang.Object r2 = p042bi.v.c0(r2)
            Ui.b r2 = (Ui.InterfaceC2501b) r2
            goto L3d
        L3c:
            r2 = 0
        L3d:
            r1.f15168d = r2
            r2 = 0
            r1.f15169e = r2
            return
    }

    @Override // Fi.b
    public java.util.Map<p087dj.f, p190ij.g<?>> a() {
            r0 = this;
            bi.y r0 = p042bi.y.f36259a
            return r0
    }

    @Override // Pi.g
    public final boolean b() {
            r0 = this;
            boolean r0 = r0.f15169e
            return r0
    }

    @Override // Fi.b
    public final p087dj.c c() {
            r0 = this;
            dj.c r0 = r0.f15165a
            return r0
    }

    @Override // Fi.b
    public final p426uj.AbstractC6333z getType() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = Oi.c.f15164f
            r1 = 0
            r0 = r0[r1]
            tj.i r2 = r2.f15167c
            java.lang.Object r2 = D1.v.f(r2, r0)
            uj.H r2 = (p426uj.H) r2
            return r2
    }

    @Override // Fi.b
    public final Ei.b0 h() {
            r0 = this;
            Ei.b0 r0 = r0.f15166b
            return r0
    }
}
