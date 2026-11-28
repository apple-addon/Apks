package W;

/* JADX INFO: renamed from: W.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"LW/c;", "Lo1/Y;", "LW/c$a;", "<init>", "()V", "a", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C2633c extends p291o1.Y<W.C2633c.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public W.C2633c.a f24475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Nj.C1722s f24476b;

    /* JADX INFO: renamed from: W.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends O0.i.c {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public x1.f.a f24477L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public final /* synthetic */ W.C2633c f24478M;

        public a(W.C2633c r1) {
                r0 = this;
                r0.f24478M = r1
                r0.<init>()
                return
        }

        @Override // O0.i.c
        public final void j2() {
                r1 = this;
                W.c r0 = r1.f24478M
                r0.f24475a = r1
                Nj.s r0 = r0.f24476b
                if (r0 == 0) goto Lb
                r1.r2()
            Lb:
                return
        }

        @Override // O0.i.c
        public final void k2() {
                r3 = this;
                W.c r0 = r3.f24478M
                W.c$a r1 = r0.f24475a
                r2 = 0
                if (r1 != r3) goto L9
                r0.f24475a = r2
            L9:
                x1.f$a r0 = r3.f24477L
                if (r0 == 0) goto L10
                r0.b()
            L10:
                r3.f24477L = r2
                return
        }

        public final void r2() {
                r5 = this;
                K.I r0 = new K.I
                W.c r1 = r5.f24478M
                r2 = 1
                r0.<init>(r5, r2, r1)
                o1.E r1 = p291o1.C5571k.g(r5)
                int r2 = r1.f66480b
                o1.q0 r1 = p291o1.I.a(r1)
                x1.d r1 = r1.getRectManager()
                x1.f r3 = r1.f82751b
                r3.getClass()
                x1.f$a r4 = new x1.f$a
                r4.<init>(r3, r2, r5, r0)
                F.B<x1.f$a> r0 = r3.f82767a
                java.lang.Object r3 = r0.b(r2)
                if (r3 != 0) goto L2c
                r0.i(r2, r4)
                r3 = r4
            L2c:
                x1.f$a r3 = (x1.f.a) r3
                if (r3 == r4) goto L38
            L30:
                x1.f$a r0 = r3.f82777d
                if (r0 == 0) goto L36
                r3 = r0
                goto L30
            L36:
                r3.f82777d = r4
            L38:
                O0.i$c r0 = r5.f14367a
                o1.E r0 = p291o1.C5571k.g(r0)
                boolean r0 = r0.f66492h
                r3 = 1
                if (r0 == 0) goto L48
                x1.a r0 = r1.f82750a
                r0.c(r2, r3)
            L48:
                r1.f82753d = r3
                r1.i()
                r5.f24477L = r4
                return
        }
    }

    public C2633c() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            W.c$a r0 = new W.c$a
            r0.<init>(r1)
            return r0
    }

    @Override // p291o1.Y
    public final /* bridge */ /* synthetic */ void c(O0.i.c r1) {
            r0 = this;
            W.c$a r1 = (W.C2633c.a) r1
            return
    }

    public final java.lang.Object e(p150gi.c r3) {
            r2 = this;
            Nj.s r0 = r2.f24476b
            if (r0 != 0) goto L16
            Nj.s r0 = new Nj.s
            r0.<init>()
            r2.f24476b = r0
            W.c$a r2 = r2.f24475a
            if (r2 == 0) goto L16
            boolean r1 = r2.f14366H
            if (r1 == 0) goto L16
            r2.r2()
        L16:
            java.lang.Object r2 = r0.O(r3)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L1f
            return r2
        L1f:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            if (r1 != r0) goto L4
            r0 = 1
            return r0
        L4:
            r0 = 0
            return r0
    }

    public final int hashCode() {
            r0 = this;
            r0 = 234(0xea, float:3.28E-43)
            return r0
    }
}
