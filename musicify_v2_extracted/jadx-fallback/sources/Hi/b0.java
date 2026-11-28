package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends Hi.D implements Hi.Z {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final Hi.b0.a f6474k0 = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f6475l0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final p408tj.l f6476g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Ei.f0 f6477h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final p408tj.j f6478i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Ei.InterfaceC1071d f6479j0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<Hi.b0> r1 = Hi.b0.class
            java.lang.String r2 = "withDispatchReceiver"
            java.lang.String r3 = "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r1.g(r0)
            r1 = 1
            vi.l[] r1 = new p445vi.l[r1]
            r1[r4] = r0
            Hi.b0.f6475l0 = r1
            Hi.b0$a r0 = new Hi.b0$a
            r0.<init>()
            Hi.b0.f6474k0 = r0
            return
    }

    public b0(p408tj.l r8, Ei.f0 r9, Ei.InterfaceC1071d r10, Hi.Z r11, Fi.g r12, Ei.InterfaceC1069b.a r13, Ei.b0 r14) {
            r7 = this;
            dj.f r6 = p087dj.h.f56913e
            r0 = r7
            r2 = r9
            r3 = r11
            r5 = r12
            r1 = r13
            r4 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0.f6476g0 = r8
            r0.f6477h0 = r2
            boolean r7 = r2.X()
            r0.f6340U = r7
            Hi.a0 r7 = new Hi.a0
            r9 = 0
            r7.<init>(r0, r9, r10)
            tj.c$f r7 = r8.b(r7)
            r0.f6478i0 = r7
            r0.f6479j0 = r10
            return
    }

    @Override // Hi.D, Ei.InterfaceC1069b
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1069b E(Ei.InterfaceC1072e r1, Ei.B r2, Ei.AbstractC1083p r3, Ei.InterfaceC1069b.a r4) {
            r0 = this;
            Hi.Z r0 = r0.W0(r1, r2, r3, r4)
            return r0
    }

    @Override // Hi.D, Hi.AbstractC1220t
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1081n L0() {
            r0 = this;
            Hi.Z r0 = r0.X0()
            return r0
    }

    @Override // Hi.D
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1088v M0(Ei.InterfaceC1072e r1, Ei.B r2, Ei.AbstractC1083p r3, Ei.InterfaceC1069b.a r4) {
            r0 = this;
            Hi.Z r0 = r0.W0(r1, r2, r3, r4)
            return r0
    }

    @Override // Hi.D
    public final Hi.D N0(Ei.InterfaceC1069b.a r9, Ei.InterfaceC1078k r10, Ei.InterfaceC1088v r11, Ei.b0 r12, Fi.g r13, p087dj.f r14) {
            r8 = this;
            java.lang.String r11 = "newOwner"
            kotlin.jvm.internal.l.g(r10, r11)
            java.lang.String r10 = "kind"
            kotlin.jvm.internal.l.g(r9, r10)
            java.lang.String r10 = "annotations"
            kotlin.jvm.internal.l.g(r13, r10)
            Ei.b$a r6 = Ei.InterfaceC1069b.a.DECLARATION
            if (r9 == r6) goto L15
            Ei.b$a r10 = Ei.InterfaceC1069b.a.SYNTHESIZED
        L15:
            Hi.b0 r0 = new Hi.b0
            Ei.d r3 = r8.f6479j0
            tj.l r1 = r8.f6476g0
            Ei.f0 r2 = r8.f6477h0
            r4 = r8
            r7 = r12
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @Override // Hi.Z
    public final Ei.InterfaceC1071d R() {
            r0 = this;
            Ei.d r0 = r0.f6479j0
            return r0
    }

    public final Hi.Z W0(Ei.InterfaceC1072e r2, Ei.B r3, Ei.AbstractC1083p r4, Ei.InterfaceC1069b.a r5) {
            r1 = this;
            java.lang.String r0 = "newOwner"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "visibility"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r5, r0)
            uj.k0 r0 = p426uj.k0.f77061b
            Hi.D$a r1 = r1.R0(r0)
            r1.f6361b = r2
            r1.f6362c = r3
            r1.f6363d = r4
            r1.f6365f = r5
            r2 = 0
            r1.f6371m = r2
            Hi.D r2 = r1.f6381x
            Hi.D r1 = r2.O0(r1)
            java.lang.String r2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor"
            kotlin.jvm.internal.l.e(r1, r2)
            Hi.Z r1 = (Hi.Z) r1
            return r1
    }

    public final Hi.Z X0() {
            r1 = this;
            Ei.v r1 = super.a()
            java.lang.String r0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor"
            kotlin.jvm.internal.l.e(r1, r0)
            Hi.Z r1 = (Hi.Z) r1
            return r1
    }

    public final Hi.b0 Y0(p426uj.k0 r2) {
            r1 = this;
            java.lang.String r0 = "substitutor"
            kotlin.jvm.internal.l.g(r2, r0)
            Ei.v r2 = super.b(r2)
            java.lang.String r0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl"
            kotlin.jvm.internal.l.e(r2, r0)
            Hi.b0 r2 = (Hi.b0) r2
            uj.z r0 = r2.f6354g
            kotlin.jvm.internal.l.d(r0)
            uj.k0 r0 = p426uj.k0.d(r0)
            Ei.d r1 = r1.f6479j0
            Ei.d r1 = r1.a()
            Ei.d r1 = r1.b(r0)
            if (r1 != 0) goto L27
            r1 = 0
            return r1
        L27:
            r2.f6479j0 = r1
            return r2
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1068a a() {
            r0 = this;
            Hi.Z r0 = r0.X0()
            return r0
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1069b a() {
            r0 = this;
            Hi.Z r0 = r0.X0()
            return r0
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1078k a() {
            r0 = this;
            Hi.Z r0 = r0.X0()
            return r0
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1088v a() {
            r0 = this;
            Hi.Z r0 = r0.X0()
            return r0
    }

    @Override // Ei.InterfaceC1077j
    public final boolean a0() {
            r0 = this;
            Ei.d r0 = r0.f6479j0
            boolean r0 = r0.a0()
            return r0
    }

    @Override // Hi.D, Ei.d0
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1077j b(p426uj.k0 r1) {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // Hi.D, Ei.d0
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1079l b(p426uj.k0 r1) {
            r0 = this;
            Hi.b0 r0 = r0.Y0(r1)
            return r0
    }

    @Override // Hi.D, Ei.InterfaceC1088v, Ei.d0
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1088v b(p426uj.k0 r1) {
            r0 = this;
            Hi.b0 r0 = r0.Y0(r1)
            return r0
    }

    @Override // Ei.InterfaceC1077j
    public final Ei.InterfaceC1072e b0() {
            r1 = this;
            Ei.d r1 = r1.f6479j0
            Ei.e r1 = r1.b0()
            java.lang.String r0 = "getConstructedClass(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // Hi.AbstractC1220t, Ei.InterfaceC1078k
    public final Ei.InterfaceC1076i d() {
            r0 = this;
            Ei.f0 r0 = r0.f6477h0
            return r0
    }

    @Override // Hi.AbstractC1220t, Ei.InterfaceC1078k
    public final Ei.InterfaceC1078k d() {
            r0 = this;
            Ei.f0 r0 = r0.f6477h0
            return r0
    }

    @Override // Hi.D, Ei.InterfaceC1068a
    public final p426uj.AbstractC6333z getReturnType() {
            r0 = this;
            uj.z r0 = r0.f6354g
            kotlin.jvm.internal.l.d(r0)
            return r0
    }
}
