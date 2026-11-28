package Hi;

/* JADX INFO: renamed from: Hi.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1216o extends Hi.D implements Ei.InterfaceC1071d {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final boolean f6524g0;

    public C1216o(Ei.InterfaceC1072e r9, Ei.InterfaceC1077j r10, Fi.g r11, boolean r12, Ei.InterfaceC1069b.a r13, Ei.b0 r14) {
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L26
            if (r11 == 0) goto L21
            if (r13 == 0) goto L1c
            if (r14 == 0) goto L17
            dj.f r7 = p087dj.h.f56913e
            r1 = r8
            r3 = r9
            r4 = r10
            r6 = r11
            r2 = r13
            r5 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r1.f6524g0 = r12
            return
        L17:
            r8 = 3
            I0(r8)
            throw r0
        L1c:
            r8 = 2
            I0(r8)
            throw r0
        L21:
            r8 = 1
            I0(r8)
            throw r0
        L26:
            r8 = 0
            I0(r8)
            throw r0
    }

    public static /* synthetic */ void I0(int r8) {
            r0 = 27
            r1 = 21
            if (r8 == r1) goto Le
            if (r8 == r0) goto Le
            switch(r8) {
                case 15: goto Le;
                case 16: goto Le;
                case 17: goto Le;
                case 18: goto Le;
                case 19: goto Le;
                default: goto Lb;
            }
        Lb:
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L10
        Le:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        L10:
            r3 = 2
            if (r8 == r1) goto L1a
            if (r8 == r0) goto L1a
            switch(r8) {
                case 15: goto L1a;
                case 16: goto L1a;
                case 17: goto L1a;
                case 18: goto L1a;
                case 19: goto L1a;
                default: goto L18;
            }
        L18:
            r4 = 3
            goto L1b
        L1a:
            r4 = r3
        L1b:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl"
            r6 = 0
            switch(r8) {
                case 1: goto L53;
                case 2: goto L4e;
                case 3: goto L49;
                case 4: goto L23;
                case 5: goto L53;
                case 6: goto L49;
                case 7: goto L23;
                case 8: goto L53;
                case 9: goto L49;
                case 10: goto L44;
                case 11: goto L3f;
                case 12: goto L3a;
                case 13: goto L44;
                case 14: goto L3f;
                case 15: goto L37;
                case 16: goto L37;
                case 17: goto L37;
                case 18: goto L37;
                case 19: goto L37;
                case 20: goto L32;
                case 21: goto L37;
                case 22: goto L2d;
                case 23: goto L28;
                case 24: goto L4e;
                case 25: goto L53;
                case 26: goto L49;
                case 27: goto L37;
                default: goto L23;
            }
        L23:
            java.lang.String r7 = "containingDeclaration"
            r4[r6] = r7
            goto L57
        L28:
            java.lang.String r7 = "newOwner"
            r4[r6] = r7
            goto L57
        L2d:
            java.lang.String r7 = "overriddenDescriptors"
            r4[r6] = r7
            goto L57
        L32:
            java.lang.String r7 = "originalSubstitutor"
            r4[r6] = r7
            goto L57
        L37:
            r4[r6] = r5
            goto L57
        L3a:
            java.lang.String r7 = "typeParameterDescriptors"
            r4[r6] = r7
            goto L57
        L3f:
            java.lang.String r7 = "visibility"
            r4[r6] = r7
            goto L57
        L44:
            java.lang.String r7 = "unsubstitutedValueParameters"
            r4[r6] = r7
            goto L57
        L49:
            java.lang.String r7 = "source"
            r4[r6] = r7
            goto L57
        L4e:
            java.lang.String r7 = "kind"
            r4[r6] = r7
            goto L57
        L53:
            java.lang.String r7 = "annotations"
            r4[r6] = r7
        L57:
            r6 = 1
            if (r8 == r1) goto L7b
            if (r8 == r0) goto L76
            switch(r8) {
                case 15: goto L71;
                case 16: goto L71;
                case 17: goto L6c;
                case 18: goto L67;
                case 19: goto L62;
                default: goto L5f;
            }
        L5f:
            r4[r6] = r5
            goto L7f
        L62:
            java.lang.String r5 = "getOriginal"
            r4[r6] = r5
            goto L7f
        L67:
            java.lang.String r5 = "getConstructedClass"
            r4[r6] = r5
            goto L7f
        L6c:
            java.lang.String r5 = "getContainingDeclaration"
            r4[r6] = r5
            goto L7f
        L71:
            java.lang.String r5 = "calculateContextReceiverParameters"
            r4[r6] = r5
            goto L7f
        L76:
            java.lang.String r5 = "copy"
            r4[r6] = r5
            goto L7f
        L7b:
            java.lang.String r5 = "getOverriddenDescriptors"
            r4[r6] = r5
        L7f:
            switch(r8) {
                case 4: goto La0;
                case 5: goto La0;
                case 6: goto La0;
                case 7: goto L9b;
                case 8: goto L9b;
                case 9: goto L9b;
                case 10: goto L96;
                case 11: goto L96;
                case 12: goto L96;
                case 13: goto L96;
                case 14: goto L96;
                case 15: goto La4;
                case 16: goto La4;
                case 17: goto La4;
                case 18: goto La4;
                case 19: goto La4;
                case 20: goto L91;
                case 21: goto La4;
                case 22: goto L8c;
                case 23: goto L87;
                case 24: goto L87;
                case 25: goto L87;
                case 26: goto L87;
                case 27: goto La4;
                default: goto L82;
            }
        L82:
            java.lang.String r5 = "<init>"
            r4[r3] = r5
            goto La4
        L87:
            java.lang.String r5 = "createSubstitutedCopy"
            r4[r3] = r5
            goto La4
        L8c:
            java.lang.String r5 = "setOverriddenDescriptors"
            r4[r3] = r5
            goto La4
        L91:
            java.lang.String r5 = "substitute"
            r4[r3] = r5
            goto La4
        L96:
            java.lang.String r5 = "initialize"
            r4[r3] = r5
            goto La4
        L9b:
            java.lang.String r5 = "createSynthesized"
            r4[r3] = r5
            goto La4
        La0:
            java.lang.String r5 = "create"
            r4[r3] = r5
        La4:
            java.lang.String r2 = java.lang.String.format(r2, r4)
            if (r8 == r1) goto Lb5
            if (r8 == r0) goto Lb5
            switch(r8) {
                case 15: goto Lb5;
                case 16: goto Lb5;
                case 17: goto Lb5;
                case 18: goto Lb5;
                case 19: goto Lb5;
                default: goto Laf;
            }
        Laf:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r2)
            goto Lba
        Lb5:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r2)
        Lba:
            throw r8
    }

    @Override // Hi.D, Ei.InterfaceC1069b
    public final void C0(java.util.Collection<? extends Ei.InterfaceC1069b> r1) {
            r0 = this;
            if (r1 == 0) goto L3
            return
        L3:
            r0 = 22
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Hi.D, Ei.InterfaceC1078k
    public final <R, D> R D0(Ei.InterfaceC1080m<R, D> r1, D r2) {
            r0 = this;
            java.lang.Object r0 = r1.n(r0, r2)
            return r0
    }

    @Override // Hi.D, Ei.InterfaceC1069b
    public final Ei.InterfaceC1069b E(Ei.InterfaceC1072e r1, Ei.B r2, Ei.AbstractC1083p r3, Ei.InterfaceC1069b.a r4) {
            r0 = this;
            Ei.v r0 = super.M0(r1, r2, r3, r4)
            Ei.d r0 = (Ei.InterfaceC1071d) r0
            return r0
    }

    @Override // Hi.D, Hi.AbstractC1220t
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1081n L0() {
            r0 = this;
            Ei.d r0 = r0.a()
            return r0
    }

    @Override // Hi.D
    public final Ei.InterfaceC1088v M0(Ei.InterfaceC1072e r1, Ei.B r2, Ei.AbstractC1083p r3, Ei.InterfaceC1069b.a r4) {
            r0 = this;
            Ei.v r0 = super.M0(r1, r2, r3, r4)
            Ei.d r0 = (Ei.InterfaceC1071d) r0
            return r0
    }

    @Override // Hi.D
    public /* bridge */ /* synthetic */ Hi.D N0(Ei.InterfaceC1069b.a r1, Ei.InterfaceC1078k r2, Ei.InterfaceC1088v r3, Ei.b0 r4, Fi.g r5, p087dj.f r6) {
            r0 = this;
            Hi.o r0 = r0.W0(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public Hi.C1216o W0(Ei.InterfaceC1069b.a r8, Ei.InterfaceC1078k r9, Ei.InterfaceC1088v r10, Ei.b0 r11, Fi.g r12, p087dj.f r13) {
            r7 = this;
            r10 = 0
            if (r9 == 0) goto L4e
            if (r8 == 0) goto L48
            if (r12 == 0) goto L42
            Ei.b$a r5 = Ei.InterfaceC1069b.a.DECLARATION
            if (r8 == r5) goto L34
            Ei.b$a r10 = Ei.InterfaceC1069b.a.SYNTHESIZED
            if (r8 != r10) goto L10
            goto L34
        L10:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Attempt at creating a constructor that is not a declaration: \ncopy from: "
            r11.<init>(r12)
            r11.append(r7)
            java.lang.String r7 = "\nnewOwner: "
            r11.append(r7)
            r11.append(r9)
            java.lang.String r7 = "\nkind: "
            r11.append(r7)
            r11.append(r8)
            java.lang.String r7 = r11.toString()
            r10.<init>(r7)
            throw r10
        L34:
            Hi.o r0 = new Hi.o
            r1 = r9
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            boolean r4 = r7.f6524g0
            r2 = r7
            r6 = r11
            r3 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        L42:
            r7 = 25
            I0(r7)
            throw r10
        L48:
            r7 = 24
            I0(r7)
            throw r10
        L4e:
            r7 = 23
            I0(r7)
            throw r10
    }

    public final Ei.InterfaceC1072e X0() {
            r0 = this;
            Ei.k r0 = super.d()
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            if (r0 == 0) goto L9
            return r0
        L9:
            r0 = 17
            I0(r0)
            r0 = 0
            throw r0
    }

    public final void Y0(java.util.List r2, Ei.r r3) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L17
            if (r3 == 0) goto L11
            Ei.e r0 = r1.X0()
            java.util.List r0 = r0.n()
            r1.Z0(r2, r3, r0)
            return
        L11:
            r1 = 14
            I0(r1)
            throw r0
        L17:
            r1 = 13
            I0(r1)
            throw r0
    }

    public final void Z0(java.util.List r12, Ei.r r13, java.util.List r14) {
            r11 = this;
            r0 = 0
            if (r12 == 0) goto L61
            if (r13 == 0) goto L5b
            if (r14 == 0) goto L55
            Ei.e r1 = r11.X0()
            boolean r2 = r1.A()
            if (r2 == 0) goto L21
            Ei.k r1 = r1.d()
            boolean r2 = r1 instanceof Ei.InterfaceC1072e
            if (r2 == 0) goto L21
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            Ei.X r1 = r1.H0()
            r4 = r1
            goto L22
        L21:
            r4 = r0
        L22:
            Ei.e r1 = r11.X0()
            java.util.List r2 = r1.Y()
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L3e
            java.util.List r1 = r1.Y()
            if (r1 == 0) goto L38
        L36:
            r5 = r1
            goto L43
        L38:
            r11 = 15
            I0(r11)
            throw r0
        L3e:
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            if (r1 == 0) goto L4f
            goto L36
        L43:
            Ei.B r9 = Ei.B.FINAL
            r3 = 0
            r8 = 0
            r2 = r11
            r7 = r12
            r10 = r13
            r6 = r14
            r2.Q0(r3, r4, r5, r6, r7, r8, r9, r10)
            return
        L4f:
            r11 = 16
            I0(r11)
            throw r0
        L55:
            r11 = 12
            I0(r11)
            throw r0
        L5b:
            r11 = 11
            I0(r11)
            throw r0
        L61:
            r11 = 10
            I0(r11)
            throw r0
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1068a a() {
            r0 = this;
            Ei.d r0 = r0.a()
            return r0
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1069b a() {
            r0 = this;
            Ei.d r0 = r0.a()
            return r0
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final Ei.InterfaceC1071d a() {
            r0 = this;
            Ei.v r0 = super.a()
            Ei.d r0 = (Ei.InterfaceC1071d) r0
            if (r0 == 0) goto L9
            return r0
        L9:
            r0 = 19
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1078k a() {
            r0 = this;
            Ei.d r0 = r0.a()
            return r0
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1088v a() {
            r0 = this;
            Ei.d r0 = r0.a()
            return r0
    }

    @Override // Ei.InterfaceC1077j
    public final boolean a0() {
            r0 = this;
            boolean r0 = r0.f6524g0
            return r0
    }

    @Override // Hi.D, Ei.d0
    public final Ei.InterfaceC1071d b(p426uj.k0 r1) {
            r0 = this;
            if (r1 == 0) goto L9
            Ei.v r0 = super.b(r1)
            Ei.d r0 = (Ei.InterfaceC1071d) r0
            return r0
        L9:
            r0 = 20
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Hi.D, Ei.d0
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1077j b(p426uj.k0 r1) {
            r0 = this;
            Ei.d r0 = r0.b(r1)
            return r0
    }

    @Override // Hi.D, Ei.d0
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1079l b(p426uj.k0 r1) {
            r0 = this;
            Ei.d r0 = r0.b(r1)
            return r0
    }

    @Override // Hi.D, Ei.InterfaceC1088v, Ei.d0
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1088v b(p426uj.k0 r1) {
            r0 = this;
            Ei.d r0 = r0.b(r1)
            return r0
    }

    @Override // Ei.InterfaceC1077j
    public final Ei.InterfaceC1072e b0() {
            r0 = this;
            Ei.e r0 = r0.X0()
            if (r0 == 0) goto L7
            return r0
        L7:
            r0 = 18
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Hi.AbstractC1220t, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1076i d() {
            r0 = this;
            Ei.e r0 = r0.X0()
            return r0
    }

    @Override // Hi.AbstractC1220t, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1078k d() {
            r0 = this;
            Ei.e r0 = r0.X0()
            return r0
    }

    @Override // Hi.D, Ei.InterfaceC1069b, Ei.InterfaceC1068a
    public final java.util.Collection<? extends Ei.InterfaceC1088v> k() {
            r0 = this;
            java.util.Set r0 = java.util.Collections.EMPTY_SET
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 21
            I0(r0)
            r0 = 0
            throw r0
    }
}
