package wj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class g implements p288nj.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f82350b;

    public g(wj.h r2, java.lang.String... r3) {
            r1 = this;
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "formatParams"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            java.lang.String r2 = r2.a()
            int r0 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r0)
            int r0 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r0)
            java.lang.String r2 = java.lang.String.format(r2, r3)
            r1.f82350b = r2
            return
    }

    @Override // p288nj.l
    public java.util.Set<p087dj.f> a() {
            r0 = this;
            bi.z r0 = p042bi.z.f36260a
            return r0
    }

    @Override // p288nj.l
    public /* bridge */ /* synthetic */ java.util.Collection b(p087dj.f r1, Mi.c r2) {
            r0 = this;
            java.util.Set r0 = r0.i(r1, r2)
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }

    @Override // p288nj.l
    public java.util.Set<p087dj.f> c() {
            r0 = this;
            bi.z r0 = p042bi.z.f36260a
            return r0
    }

    @Override // p288nj.o
    public java.util.Collection<Ei.InterfaceC1078k> d(p288nj.d r1, p308oi.l<? super p087dj.f, java.lang.Boolean> r2) {
            r0 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r1, r0)
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // p288nj.l
    public java.util.Set<p087dj.f> e() {
            r0 = this;
            bi.z r0 = p042bi.z.f36260a
            return r0
    }

    @Override // p288nj.l
    public /* bridge */ /* synthetic */ java.util.Collection f(p087dj.f r1, Mi.a r2) {
            r0 = this;
            Mi.c r2 = (Mi.c) r2
            java.util.Set r0 = r0.h(r1, r2)
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }

    @Override // p288nj.o
    public Ei.InterfaceC1075h g(p087dj.f r2, Mi.a r3) {
            r1 = this;
            java.lang.String r1 = "name"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "location"
            kotlin.jvm.internal.l.g(r3, r1)
            wj.a r1 = new wj.a
            wj.b r3 = wj.b.ERROR_CLASS
            java.lang.String r3 = r3.a()
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r0)
            java.lang.String r2 = java.lang.String.format(r3, r2)
            dj.f r2 = p087dj.f.q(r2)
            r1.<init>(r2)
            return r1
    }

    public java.util.Set h(p087dj.f r10, Mi.c r11) {
            r9 = this;
            java.lang.String r9 = "name"
            kotlin.jvm.internal.l.g(r10, r9)
            java.lang.String r9 = "location"
            kotlin.jvm.internal.l.g(r11, r9)
            wj.c r0 = new wj.c
            wj.a r1 = wj.l.f82363c
            java.lang.String r9 = "containingDeclaration"
            kotlin.jvm.internal.l.g(r1, r9)
            Fi.g$a$a r3 = Fi.g.a.f4448a
            wj.b r9 = wj.b.ERROR_FUNCTION
            java.lang.String r9 = r9.a()
            dj.f r4 = p087dj.f.q(r9)
            Ei.b$a r5 = Ei.InterfaceC1069b.a.DECLARATION
            Ei.b0$a r6 = Ei.b0.f3431a
            r2 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            bi.x r3 = p042bi.x.f36258a
            wj.k r9 = wj.k.RETURN_TYPE_FOR_FUNCTION
            r10 = 0
            java.lang.String[] r10 = new java.lang.String[r10]
            wj.i r6 = wj.l.c(r9, r10)
            Ei.B r7 = Ei.B.OPEN
            Ei.q$h r8 = Ei.C1084q.f3456e
            r1 = 0
            r4 = r3
            r5 = r3
            r0.Z0(r1, r2, r3, r4, r5, r6, r7, r8)
            java.util.Set r9 = G.b.m(r0)
            return r9
    }

    public java.util.Set i(p087dj.f r1, Mi.c r2) {
            r0 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set<Ei.U> r0 = wj.l.f82366f
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ErrorScope{"
            r0.<init>(r1)
            java.lang.String r2 = r2.f82350b
            r1 = 125(0x7d, float:1.75E-43)
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }
}
