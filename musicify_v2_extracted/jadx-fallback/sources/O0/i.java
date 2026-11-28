package O0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface i {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements O0.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ O0.i.a f14365a = null;

        static {
                O0.i$a r0 = new O0.i$a
                r0.<init>()
                O0.i.a.f14365a = r0
                return
        }

        @Override // O0.i
        public final <R> R b(R r1, p308oi.p<? super R, ? super O0.i.b, ? extends R> r2) {
                r0 = this;
                return r1
        }

        @Override // O0.i
        public final O0.i d1(O0.i r1) {
                r0 = this;
                return r1
        }

        @Override // O0.i
        public final boolean l(p308oi.l<? super O0.i.b, java.lang.Boolean> r1) {
                r0 = this;
                r0 = 1
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Modifier"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b extends O0.i {
        @Override // O0.i
        default <R> R b(R r1, p308oi.p<? super R, ? super O0.i.b, ? extends R> r2) {
                r0 = this;
                java.lang.Object r0 = r2.invoke(r1, r0)
                return r0
        }

        @Override // O0.i
        default boolean l(p308oi.l<? super O0.i.b, java.lang.Boolean> r1) {
                r0 = this;
                java.lang.Object r0 = r1.invoke(r0)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c implements p291o1.InterfaceC5569j {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public boolean f14366H;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public O0.i.c f14367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Uj.C2505d f14368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14370d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public O0.i.c f14371e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public O0.i.c f14372f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public p291o1.C5576m0 f14373g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public p291o1.AbstractC5558d0 f14374h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f14375j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f14376k;
        public boolean l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f14377x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public p173i1.C5049f.a f14378y;

        public c() {
                r1 = this;
                r1.<init>()
                r1.f14367a = r1
                r0 = -1
                r1.f14370d = r0
                return
        }

        public final Nj.G f2() {
                r3 = this;
                Uj.d r0 = r3.f14368b
                if (r0 != 0) goto L2b
                o1.q0 r0 = p291o1.C5571k.h(r3)
                ei.e r0 = r0.getCoroutineContext()
                o1.q0 r1 = p291o1.C5571k.h(r3)
                ei.e r1 = r1.getCoroutineContext()
                Nj.r0$a r2 = Nj.InterfaceC1721r0.a.f13653a
                ei.e$a r1 = r1.get(r2)
                Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
                Nj.t0 r2 = new Nj.t0
                r2.<init>(r1)
                ei.e r0 = r0.plus(r2)
                Uj.d r0 = Nj.H.a(r0)
                r3.f14368b = r0
            L2b:
                return r0
        }

        @Override // p291o1.InterfaceC5569j
        public final O0.i.c g() {
                r0 = this;
                O0.i$c r0 = r0.f14367a
                return r0
        }

        public boolean g2() {
                r0 = this;
                boolean r0 = r0 instanceof K.C1569y
                r0 = r0 ^ 1
                return r0
        }

        public void h2() {
                r1 = this;
                boolean r0 = r1.f14366H
                if (r0 == 0) goto L9
                java.lang.String r0 = "node attached multiple times"
                p234l1.a.b(r0)
            L9:
                o1.d0 r0 = r1.f14374h
                if (r0 == 0) goto Le
                goto L13
            Le:
                java.lang.String r0 = "attach invoked on a node without a coordinator"
                p234l1.a.b(r0)
            L13:
                r0 = 1
                r1.f14366H = r0
                r1.l = r0
                return
        }

        public void i2() {
                r4 = this;
                boolean r0 = r4.f14366H
                if (r0 != 0) goto L9
                java.lang.String r0 = "Cannot detach a node that is not attached"
                p234l1.a.b(r0)
            L9:
                boolean r0 = r4.l
                if (r0 == 0) goto L12
                java.lang.String r0 = "Must run runAttachLifecycle() before markAsDetached()"
                p234l1.a.b(r0)
            L12:
                boolean r0 = r4.f14377x
                if (r0 == 0) goto L1b
                java.lang.String r0 = "Must run runDetachLifecycle() before markAsDetached()"
                p234l1.a.b(r0)
            L1b:
                r0 = 0
                r4.f14366H = r0
                Uj.d r0 = r4.f14368b
                if (r0 == 0) goto L30
                O0.j r1 = new O0.j
                java.lang.String r2 = "The Modifier.Node was detached"
                r3 = 2
                r1.<init>(r2, r3)
                Nj.H.d(r0, r1)
                r0 = 0
                r4.f14368b = r0
            L30:
                return
        }

        public void j2() {
                r0 = this;
                return
        }

        public void k2() {
                r0 = this;
                return
        }

        public void l2() {
                r0 = this;
                return
        }

        public void m2() {
                r1 = this;
                boolean r0 = r1.f14366H
                if (r0 != 0) goto L9
                java.lang.String r0 = "reset() called on an unattached node"
                p234l1.a.b(r0)
            L9:
                r1.l2()
                return
        }

        public void n2() {
                r1 = this;
                boolean r0 = r1.f14366H
                if (r0 != 0) goto L9
                java.lang.String r0 = "Must run markAsAttached() prior to runAttachLifecycle"
                p234l1.a.b(r0)
            L9:
                boolean r0 = r1.l
                if (r0 != 0) goto L12
                java.lang.String r0 = "Must run runAttachLifecycle() only once after markAsAttached()"
                p234l1.a.b(r0)
            L12:
                r0 = 0
                r1.l = r0
                r1.j2()
                r0 = 1
                r1.f14377x = r0
                return
        }

        public void o2() {
                r1 = this;
                boolean r0 = r1.f14366H
                if (r0 != 0) goto L9
                java.lang.String r0 = "node detached multiple times"
                p234l1.a.b(r0)
            L9:
                o1.d0 r0 = r1.f14374h
                if (r0 == 0) goto Le
                goto L13
            Le:
                java.lang.String r0 = "detach invoked on a node without a coordinator"
                p234l1.a.b(r0)
            L13:
                boolean r0 = r1.f14377x
                if (r0 != 0) goto L1c
                java.lang.String r0 = "Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()"
                p234l1.a.b(r0)
            L1c:
                r0 = 0
                r1.f14377x = r0
                i1.f$a r0 = r1.f14378y
                if (r0 == 0) goto L26
                r0.invoke()
            L26:
                r1.k2()
                return
        }

        public void p2(O0.i.c r1) {
                r0 = this;
                r0.f14367a = r1
                return
        }

        public void q2(p291o1.AbstractC5558d0 r1) {
                r0 = this;
                r0.f14374h = r1
                return
        }
    }

    <R> R b(R r1, p308oi.p<? super R, ? super O0.i.b, ? extends R> r2);

    default O0.i d1(O0.i r2) {
            r1 = this;
            O0.i$a r0 = O0.i.a.f14365a
            if (r2 != r0) goto L5
            return r1
        L5:
            O0.f r0 = new O0.f
            r0.<init>(r1, r2)
            return r0
    }

    boolean l(p308oi.l<? super O0.i.b, java.lang.Boolean> r1);
}
