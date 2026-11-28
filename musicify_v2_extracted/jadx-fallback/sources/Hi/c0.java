package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 extends Hi.AbstractC1215n {
    public final java.util.ArrayList l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f6482x;

    public c0(Ei.InterfaceC1078k r11, Fi.g r12, boolean r13, p426uj.p0 r14, p087dj.f r15, int r16, p408tj.l r17) {
            r10 = this;
            Ei.e0$a r8 = Ei.e0.a.f3436a
            r9 = 0
            if (r11 == 0) goto L3e
            if (r12 == 0) goto L38
            if (r14 == 0) goto L32
            if (r15 == 0) goto L2c
            if (r17 == 0) goto L26
            r0 = r10
            r2 = r11
            r3 = r12
            r6 = r13
            r5 = r14
            r4 = r15
            r7 = r16
            r1 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            java.util.ArrayList r11 = new java.util.ArrayList
            r12 = 1
            r11.<init>(r12)
            r10.l = r11
            r11 = 0
            r10.f6482x = r11
            return
        L26:
            r10 = 25
            I0(r10)
            throw r9
        L2c:
            r10 = 22
            I0(r10)
            throw r9
        L32:
            r10 = 21
            I0(r10)
            throw r9
        L38:
            r10 = 20
            I0(r10)
            throw r9
        L3e:
            r10 = 19
            I0(r10)
            throw r9
    }

    public static /* synthetic */ void I0(int r8) {
            r0 = 28
            r1 = 5
            if (r8 == r1) goto La
            if (r8 == r0) goto La
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Lc
        La:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Lc:
            r3 = 2
            if (r8 == r1) goto L13
            if (r8 == r0) goto L13
            r4 = 3
            goto L14
        L13:
            r4 = r3
        L14:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl"
            r6 = 0
            switch(r8) {
                case 1: goto L4c;
                case 2: goto L47;
                case 3: goto L42;
                case 4: goto L3d;
                case 5: goto L3a;
                case 6: goto L1c;
                case 7: goto L4c;
                case 8: goto L47;
                case 9: goto L42;
                case 10: goto L35;
                case 11: goto L3d;
                case 12: goto L1c;
                case 13: goto L4c;
                case 14: goto L47;
                case 15: goto L42;
                case 16: goto L35;
                case 17: goto L30;
                case 18: goto L3d;
                case 19: goto L1c;
                case 20: goto L4c;
                case 21: goto L47;
                case 22: goto L42;
                case 23: goto L35;
                case 24: goto L2b;
                case 25: goto L3d;
                case 26: goto L26;
                case 27: goto L21;
                case 28: goto L3a;
                default: goto L1c;
            }
        L1c:
            java.lang.String r7 = "containingDeclaration"
            r4[r6] = r7
            goto L50
        L21:
            java.lang.String r7 = "type"
            r4[r6] = r7
            goto L50
        L26:
            java.lang.String r7 = "bound"
            r4[r6] = r7
            goto L50
        L2b:
            java.lang.String r7 = "supertypeLoopsChecker"
            r4[r6] = r7
            goto L50
        L30:
            java.lang.String r7 = "supertypeLoopsResolver"
            r4[r6] = r7
            goto L50
        L35:
            java.lang.String r7 = "source"
            r4[r6] = r7
            goto L50
        L3a:
            r4[r6] = r5
            goto L50
        L3d:
            java.lang.String r7 = "storageManager"
            r4[r6] = r7
            goto L50
        L42:
            java.lang.String r7 = "name"
            r4[r6] = r7
            goto L50
        L47:
            java.lang.String r7 = "variance"
            r4[r6] = r7
            goto L50
        L4c:
            java.lang.String r7 = "annotations"
            r4[r6] = r7
        L50:
            java.lang.String r6 = "createWithDefaultBound"
            r7 = 1
            if (r8 == r1) goto L5f
            if (r8 == r0) goto L5a
            r4[r7] = r5
            goto L61
        L5a:
            java.lang.String r5 = "resolveUpperBounds"
            r4[r7] = r5
            goto L61
        L5f:
            r4[r7] = r6
        L61:
            switch(r8) {
                case 5: goto L7a;
                case 6: goto L76;
                case 7: goto L76;
                case 8: goto L76;
                case 9: goto L76;
                case 10: goto L76;
                case 11: goto L76;
                case 12: goto L76;
                case 13: goto L76;
                case 14: goto L76;
                case 15: goto L76;
                case 16: goto L76;
                case 17: goto L76;
                case 18: goto L76;
                case 19: goto L71;
                case 20: goto L71;
                case 21: goto L71;
                case 22: goto L71;
                case 23: goto L71;
                case 24: goto L71;
                case 25: goto L71;
                case 26: goto L6c;
                case 27: goto L67;
                case 28: goto L7a;
                default: goto L64;
            }
        L64:
            r4[r3] = r6
            goto L7a
        L67:
            java.lang.String r5 = "reportSupertypeLoopError"
            r4[r3] = r5
            goto L7a
        L6c:
            java.lang.String r5 = "addUpperBound"
            r4[r3] = r5
            goto L7a
        L71:
            java.lang.String r5 = "<init>"
            r4[r3] = r5
            goto L7a
        L76:
            java.lang.String r5 = "createForFurtherModification"
            r4[r3] = r5
        L7a:
            java.lang.String r2 = java.lang.String.format(r2, r4)
            if (r8 == r1) goto L88
            if (r8 == r0) goto L88
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r2)
            goto L8d
        L88:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r2)
        L8d:
            throw r8
    }

    public static Hi.c0 P0(Ei.InterfaceC1078k r9, Fi.g r10, boolean r11, p426uj.p0 r12, p087dj.f r13, int r14, p408tj.l r15) {
            r0 = 0
            if (r9 == 0) goto L2f
            if (r10 == 0) goto L2a
            if (r12 == 0) goto L24
            if (r13 == 0) goto L1e
            if (r15 == 0) goto L18
            Hi.c0 r1 = new Hi.c0
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return r1
        L18:
            r9 = 11
            I0(r9)
            throw r0
        L1e:
            r9 = 9
            I0(r9)
            throw r0
        L24:
            r9 = 8
            I0(r9)
            throw r0
        L2a:
            r9 = 7
            I0(r9)
            throw r0
        L2f:
            r9 = 6
            I0(r9)
            throw r0
    }

    public static Hi.c0 Q0(Hi.AbstractC1205d r7, p426uj.p0 r8, p087dj.f r9, int r10, p408tj.c r11) {
            Fi.g$a$a r1 = Fi.g.a.f4448a
            r0 = 0
            if (r7 == 0) goto L6b
            if (r8 == 0) goto L66
            if (r11 == 0) goto L61
            r2 = 0
            r0 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            Hi.c0 r7 = P0(r0, r1, r2, r3, r4, r5, r6)
            Bi.m r8 = p232kj.d.e(r0)
            uj.H r8 = r8.n()
            boolean r9 = r7.f6482x
            java.lang.String r10 = "Type parameter descriptor is already initialized: "
            if (r9 != 0) goto L4b
            boolean r9 = p133g1.c.l(r8)
            if (r9 == 0) goto L28
            goto L2d
        L28:
            java.util.ArrayList r9 = r7.l
            r9.add(r8)
        L2d:
            boolean r8 = r7.f6482x
            if (r8 != 0) goto L35
            r8 = 1
            r7.f6482x = r8
            return r7
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r10)
            java.lang.String r7 = r7.R0()
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            r8.<init>(r7)
            throw r8
        L4b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r10)
            java.lang.String r7 = r7.R0()
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            r8.<init>(r7)
            throw r8
        L61:
            r7 = 4
            I0(r7)
            throw r0
        L66:
            r7 = 2
            I0(r7)
            throw r0
        L6b:
            r7 = 0
            I0(r7)
            throw r0
    }

    @Override // Hi.AbstractC1215n
    public final void N0(p426uj.AbstractC6333z r1) {
            r0 = this;
            if (r1 == 0) goto L3
            return
        L3:
            r0 = 27
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Hi.AbstractC1215n
    public final java.util.List<p426uj.AbstractC6333z> O0() {
            r3 = this;
            boolean r0 = r3.f6482x
            if (r0 == 0) goto L10
            java.util.ArrayList r3 = r3.l
            if (r3 == 0) goto L9
            return r3
        L9:
            r3 = 28
            I0(r3)
            r3 = 0
            throw r3
        L10:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Type parameter descriptor is not initialized: "
            r1.<init>(r2)
            java.lang.String r3 = r3.R0()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public final java.lang.String R0() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            dj.f r1 = r2.getName()
            r0.append(r1)
            java.lang.String r1 = " declared in "
            r0.append(r1)
            Ei.k r2 = r2.d()
            dj.d r2 = p151gj.h.g(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
