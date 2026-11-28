package Pi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Hi.C1216o implements Pi.a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public java.lang.Boolean f15488h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public java.lang.Boolean f15489i0;

    public b(Ei.InterfaceC1072e r2, Pi.b r3, Fi.g r4, boolean r5, Ei.InterfaceC1069b.a r6, Ei.b0 r7) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L20
            if (r4 == 0) goto L1b
            if (r6 == 0) goto L16
            if (r7 == 0) goto L11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r1.f15488h0 = r0
            r1.f15489i0 = r0
            return
        L11:
            r1 = 3
            I0(r1)
            throw r0
        L16:
            r1 = 2
            I0(r1)
            throw r0
        L1b:
            r1 = 1
            I0(r1)
            throw r0
        L20:
            r1 = 0
            I0(r1)
            throw r0
    }

    public static /* synthetic */ void I0(int r9) {
            r0 = 18
            r1 = 11
            if (r9 == r1) goto Lb
            if (r9 == r0) goto Lb
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Ld
        Lb:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Ld:
            r3 = 2
            if (r9 == r1) goto L14
            if (r9 == r0) goto L14
            r4 = 3
            goto L15
        L14:
            r4 = r3
        L15:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor"
            r6 = 0
            switch(r9) {
                case 1: goto L43;
                case 2: goto L3e;
                case 3: goto L39;
                case 4: goto L1d;
                case 5: goto L43;
                case 6: goto L39;
                case 7: goto L34;
                case 8: goto L3e;
                case 9: goto L43;
                case 10: goto L39;
                case 11: goto L31;
                case 12: goto L34;
                case 13: goto L3e;
                case 14: goto L2c;
                case 15: goto L43;
                case 16: goto L27;
                case 17: goto L22;
                case 18: goto L31;
                default: goto L1d;
            }
        L1d:
            java.lang.String r7 = "containingDeclaration"
            r4[r6] = r7
            goto L47
        L22:
            java.lang.String r7 = "enhancedReturnType"
            r4[r6] = r7
            goto L47
        L27:
            java.lang.String r7 = "enhancedValueParameterTypes"
            r4[r6] = r7
            goto L47
        L2c:
            java.lang.String r7 = "sourceElement"
            r4[r6] = r7
            goto L47
        L31:
            r4[r6] = r5
            goto L47
        L34:
            java.lang.String r7 = "newOwner"
            r4[r6] = r7
            goto L47
        L39:
            java.lang.String r7 = "source"
            r4[r6] = r7
            goto L47
        L3e:
            java.lang.String r7 = "kind"
            r4[r6] = r7
            goto L47
        L43:
            java.lang.String r7 = "annotations"
            r4[r6] = r7
        L47:
            java.lang.String r6 = "createSubstitutedCopy"
            java.lang.String r7 = "enhance"
            r8 = 1
            if (r9 == r1) goto L56
            if (r9 == r0) goto L53
            r4[r8] = r5
            goto L58
        L53:
            r4[r8] = r7
            goto L58
        L56:
            r4[r8] = r6
        L58:
            switch(r9) {
                case 4: goto L6b;
                case 5: goto L6b;
                case 6: goto L6b;
                case 7: goto L68;
                case 8: goto L68;
                case 9: goto L68;
                case 10: goto L68;
                case 11: goto L6f;
                case 12: goto L63;
                case 13: goto L63;
                case 14: goto L63;
                case 15: goto L63;
                case 16: goto L60;
                case 17: goto L60;
                case 18: goto L6f;
                default: goto L5b;
            }
        L5b:
            java.lang.String r5 = "<init>"
            r4[r3] = r5
            goto L6f
        L60:
            r4[r3] = r7
            goto L6f
        L63:
            java.lang.String r5 = "createDescriptor"
            r4[r3] = r5
            goto L6f
        L68:
            r4[r3] = r6
            goto L6f
        L6b:
            java.lang.String r5 = "createJavaConstructor"
            r4[r3] = r5
        L6f:
            java.lang.String r2 = java.lang.String.format(r2, r4)
            if (r9 == r1) goto L7d
            if (r9 == r0) goto L7d
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r2)
            goto L82
        L7d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r2)
        L82:
            throw r9
    }

    public static Pi.b a1(Ei.InterfaceC1072e r8, Fi.g r9, boolean r10, Ti.a r11) {
            r0 = 0
            if (r8 == 0) goto L17
            if (r11 == 0) goto L12
            Pi.b r1 = new Pi.b
            r3 = 0
            Ei.b$a r6 = Ei.InterfaceC1069b.a.DECLARATION
            r2 = r8
            r4 = r9
            r5 = r10
            r7 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L12:
            r8 = 6
            I0(r8)
            throw r0
        L17:
            r8 = 4
            I0(r8)
            throw r0
    }

    @Override // Hi.C1216o, Hi.D
    public final /* bridge */ /* synthetic */ Hi.D N0(Ei.InterfaceC1069b.a r2, Ei.InterfaceC1078k r3, Ei.InterfaceC1088v r4, Ei.b0 r5, Fi.g r6, p087dj.f r7) {
            r1 = this;
            r0 = r4
            r4 = r2
            r2 = r3
            r3 = r0
            r0 = r6
            r6 = r5
            r5 = r0
            Pi.b r1 = r1.b1(r2, r3, r4, r5, r6)
            return r1
    }

    @Override // Hi.D
    public final void T0(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.f15488h0 = r1
            return
    }

    @Override // Hi.D
    public final void U0(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.f15489i0 = r1
            return
    }

    @Override // Hi.C1216o
    public final /* bridge */ /* synthetic */ Hi.C1216o W0(Ei.InterfaceC1069b.a r2, Ei.InterfaceC1078k r3, Ei.InterfaceC1088v r4, Ei.b0 r5, Fi.g r6, p087dj.f r7) {
            r1 = this;
            r0 = r4
            r4 = r2
            r2 = r3
            r3 = r0
            r0 = r6
            r6 = r5
            r5 = r0
            Pi.b r1 = r1.b1(r2, r3, r4, r5, r6)
            return r1
    }

    public final Pi.b b1(Ei.InterfaceC1078k r8, Ei.InterfaceC1088v r9, Ei.InterfaceC1069b.a r10, Fi.g r11, Ei.b0 r12) {
            r7 = this;
            r0 = 0
            if (r8 == 0) goto L67
            if (r10 == 0) goto L61
            if (r11 == 0) goto L5b
            if (r12 == 0) goto L55
            Ei.b$a r0 = Ei.InterfaceC1069b.a.DECLARATION
            if (r10 == r0) goto L36
            Ei.b$a r0 = Ei.InterfaceC1069b.a.SYNTHESIZED
            if (r10 != r0) goto L12
            goto L36
        L12:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Attempt at creating a constructor that is not a declaration: \ncopy from: "
            r11.<init>(r12)
            r11.append(r7)
            java.lang.String r7 = "\nnewOwner: "
            r11.append(r7)
            r11.append(r8)
            java.lang.String r7 = "\nkind: "
            r11.append(r7)
            r11.append(r10)
            java.lang.String r7 = r11.toString()
            r9.<init>(r7)
            throw r9
        L36:
            r1 = r8
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            r2 = r9
            Pi.b r2 = (Pi.b) r2
            Pi.b r0 = new Pi.b
            boolean r4 = r7.f6524g0
            r5 = r10
            r3 = r11
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.lang.Boolean r8 = r7.f15488h0
            r8.getClass()
            r0.f15488h0 = r8
            java.lang.Boolean r7 = r7.f15489i0
            r7.getClass()
            r0.f15489i0 = r7
            return r0
        L55:
            r7 = 10
            I0(r7)
            throw r0
        L5b:
            r7 = 9
            I0(r7)
            throw r0
        L61:
            r7 = 8
            I0(r7)
            throw r0
        L67:
            r7 = 7
            I0(r7)
            throw r0
    }

    @Override // Hi.D, Ei.InterfaceC1068a
    public final boolean e0() {
            r0 = this;
            java.lang.Boolean r0 = r0.f15489i0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // Pi.a
    public final Pi.a u0(p426uj.AbstractC6333z r17, java.util.ArrayList r18, p426uj.AbstractC6333z r19, kotlin.Pair r20) {
            r16 = this;
            r0 = r17
            Ei.e r2 = r16.X0()
            Ei.b$a r4 = r16.getKind()
            Fi.g r5 = r16.getAnnotations()
            Ei.b0 r6 = r16.h()
            r3 = 0
            r1 = r16
            Pi.b r7 = r1.b1(r2, r3, r4, r5, r6)
            if (r0 != 0) goto L20
            r0 = 0
        L1c:
            r1 = r16
            r8 = r0
            goto L27
        L20:
            Fi.g$a$a r1 = Fi.g.a.f4448a
            Hi.W r0 = p151gj.g.h(r7, r0, r1)
            goto L1c
        L27:
            Ei.X r9 = r1.f6357k
            bi.x r10 = p042bi.x.f36258a
            java.util.List r11 = r1.getTypeParameters()
            java.util.List r0 = r1.g()
            r2 = r18
            java.util.ArrayList r12 = com.google.android.gms.internal.measurement.C4609h0.d(r2, r0, r7)
            Ei.B r14 = r1.p()
            Ei.r r15 = r1.getVisibility()
            r13 = r19
            r7.Q0(r8, r9, r10, r11, r12, r13, r14, r15)
            if (r20 == 0) goto L55
            java.lang.Object r0 = r20.getFirst()
            Ei.a$a r0 = (Ei.InterfaceC1068a.InterfaceC0042a) r0
            java.lang.Object r1 = r20.getSecond()
            r7.S0(r0, r1)
        L55:
            return r7
    }
}
