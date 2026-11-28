package Hi;

/* JADX INFO: renamed from: Hi.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1211j extends Hi.AbstractC1220t implements Ei.f0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f6504j = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.c f6505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ei.AbstractC1083p f6506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.List<? extends Ei.g0> f6507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Hi.C1210i f6508h;

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<Hi.j> r1 = Hi.AbstractC1211j.class
            java.lang.String r2 = "constructors"
            java.lang.String r3 = "getConstructors()Ljava/util/Collection;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r1.g(r0)
            r1 = 1
            vi.l[] r1 = new p445vi.l[r1]
            r1[r4] = r0
            Hi.AbstractC1211j.f6504j = r1
            return
    }

    public AbstractC1211j(p408tj.c r3, Ei.InterfaceC1078k r4, Fi.g r5, p087dj.f r6, Ei.AbstractC1083p r7) {
            r2 = this;
            Ei.b0$a r0 = Ei.b0.f3431a
            java.lang.String r1 = "storageManager"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "containingDeclaration"
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.String r1 = "visibilityImpl"
            kotlin.jvm.internal.l.g(r7, r1)
            r2.<init>(r4, r5, r6, r0)
            r2.f6505e = r3
            r2.f6506f = r7
            Hi.g r4 = new Hi.g
            r5 = 0
            r4.<init>(r2, r5)
            r3.c(r4)
            Hi.i r3 = new Hi.i
            r3.<init>(r2)
            r2.f6508h = r3
            return
    }

    @Override // Ei.InterfaceC1076i
    public final boolean A() {
            r3 = this;
            r0 = r3
            sj.w r0 = (p388sj.w) r0
            uj.H r0 = r0.s0()
            Ei.G r1 = new Ei.G
            r2 = 1
            r1.<init>(r3, r2)
            r3 = 0
            boolean r3 = p426uj.m0.c(r0, r1, r3)
            return r3
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(Ei.InterfaceC1080m<R, D> r1, D r2) {
            r0 = this;
            java.lang.Object r0 = r1.l(r0, r2)
            return r0
    }

    @Override // Hi.AbstractC1220t
    public final Ei.InterfaceC1081n L0() {
            r0 = this;
            return r0
    }

    public abstract java.util.List<Ei.g0> M0();

    @Override // Ei.A
    public final boolean X() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final Ei.InterfaceC1075h a() {
            r0 = this;
            return r0
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final Ei.InterfaceC1078k a() {
            r0 = this;
            return r0
    }

    @Override // Ei.A, Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
            r0 = this;
            Ei.p r0 = r0.f6506f
            return r0
    }

    @Override // Ei.A
    public final boolean h0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1075h
    public final p426uj.Y i() {
            r0 = this;
            Hi.i r0 = r0.f6508h
            return r0
    }

    @Override // Ei.A
    public final boolean isExternal() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1076i
    public final java.util.List<Ei.g0> n() {
            r0 = this;
            java.util.List<? extends Ei.g0> r0 = r0.f6507g
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "declaredTypeParametersImpl"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // Hi.AbstractC1219s
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "typealias "
            r0.<init>(r1)
            dj.f r2 = r2.getName()
            java.lang.String r2 = r2.e()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
