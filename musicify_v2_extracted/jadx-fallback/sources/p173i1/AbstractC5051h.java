package p173i1;

/* JADX INFO: renamed from: i1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5051h extends O0.i.c implements p291o1.L0, p291o1.D0, p291o1.InterfaceC5565h {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p291o1.C5582q f59493L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p173i1.C5045b f59494M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f59495Q;

    /* JADX INFO: renamed from: i1.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<p173i1.AbstractC5051h, p291o1.K0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.B f59496a;

        public a(kotlin.jvm.internal.B r1) {
                r0 = this;
                r0.f59496a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final p291o1.K0 invoke(p173i1.AbstractC5051h r1) {
                r0 = this;
                i1.h r1 = (p173i1.AbstractC5051h) r1
                boolean r1 = r1.f59495Q
                if (r1 == 0) goto Le
                kotlin.jvm.internal.B r0 = r0.f59496a
                r1 = 0
                r0.f62965a = r1
                o1.K0 r0 = p291o1.K0.CancelTraversal
                return r0
            Le:
                o1.K0 r0 = p291o1.K0.ContinueTraversal
                return r0
        }
    }

    public AbstractC5051h(p173i1.C5045b r1, p291o1.C5582q r2) {
            r0 = this;
            r0.<init>()
            r0.f59493L = r2
            r0.f59494M = r1
            return
    }

    @Override // p291o1.D0
    public final long S0() {
            r4 = this;
            o1.q r0 = r4.f59493L
            if (r0 == 0) goto L29
            o1.E r4 = p291o1.C5571k.g(r4)
            O1.c r4 = r4.f66481b0
            int r1 = p291o1.J0.f66546b
            float r1 = r0.f66792a
            int r1 = r4.x0(r1)
            float r2 = r0.f66793b
            int r2 = r4.x0(r2)
            float r3 = r0.f66794c
            int r3 = r4.x0(r3)
            float r0 = r0.f66795d
            int r4 = r4.x0(r0)
            long r0 = o1.J0.a.b(r1, r2, r3, r4)
            return r0
        L29:
            long r0 = p291o1.J0.f66545a
            return r0
    }

    @Override // O0.i.c
    public final void k2() {
            r0 = this;
            r0.v2()
            return
    }

    @Override // p291o1.D0
    public final void m1() {
            r0 = this;
            r0.v2()
            return
    }

    @Override // p291o1.D0
    public final void p0(p173i1.C5058o r2, p173i1.EnumC5059p r3, long r4) {
            r1 = this;
            i1.p r4 = p173i1.EnumC5059p.Main
            if (r3 != r4) goto L34
            java.lang.Object r3 = r2.f59518a
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
        Le:
            if (r5 >= r4) goto L34
            java.lang.Object r0 = r3.get(r5)
            i1.x r0 = (p173i1.x) r0
            int r0 = r0.f59539i
            boolean r0 = r1.u2(r0)
            if (r0 == 0) goto L31
            int r2 = r2.f59523f
            r3 = 4
            if (r2 != r3) goto L2a
            r2 = 1
            r1.f59495Q = r2
            r1.t2()
            return
        L2a:
            r3 = 5
            if (r2 != r3) goto L34
            r1.v2()
            return
        L31:
            int r5 = r5 + 1
            goto Le
        L34:
            return
    }

    public final void r2() {
            r3 = this;
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            i1.i r1 = new i1.i
            r2 = 1
            r1.<init>(r2)
            R6.b.j(r3, r1)
            T r0 = r0.f62969a
            i1.h r0 = (p173i1.AbstractC5051h) r0
            if (r0 == 0) goto L18
            i1.b r0 = r0.f59494M
            if (r0 != 0) goto L1a
        L18:
            i1.b r0 = r3.f59494M
        L1a:
            r3.s2(r0)
            return
    }

    public abstract void s2(p173i1.InterfaceC5062t r1);

    public final void t2() {
            r2 = this;
            kotlin.jvm.internal.B r0 = new kotlin.jvm.internal.B
            r0.<init>()
            r1 = 1
            r0.f62965a = r1
            i1.h$a r1 = new i1.h$a
            r1.<init>(r0)
            R6.b.l(r2, r1)
            boolean r0 = r0.f62965a
            if (r0 == 0) goto L17
            r2.r2()
        L17:
            return
    }

    public abstract boolean u2(int r1);

    public final void v2() {
            r2 = this;
            boolean r0 = r2.f59495Q
            if (r0 == 0) goto L26
            r0 = 0
            r2.f59495Q = r0
            boolean r0 = r2.f14366H
            if (r0 == 0) goto L26
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            i1.g r1 = new i1.g
            r1.<init>(r0)
            R6.b.j(r2, r1)
            T r0 = r0.f62969a
            i1.h r0 = (p173i1.AbstractC5051h) r0
            if (r0 == 0) goto L22
            r0.r2()
            return
        L22:
            r0 = 0
            r2.s2(r0)
        L26:
            return
    }
}
