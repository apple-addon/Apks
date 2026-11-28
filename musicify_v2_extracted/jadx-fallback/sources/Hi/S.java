package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class S extends Hi.AbstractC1220t implements Ei.T {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ei.B f6426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Ei.U f6427h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f6428j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Ei.InterfaceC1069b.a f6429k;
    public Ei.r l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Ei.InterfaceC1088v f6430x;

    public S(Ei.B r3, Ei.r r4, Ei.U r5, Fi.g r6, p087dj.f r7, boolean r8, boolean r9, boolean r10, Ei.InterfaceC1069b.a r11, Ei.b0 r12) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L30
            if (r4 == 0) goto L2b
            if (r6 == 0) goto L26
            if (r12 == 0) goto L21
            Ei.k r1 = r5.d()
            r2.<init>(r1, r6, r7, r12)
            r2.f6430x = r0
            r2.f6426g = r3
            r2.l = r4
            r2.f6427h = r5
            r2.f6424e = r8
            r2.f6425f = r9
            r2.f6428j = r10
            r2.f6429k = r11
            return
        L21:
            r2 = 5
            I0(r2)
            throw r0
        L26:
            r2 = 3
            I0(r2)
            throw r0
        L2b:
            r2 = 1
            I0(r2)
            throw r0
        L30:
            r2 = 0
            I0(r2)
            throw r0
    }

    public static /* synthetic */ void I0(int r6) {
            switch(r6) {
                case 6: goto L6;
                case 7: goto L3;
                case 8: goto L6;
                case 9: goto L6;
                case 10: goto L6;
                case 11: goto L6;
                case 12: goto L6;
                case 13: goto L6;
                case 14: goto L6;
                case 15: goto L6;
                default: goto L3;
            }
        L3:
            java.lang.String r0 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L8
        L6:
            java.lang.String r0 = "@NotNull method %s.%s must not return null"
        L8:
            r1 = 2
            switch(r6) {
                case 6: goto Le;
                case 7: goto Lc;
                case 8: goto Le;
                case 9: goto Le;
                case 10: goto Le;
                case 11: goto Le;
                case 12: goto Le;
                case 13: goto Le;
                case 14: goto Le;
                case 15: goto Le;
                default: goto Lc;
            }
        Lc:
            r2 = 3
            goto Lf
        Le:
            r2 = r1
        Lf:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl"
            r4 = 0
            switch(r6) {
                case 1: goto L3d;
                case 2: goto L38;
                case 3: goto L33;
                case 4: goto L2e;
                case 5: goto L29;
                case 6: goto L26;
                case 7: goto L21;
                case 8: goto L26;
                case 9: goto L26;
                case 10: goto L26;
                case 11: goto L26;
                case 12: goto L26;
                case 13: goto L26;
                case 14: goto L26;
                case 15: goto L26;
                case 16: goto L1c;
                default: goto L17;
            }
        L17:
            java.lang.String r5 = "modality"
            r2[r4] = r5
            goto L41
        L1c:
            java.lang.String r5 = "overriddenDescriptors"
            r2[r4] = r5
            goto L41
        L21:
            java.lang.String r5 = "substitutor"
            r2[r4] = r5
            goto L41
        L26:
            r2[r4] = r3
            goto L41
        L29:
            java.lang.String r5 = "source"
            r2[r4] = r5
            goto L41
        L2e:
            java.lang.String r5 = "name"
            r2[r4] = r5
            goto L41
        L33:
            java.lang.String r5 = "annotations"
            r2[r4] = r5
            goto L41
        L38:
            java.lang.String r5 = "correspondingProperty"
            r2[r4] = r5
            goto L41
        L3d:
            java.lang.String r5 = "visibility"
            r2[r4] = r5
        L41:
            java.lang.String r4 = "substitute"
            r5 = 1
            switch(r6) {
                case 6: goto L70;
                case 7: goto L47;
                case 8: goto L6d;
                case 9: goto L68;
                case 10: goto L63;
                case 11: goto L5e;
                case 12: goto L59;
                case 13: goto L54;
                case 14: goto L4f;
                case 15: goto L4a;
                default: goto L47;
            }
        L47:
            r2[r5] = r3
            goto L74
        L4a:
            java.lang.String r3 = "getOverriddenDescriptors"
            r2[r5] = r3
            goto L74
        L4f:
            java.lang.String r3 = "getContextReceiverParameters"
            r2[r5] = r3
            goto L74
        L54:
            java.lang.String r3 = "getCorrespondingProperty"
            r2[r5] = r3
            goto L74
        L59:
            java.lang.String r3 = "getCorrespondingVariable"
            r2[r5] = r3
            goto L74
        L5e:
            java.lang.String r3 = "getVisibility"
            r2[r5] = r3
            goto L74
        L63:
            java.lang.String r3 = "getModality"
            r2[r5] = r3
            goto L74
        L68:
            java.lang.String r3 = "getTypeParameters"
            r2[r5] = r3
            goto L74
        L6d:
            r2[r5] = r4
            goto L74
        L70:
            java.lang.String r3 = "getKind"
            r2[r5] = r3
        L74:
            switch(r6) {
                case 6: goto L83;
                case 7: goto L81;
                case 8: goto L83;
                case 9: goto L83;
                case 10: goto L83;
                case 11: goto L83;
                case 12: goto L83;
                case 13: goto L83;
                case 14: goto L83;
                case 15: goto L83;
                case 16: goto L7c;
                default: goto L77;
            }
        L77:
            java.lang.String r3 = "<init>"
            r2[r1] = r3
            goto L83
        L7c:
            java.lang.String r3 = "setOverriddenDescriptors"
            r2[r1] = r3
            goto L83
        L81:
            r2[r1] = r4
        L83:
            java.lang.String r0 = java.lang.String.format(r0, r2)
            switch(r6) {
                case 6: goto L90;
                case 7: goto L8a;
                case 8: goto L90;
                case 9: goto L90;
                case 10: goto L90;
                case 11: goto L90;
                case 12: goto L90;
                case 13: goto L90;
                case 14: goto L90;
                case 15: goto L90;
                default: goto L8a;
            }
        L8a:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r0)
            goto L95
        L90:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r0)
        L95:
            throw r6
    }

    @Override // Ei.InterfaceC1088v
    public final boolean B0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1069b
    public final void C0(java.util.Collection<? extends Ei.InterfaceC1069b> r1) {
            r0 = this;
            if (r1 == 0) goto L3
            return
        L3:
            r0 = 16
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1088v
    public final boolean D() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1069b
    public final Ei.InterfaceC1069b E(Ei.InterfaceC1072e r1, Ei.B r2, Ei.AbstractC1083p r3, Ei.InterfaceC1069b.a r4) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Accessors must be copied by the corresponding property"
            r0.<init>(r1)
            throw r0
    }

    @Override // Ei.InterfaceC1088v
    public final boolean E0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1068a
    public final Ei.X L() {
            r0 = this;
            Ei.U r0 = r0.V()
            Ei.X r0 = r0.L()
            return r0
    }

    @Override // Hi.AbstractC1220t
    public /* bridge */ /* synthetic */ Ei.InterfaceC1081n L0() {
            r0 = this;
            Ei.T r0 = r0.M0()
            return r0
    }

    public abstract Ei.T M0();

    public final java.util.ArrayList N0(boolean r3) {
            r2 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 0
            r0.<init>(r1)
            Ei.U r2 = r2.V()
            java.util.Collection r2 = r2.k()
            java.util.Iterator r2 = r2.iterator()
        L12:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r2.next()
            Ei.U r1 = (Ei.U) r1
            if (r3 == 0) goto L25
            Hi.U r1 = r1.getGetter()
            goto L29
        L25:
            Ei.W r1 = r1.e()
        L29:
            if (r1 == 0) goto L12
            r0.add(r1)
            goto L12
        L2f:
            return r0
    }

    @Override // Ei.InterfaceC1068a
    public final Ei.X O() {
            r0 = this;
            Ei.U r0 = r0.V()
            Ei.X r0 = r0.O()
            return r0
    }

    @Override // Ei.T
    public final Ei.U V() {
            r0 = this;
            Ei.U r0 = r0.f6427h
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 13
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.A
    public final boolean X() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public /* bridge */ /* synthetic */ Ei.InterfaceC1068a a() {
            r0 = this;
            Ei.T r0 = r0.M0()
            return r0
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public /* bridge */ /* synthetic */ Ei.InterfaceC1069b a() {
            r0 = this;
            Ei.T r0 = r0.M0()
            return r0
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public /* bridge */ /* synthetic */ Ei.InterfaceC1078k a() {
            r0 = this;
            Ei.T r0 = r0.M0()
            return r0
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public /* bridge */ /* synthetic */ Ei.InterfaceC1088v a() {
            r0 = this;
            Ei.T r0 = r0.M0()
            return r0
    }

    @Override // Ei.d0
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1079l b(p426uj.k0 r1) {
            r0 = this;
            r0.b(r1)
            return r0
    }

    @Override // Ei.InterfaceC1088v, Ei.d0
    public final Ei.InterfaceC1088v b(p426uj.k0 r1) {
            r0 = this;
            if (r1 == 0) goto L3
            return r0
        L3:
            r0 = 7
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1068a
    public final boolean e0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1068a
    public final <V> V g0(Ei.InterfaceC1068a.InterfaceC0042a<V> r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1069b
    public final Ei.InterfaceC1069b.a getKind() {
            r0 = this;
            Ei.b$a r0 = r0.f6429k
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 6
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1068a
    public final java.util.List<Ei.g0> getTypeParameters() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 9
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
            r0 = this;
            Ei.r r0 = r0.l
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 11
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.A
    public final boolean h0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.A
    public final boolean isExternal() {
            r0 = this;
            boolean r0 = r0.f6425f
            return r0
    }

    @Override // Ei.InterfaceC1088v
    public final boolean isInfix() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1088v
    public final boolean isInline() {
            r0 = this;
            boolean r0 = r0.f6428j
            return r0
    }

    @Override // Ei.InterfaceC1088v
    public final boolean isOperator() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1088v
    public final boolean isSuspend() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.A
    public final Ei.B p() {
            r0 = this;
            Ei.B r0 = r0.f6426g
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 10
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1088v
    public final Ei.InterfaceC1088v q0() {
            r0 = this;
            Ei.v r0 = r0.f6430x
            return r0
    }

    @Override // Ei.InterfaceC1068a
    public final java.util.List<Ei.X> w0() {
            r0 = this;
            Ei.U r0 = r0.V()
            java.util.List r0 = r0.w0()
            if (r0 == 0) goto Lb
            return r0
        Lb:
            r0 = 14
            I0(r0)
            r0 = 0
            throw r0
    }
}
