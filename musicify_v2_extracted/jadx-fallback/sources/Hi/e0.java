package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class e0 extends Hi.f0 implements Ei.n0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6491h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f6492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p426uj.AbstractC6333z f6493k;
    public final Ei.n0 l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Hi.e0 {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final p020ai.t f6494x;

        public a(Ei.InterfaceC1088v r1, Ei.n0 r2, int r3, Fi.g r4, p087dj.f r5, p426uj.AbstractC6333z r6, boolean r7, boolean r8, boolean r9, p426uj.AbstractC6333z r10, Ei.b0 r11, p308oi.a r12) {
                r0 = this;
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                ai.t r1 = p020ai.l.b(r12)
                r0.f6494x = r1
                return
        }

        @Override // Hi.e0, Ei.n0
        public final Ei.n0 r0(Ci.e r14, p087dj.f r15, int r16) {
                r13 = this;
                Hi.e0$a r0 = new Hi.e0$a
                Fi.g r4 = r13.getAnnotations()
                java.lang.String r1 = "<get-annotations>(...)"
                kotlin.jvm.internal.l.f(r4, r1)
                uj.z r6 = r13.getType()
                java.lang.String r1 = "getType(...)"
                kotlin.jvm.internal.l.f(r6, r1)
                boolean r7 = r13.z0()
                Ei.b0$a r11 = Ei.b0.f3431a
                Hi.d0 r12 = new Hi.d0
                r1 = 0
                r12.<init>(r13, r1)
                boolean r9 = r13.f6492j
                uj.z r10 = r13.f6493k
                r2 = 0
                boolean r8 = r13.f6491h
                r1 = r14
                r5 = r15
                r3 = r16
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                return r0
        }
    }

    public e0(Ei.InterfaceC1068a r7, Ei.n0 r8, int r9, Fi.g r10, p087dj.f r11, p426uj.AbstractC6333z r12, boolean r13, boolean r14, boolean r15, p426uj.AbstractC6333z r16, Ei.b0 r17) {
            r6 = this;
            java.lang.String r0 = "containingDeclaration"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "annotations"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "outType"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "source"
            r5 = r17
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = r6
            r1 = r7
            r2 = r10
            r3 = r11
            r4 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f6489f = r9
            r6.f6490g = r13
            r6.f6491h = r14
            r6.f6492j = r15
            r1 = r16
            r6.f6493k = r1
            if (r8 != 0) goto L33
            r1 = r6
            goto L34
        L33:
            r1 = r8
        L34:
            r6.l = r1
            return
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(Ei.InterfaceC1080m<R, D> r1, D r2) {
            r0 = this;
            java.lang.Object r0 = r1.m(r0, r2)
            return r0
    }

    @Override // Hi.AbstractC1220t
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1081n L0() {
            r0 = this;
            Ei.n0 r0 = r0.a()
            return r0
    }

    @Override // Ei.o0
    public final boolean N() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1068a a() {
            r0 = this;
            Ei.n0 r0 = r0.a()
            return r0
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1078k a() {
            r0 = this;
            Ei.n0 r0 = r0.a()
            return r0
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final Ei.n0 a() {
            r1 = this;
            Ei.n0 r0 = r1.l
            if (r0 != r1) goto L5
            return r1
        L5:
            Ei.n0 r1 = r0.a()
            return r1
    }

    @Override // Ei.d0
    public final Ei.InterfaceC1079l b(p426uj.k0 r2) {
            r1 = this;
            java.lang.String r0 = "substitutor"
            kotlin.jvm.internal.l.g(r2, r0)
            uj.g0 r2 = r2.f77062a
            boolean r2 = r2.e()
            if (r2 == 0) goto Le
            return r1
        Le:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            r1.<init>()
            throw r1
    }

    @Override // Hi.AbstractC1220t, Ei.InterfaceC1078k
    public final Ei.InterfaceC1068a d() {
            r1 = this;
            Ei.k r1 = super.d()
            java.lang.String r0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor"
            kotlin.jvm.internal.l.e(r1, r0)
            Ei.a r1 = (Ei.InterfaceC1068a) r1
            return r1
    }

    @Override // Hi.AbstractC1220t, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1078k d() {
            r0 = this;
            Ei.a r0 = r0.d()
            return r0
    }

    @Override // Ei.n0
    public final int getIndex() {
            r0 = this;
            int r0 = r0.f6489f
            return r0
    }

    @Override // Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
            r1 = this;
            Ei.q$i r1 = Ei.C1084q.f3457f
            java.lang.String r0 = "LOCAL"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // Ei.InterfaceC1068a
    public final java.util.Collection<Ei.n0> k() {
            r4 = this;
            Ei.a r0 = r4.d()
            java.util.Collection r0 = r0.k()
            java.lang.String r1 = "getOverriddenDescriptors(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L1e:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3a
            java.lang.Object r2 = r0.next()
            Ei.a r2 = (Ei.InterfaceC1068a) r2
            java.util.List r2 = r2.g()
            int r3 = r4.f6489f
            java.lang.Object r2 = r2.get(r3)
            Ei.n0 r2 = (Ei.n0) r2
            r1.add(r2)
            goto L1e
        L3a:
            return r1
    }

    @Override // Ei.o0
    public final /* bridge */ /* synthetic */ p190ij.g l0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.n0
    public final boolean m0() {
            r0 = this;
            boolean r0 = r0.f6492j
            return r0
    }

    @Override // Ei.n0
    public final boolean p0() {
            r0 = this;
            boolean r0 = r0.f6491h
            return r0
    }

    @Override // Ei.n0
    public Ei.n0 r0(Ci.e r13, p087dj.f r14, int r15) {
            r12 = this;
            Hi.e0 r0 = new Hi.e0
            Fi.g r4 = r12.getAnnotations()
            java.lang.String r1 = "<get-annotations>(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            uj.z r6 = r12.getType()
            java.lang.String r1 = "getType(...)"
            kotlin.jvm.internal.l.f(r6, r1)
            boolean r7 = r12.z0()
            Ei.b0$a r11 = Ei.b0.f3431a
            boolean r9 = r12.f6492j
            uj.z r10 = r12.f6493k
            r2 = 0
            boolean r8 = r12.f6491h
            r1 = r13
            r5 = r14
            r3 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    @Override // Ei.n0
    public final p426uj.AbstractC6333z t0() {
            r0 = this;
            uj.z r0 = r0.f6493k
            return r0
    }

    @Override // Ei.n0
    public final boolean z0() {
            r1 = this;
            boolean r0 = r1.f6490g
            if (r0 == 0) goto L17
            Ei.a r1 = r1.d()
            Ei.b r1 = (Ei.InterfaceC1069b) r1
            Ei.b$a r1 = r1.getKind()
            r1.getClass()
            Ei.b$a r0 = Ei.InterfaceC1069b.a.FAKE_OVERRIDE
            if (r1 == r0) goto L17
            r1 = 1
            return r1
        L17:
            r1 = 0
            return r1
    }
}
