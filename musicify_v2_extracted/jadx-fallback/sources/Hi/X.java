package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class X extends Hi.D implements Ei.a0 {
    public X(Ei.InterfaceC1078k r3, Ei.a0 r4, Fi.g r5, p087dj.f r6, Ei.InterfaceC1069b.a r7, Ei.b0 r8) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L2b
            if (r5 == 0) goto L26
            if (r6 == 0) goto L21
            if (r7 == 0) goto L1c
            if (r8 == 0) goto L17
            r1 = r4
            r4 = r3
            r3 = r7
            r7 = r5
            r5 = r1
            r1 = r8
            r8 = r6
            r6 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return
        L17:
            r2 = 4
            I0(r2)
            throw r0
        L1c:
            r2 = 3
            I0(r2)
            throw r0
        L21:
            r2 = 2
            I0(r2)
            throw r0
        L26:
            r2 = 1
            I0(r2)
            throw r0
        L2b:
            r2 = 0
            I0(r2)
            throw r0
    }

    public static /* synthetic */ void I0(int r12) {
            r0 = 30
            r1 = 29
            r2 = 24
            r3 = 23
            r4 = 18
            r5 = 13
            if (r12 == r5) goto L1b
            if (r12 == r4) goto L1b
            if (r12 == r3) goto L1b
            if (r12 == r2) goto L1b
            if (r12 == r1) goto L1b
            if (r12 == r0) goto L1b
            java.lang.String r6 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L1d
        L1b:
            java.lang.String r6 = "@NotNull method %s.%s must not return null"
        L1d:
            r7 = 2
            if (r12 == r5) goto L2c
            if (r12 == r4) goto L2c
            if (r12 == r3) goto L2c
            if (r12 == r2) goto L2c
            if (r12 == r1) goto L2c
            if (r12 == r0) goto L2c
            r8 = 3
            goto L2d
        L2c:
            r8 = r7
        L2d:
            java.lang.Object[] r8 = new java.lang.Object[r8]
            java.lang.String r9 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl"
            r10 = 0
            switch(r12) {
                case 1: goto L65;
                case 2: goto L60;
                case 3: goto L5b;
                case 4: goto L56;
                case 5: goto L35;
                case 6: goto L65;
                case 7: goto L60;
                case 8: goto L5b;
                case 9: goto L56;
                case 10: goto L51;
                case 11: goto L4c;
                case 12: goto L47;
                case 13: goto L44;
                case 14: goto L3f;
                case 15: goto L51;
                case 16: goto L4c;
                case 17: goto L47;
                case 18: goto L44;
                case 19: goto L3f;
                case 20: goto L51;
                case 21: goto L4c;
                case 22: goto L47;
                case 23: goto L44;
                case 24: goto L44;
                case 25: goto L3a;
                case 26: goto L5b;
                case 27: goto L65;
                case 28: goto L56;
                case 29: goto L44;
                case 30: goto L44;
                default: goto L35;
            }
        L35:
            java.lang.String r11 = "containingDeclaration"
            r8[r10] = r11
            goto L69
        L3a:
            java.lang.String r11 = "newOwner"
            r8[r10] = r11
            goto L69
        L3f:
            java.lang.String r11 = "contextReceiverParameters"
            r8[r10] = r11
            goto L69
        L44:
            r8[r10] = r9
            goto L69
        L47:
            java.lang.String r11 = "visibility"
            r8[r10] = r11
            goto L69
        L4c:
            java.lang.String r11 = "unsubstitutedValueParameters"
            r8[r10] = r11
            goto L69
        L51:
            java.lang.String r11 = "typeParameters"
            r8[r10] = r11
            goto L69
        L56:
            java.lang.String r11 = "source"
            r8[r10] = r11
            goto L69
        L5b:
            java.lang.String r11 = "kind"
            r8[r10] = r11
            goto L69
        L60:
            java.lang.String r11 = "name"
            r8[r10] = r11
            goto L69
        L65:
            java.lang.String r11 = "annotations"
            r8[r10] = r11
        L69:
            java.lang.String r10 = "initialize"
            r11 = 1
            if (r12 == r5) goto L8a
            if (r12 == r4) goto L8a
            if (r12 == r3) goto L8a
            if (r12 == r2) goto L85
            if (r12 == r1) goto L80
            if (r12 == r0) goto L7b
            r8[r11] = r9
            goto L8c
        L7b:
            java.lang.String r9 = "newCopyBuilder"
            r8[r11] = r9
            goto L8c
        L80:
            java.lang.String r9 = "copy"
            r8[r11] = r9
            goto L8c
        L85:
            java.lang.String r9 = "getOriginal"
            r8[r11] = r9
            goto L8c
        L8a:
            r8[r11] = r10
        L8c:
            switch(r12) {
                case 5: goto L9c;
                case 6: goto L9c;
                case 7: goto L9c;
                case 8: goto L9c;
                case 9: goto L9c;
                case 10: goto L99;
                case 11: goto L99;
                case 12: goto L99;
                case 13: goto La0;
                case 14: goto L99;
                case 15: goto L99;
                case 16: goto L99;
                case 17: goto L99;
                case 18: goto La0;
                case 19: goto L99;
                case 20: goto L99;
                case 21: goto L99;
                case 22: goto L99;
                case 23: goto La0;
                case 24: goto La0;
                case 25: goto L94;
                case 26: goto L94;
                case 27: goto L94;
                case 28: goto L94;
                case 29: goto La0;
                case 30: goto La0;
                default: goto L8f;
            }
        L8f:
            java.lang.String r9 = "<init>"
            r8[r7] = r9
            goto La0
        L94:
            java.lang.String r9 = "createSubstitutedCopy"
            r8[r7] = r9
            goto La0
        L99:
            r8[r7] = r10
            goto La0
        L9c:
            java.lang.String r9 = "create"
            r8[r7] = r9
        La0:
            java.lang.String r6 = java.lang.String.format(r6, r8)
            if (r12 == r5) goto Lb6
            if (r12 == r4) goto Lb6
            if (r12 == r3) goto Lb6
            if (r12 == r2) goto Lb6
            if (r12 == r1) goto Lb6
            if (r12 == r0) goto Lb6
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            r12.<init>(r6)
            goto Lbb
        Lb6:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>(r6)
        Lbb:
            throw r12
    }

    public static Hi.X X0(Ei.InterfaceC1072e r7, p087dj.f r8, Ei.InterfaceC1069b.a r9, Ei.b0 r10) {
            Fi.g$a$a r3 = Fi.g.a.f4448a
            r0 = 0
            if (r7 == 0) goto L27
            if (r8 == 0) goto L22
            if (r9 == 0) goto L1c
            if (r10 == 0) goto L16
            Hi.X r0 = new Hi.X
            r2 = 0
            r1 = r7
            r4 = r8
            r5 = r9
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        L16:
            r7 = 9
            I0(r7)
            throw r0
        L1c:
            r7 = 8
            I0(r7)
            throw r0
        L22:
            r7 = 7
            I0(r7)
            throw r0
        L27:
            r7 = 5
            I0(r7)
            throw r0
    }

    @Override // Hi.D, Ei.InterfaceC1069b
    public /* bridge */ /* synthetic */ Ei.InterfaceC1069b E(Ei.InterfaceC1072e r1, Ei.B r2, Ei.AbstractC1083p r3, Ei.InterfaceC1069b.a r4) {
            r0 = this;
            Ei.a0 r0 = r0.W0(r1, r2, r3, r4)
            return r0
    }

    @Override // Hi.D, Ei.InterfaceC1088v
    public Ei.InterfaceC1088v.a<? extends Ei.a0> F0() {
            r1 = this;
            uj.k0 r0 = p426uj.k0.f77061b
            Hi.D$a r1 = r1.R0(r0)
            return r1
    }

    @Override // Hi.D, Hi.AbstractC1220t
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1081n L0() {
            r0 = this;
            Ei.a0 r0 = r0.Y0()
            return r0
    }

    @Override // Hi.D
    public /* bridge */ /* synthetic */ Ei.InterfaceC1088v M0(Ei.InterfaceC1072e r1, Ei.B r2, Ei.AbstractC1083p r3, Ei.InterfaceC1069b.a r4) {
            r0 = this;
            Ei.a0 r0 = r0.W0(r1, r2, r3, r4)
            return r0
    }

    @Override // Hi.D
    public Hi.D N0(Ei.InterfaceC1069b.a r4, Ei.InterfaceC1078k r5, Ei.InterfaceC1088v r6, Ei.b0 r7, Fi.g r8, p087dj.f r9) {
            r3 = this;
            r0 = 0
            if (r5 == 0) goto L2c
            if (r4 == 0) goto L26
            if (r8 == 0) goto L20
            r1 = r3
            Hi.X r3 = new Hi.X
            Ei.a0 r6 = (Ei.a0) r6
            if (r9 == 0) goto L17
        Le:
            r2 = r8
            r8 = r4
            r4 = r5
            r5 = r6
            r6 = r2
            r2 = r9
            r9 = r7
            r7 = r2
            goto L1c
        L17:
            dj.f r9 = r1.getName()
            goto Le
        L1c:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r3
        L20:
            r3 = 27
            I0(r3)
            throw r0
        L26:
            r3 = 26
            I0(r3)
            throw r0
        L2c:
            r3 = 25
            I0(r3)
            throw r0
    }

    @Override // Hi.D
    public final /* bridge */ /* synthetic */ void Q0(Hi.W r1, Ei.X r2, java.util.List r3, java.util.List r4, java.util.List r5, p426uj.AbstractC6333z r6, Ei.B r7, Ei.r r8) {
            r0 = this;
            r0.Z0(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public Ei.a0 W0(Ei.InterfaceC1072e r1, Ei.B r2, Ei.AbstractC1083p r3, Ei.InterfaceC1069b.a r4) {
            r0 = this;
            Ei.v r0 = super.M0(r1, r2, r3, r4)
            Ei.a0 r0 = (Ei.a0) r0
            return r0
    }

    public final Ei.a0 Y0() {
            r0 = this;
            Ei.v r0 = super.a()
            Ei.a0 r0 = (Ei.a0) r0
            if (r0 == 0) goto L9
            return r0
        L9:
            r0 = 24
            I0(r0)
            r0 = 0
            throw r0
    }

    public final Hi.X Z0(Hi.W r12, Ei.X r13, java.util.List r14, java.util.List r15, java.util.List r16, p426uj.AbstractC6333z r17, Ei.B r18, Ei.r r19) {
            r11 = this;
            r0 = 0
            if (r14 == 0) goto L2e
            if (r15 == 0) goto L28
            if (r16 == 0) goto L22
            if (r19 == 0) goto L1c
            r10 = 0
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            Hi.X r11 = r1.a1(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
        L1c:
            r11 = 17
            I0(r11)
            throw r0
        L22:
            r11 = 16
            I0(r11)
            throw r0
        L28:
            r11 = 15
            I0(r11)
            throw r0
        L2e:
            r11 = 14
            I0(r11)
            throw r0
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1068a a() {
            r0 = this;
            Ei.a0 r0 = r0.Y0()
            return r0
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1069b a() {
            r0 = this;
            Ei.a0 r0 = r0.Y0()
            return r0
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1078k a() {
            r0 = this;
            Ei.a0 r0 = r0.Y0()
            return r0
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1088v a() {
            r0 = this;
            Ei.a0 r0 = r0.Y0()
            return r0
    }

    public Hi.X a1(Hi.W r2, Ei.X r3, java.util.List r4, java.util.List r5, java.util.List r6, p426uj.AbstractC6333z r7, Ei.B r8, Ei.r r9, java.util.Map r10) {
            r1 = this;
            r0 = 0
            if (r4 == 0) goto L2e
            if (r5 == 0) goto L28
            if (r6 == 0) goto L22
            if (r9 == 0) goto L1c
            super.Q0(r2, r3, r4, r5, r6, r7, r8, r9)
            if (r10 == 0) goto L1b
            boolean r2 = r10.isEmpty()
            if (r2 != 0) goto L1b
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>(r10)
            r1.f6353f0 = r2
        L1b:
            return r1
        L1c:
            r1 = 22
            I0(r1)
            throw r0
        L22:
            r1 = 21
            I0(r1)
            throw r0
        L28:
            r1 = 20
            I0(r1)
            throw r0
        L2e:
            r1 = 19
            I0(r1)
            throw r0
    }
}
