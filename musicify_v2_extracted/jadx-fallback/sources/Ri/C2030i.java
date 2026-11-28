package Ri;

/* JADX INFO: renamed from: Ri.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2030i implements Pi.g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f18387i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qi.i f18388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ui.InterfaceC2500a f18389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p408tj.j f18390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.i f18391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ti.a f18392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p408tj.i f18393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f18394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f18395h;

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<Ri.i> r1 = Ri.C2030i.class
            java.lang.String r2 = "fqName"
            java.lang.String r3 = "getFqName()Lorg/jetbrains/kotlin/name/FqName;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r2.g(r0)
            java.lang.String r3 = "type"
            java.lang.String r5 = "getType()Lorg/jetbrains/kotlin/types/SimpleType;"
            vi.n r3 = H4.a.c(r1, r3, r5, r4, r2)
            java.lang.String r5 = "allValueArguments"
            java.lang.String r6 = "getAllValueArguments()Ljava/util/Map;"
            vi.n r1 = H4.a.c(r1, r5, r6, r4, r2)
            r2 = 3
            vi.l[] r2 = new p445vi.l[r2]
            r2[r4] = r0
            r0 = 1
            r2[r0] = r3
            r0 = 2
            r2[r0] = r1
            Ri.C2030i.f18387i = r2
            return
    }

    public C2030i(Qi.i r4, Ui.InterfaceC2500a r5, boolean r6) {
            r3 = this;
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "javaAnnotation"
            kotlin.jvm.internal.l.g(r5, r0)
            r3.<init>()
            r3.f18388a = r4
            r3.f18389b = r5
            Qi.c r4 = r4.f15907a
            tj.c r0 = r4.f15874a
            Ri.f r1 = new Ri.f
            r2 = 0
            r1.<init>(r3, r2)
            r0.getClass()
            tj.c$f r2 = new tj.c$f
            r2.<init>(r0, r1)
            r3.f18390c = r2
            Ri.g r1 = new Ri.g
            r2 = 0
            r1.<init>(r3, r2)
            r0.getClass()
            tj.c$h r2 = new tj.c$h
            r2.<init>(r0, r1)
            r3.f18391d = r2
            Ji.k r4 = r4.f15883j
            Ji.k$a r4 = r4.a(r5)
            r3.f18392e = r4
            Ri.h r4 = new Ri.h
            r5 = 0
            r4.<init>(r3, r5)
            r0.getClass()
            tj.c$h r5 = new tj.c$h
            r5.<init>(r0, r4)
            r3.f18393f = r5
            r4 = 0
            r3.f18394g = r4
            r3.f18395h = r6
            return
    }

    @Override // Fi.b
    public final java.util.Map<p087dj.f, p190ij.g<?>> a() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = Ri.C2030i.f18387i
            r1 = 2
            r0 = r0[r1]
            tj.i r2 = r2.f18393f
            java.lang.Object r2 = D1.v.f(r2, r0)
            java.util.Map r2 = (java.util.Map) r2
            return r2
    }

    @Override // Pi.g
    public final boolean b() {
            r0 = this;
            boolean r0 = r0.f18394g
            return r0
    }

    @Override // Fi.b
    public final p087dj.c c() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = Ri.C2030i.f18387i
            r1 = 0
            r0 = r0[r1]
            java.lang.String r1 = "<this>"
            tj.j r2 = r2.f18390c
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "p"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.Object r2 = r2.invoke()
            dj.c r2 = (p087dj.c) r2
            return r2
    }

    public final p190ij.g<?> d(Ui.InterfaceC2501b r7) {
            r6 = this;
            boolean r0 = r7 instanceof Ui.o
            r1 = 0
            if (r0 == 0) goto L12
            ij.h r6 = p190ij.h.f59906a
            Ui.o r7 = (Ui.o) r7
            java.lang.Object r7 = r7.getValue()
            ij.g r6 = r6.b(r1, r7)
            return r6
        L12:
            boolean r0 = r7 instanceof Ui.m
            if (r0 == 0) goto L26
            Ui.m r7 = (Ui.m) r7
            dj.b r6 = r7.c()
            dj.f r7 = r7.d()
            ij.j r0 = new ij.j
            r0.<init>(r6, r7)
            return r0
        L26:
            boolean r0 = r7 instanceof Ui.e
            r2 = 0
            Qi.i r3 = r6.f18388a
            if (r0 == 0) goto Laa
            Ui.e r7 = (Ui.e) r7
            dj.f r0 = r7.getName()
            if (r0 != 0) goto L37
            dj.f r0 = Ni.B.f13454b
        L37:
            kotlin.jvm.internal.l.d(r0)
            java.util.ArrayList r7 = r7.b()
            vi.l<java.lang.Object>[] r4 = Ri.C2030i.f18387i
            r5 = 1
            r4 = r4[r5]
            tj.i r5 = r6.f18391d
            java.lang.Object r4 = D1.v.f(r5, r4)
            uj.H r4 = (p426uj.H) r4
            boolean r4 = p133g1.c.l(r4)
            if (r4 == 0) goto L53
            goto L138
        L53:
            Ei.e r4 = p232kj.d.d(r6)
            kotlin.jvm.internal.l.d(r4)
            Ei.n0 r0 = L0.a.l(r0, r4)
            if (r0 == 0) goto L66
            uj.z r0 = r0.getType()
            if (r0 != 0) goto L7a
        L66:
            Qi.c r0 = r3.f15907a
            Hi.N r0 = r0.f15887o
            Bi.m r0 = r0.f6405d
            uj.p0 r3 = p426uj.p0.INVARIANT
            wj.k r4 = wj.k.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT
            java.lang.String[] r2 = new java.lang.String[r2]
            wj.i r2 = wj.l.c(r4, r2)
            uj.H r0 = r0.i(r3, r2)
        L7a:
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r7, r3)
            r2.<init>(r3)
            java.util.Iterator r7 = r7.iterator()
        L89:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto La4
            java.lang.Object r3 = r7.next()
            Ui.b r3 = (Ui.InterfaceC2501b) r3
            ij.g r3 = r6.d(r3)
            if (r3 != 0) goto La0
            ij.v r3 = new ij.v
            r3.<init>(r1)
        La0:
            r2.add(r3)
            goto L89
        La4:
            ij.y r6 = new ij.y
            r6.<init>(r2, r0)
            return r6
        Laa:
            boolean r6 = r7 instanceof Ui.c
            if (r6 == 0) goto Lbf
            Ui.c r7 = (Ui.c) r7
            Ki.g r6 = r7.getAnnotation()
            ij.a r7 = new ij.a
            Ri.i r0 = new Ri.i
            r0.<init>(r3, r6, r2)
            r7.<init>(r0)
            return r7
        Lbf:
            boolean r6 = r7 instanceof Ui.h
            if (r6 == 0) goto L138
            Ui.h r7 = (Ui.h) r7
            Ki.G r6 = r7.a()
            Si.d r7 = r3.f15910d
            uj.l0 r0 = p426uj.l0.COMMON
            r3 = 7
            Si.a r0 = com.apple.android.music.library3.X0.h(r0, r2, r1, r3)
            uj.z r6 = r7.d(r6, r0)
            boolean r7 = p133g1.c.l(r6)
            if (r7 == 0) goto Ldd
            goto L138
        Ldd:
            r7 = r6
            r0 = r2
        Ldf:
            boolean r3 = Bi.m.z(r7)
            if (r3 == 0) goto Lf6
            java.util.List r7 = r7.y()
            java.lang.Object r7 = p042bi.v.z0(r7)
            uj.d0 r7 = (p426uj.d0) r7
            uj.z r7 = r7.getType()
            int r0 = r0 + 1
            goto Ldf
        Lf6:
            uj.Y r7 = r7.n0()
            Ei.h r7 = r7.d()
            boolean r3 = r7 instanceof Ei.InterfaceC1072e
            if (r3 == 0) goto L119
            dj.b r7 = p232kj.d.f(r7)
            if (r7 != 0) goto L113
            ij.t r7 = new ij.t
            ij.t$a$a r0 = new ij.t$a$a
            r0.<init>(r6)
            r7.<init>(r0)
            return r7
        L113:
            ij.t r6 = new ij.t
            r6.<init>(r7, r0)
            return r6
        L119:
            boolean r6 = r7 instanceof Ei.g0
            if (r6 == 0) goto L138
            ij.t r6 = new ij.t
            dj.d r7 = Bi.s.a.f1519a
            dj.c r7 = r7.g()
            dj.b r0 = new dj.b
            dj.c r1 = r7.b()
            dj.d r7 = r7.f56897a
            dj.f r7 = r7.f()
            r0.<init>(r1, r7)
            r6.<init>(r0, r2)
            return r6
        L138:
            return r1
    }

    @Override // Fi.b
    public final p426uj.AbstractC6333z getType() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = Ri.C2030i.f18387i
            r1 = 1
            r0 = r0[r1]
            tj.i r2 = r2.f18391d
            java.lang.Object r2 = D1.v.f(r2, r0)
            uj.H r2 = (p426uj.H) r2
            return r2
    }

    @Override // Fi.b
    public final Ei.b0 h() {
            r0 = this;
            Ti.a r0 = r0.f18392e
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            fj.q r0 = p130fj.n.f58189a
            r1 = 0
            java.lang.String r2 = r0.x(r2, r1)
            return r2
    }
}
