package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f6402b;

    public /* synthetic */ L(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6401a = r2
            r0.f6402b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r24) {
            r23 = this;
            r0 = r23
            java.lang.String r1 = "fqName"
            r2 = 0
            r3 = 1
            r4 = 0
            java.lang.Object r5 = r0.f6402b
            int r0 = r0.f6401a
            switch(r0) {
                case 0: goto L1d3;
                case 1: goto L33;
                case 2: goto L1c;
                default: goto Le;
            }
        Le:
            r0 = r24
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.util.List r5 = (java.util.List) r5
            r5.get(r0)
            return r4
        L1c:
            r0 = r24
            Vi.Z$a$a r0 = (Vi.Z.a.C0253a) r0
            java.lang.String r1 = "$this$function"
            kotlin.jvm.internal.l.g(r0, r1)
            Vi.h r1 = Vi.Q.f24269b
            Vi.h[] r1 = new Vi.C2611h[]{r1}
            java.lang.String r5 = (java.lang.String) r5
            r0.a(r5, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L33:
            r0 = r24
            dj.f r0 = (p087dj.f) r0
            java.lang.String r6 = "name"
            kotlin.jvm.internal.l.g(r0, r6)
            Ri.L r5 = (Ri.L) r5
            Ri.v r6 = r5.f18338c
            if (r6 == 0) goto L4d
            tj.h<dj.f, Ei.U> r1 = r6.f18342g
            java.lang.Object r0 = r1.invoke(r0)
            r4 = r0
            Ei.U r4 = (Ei.U) r4
            goto L1d2
        L4d:
            tj.i<Ri.c> r6 = r5.f18340e
            java.lang.Object r6 = r6.invoke()
            Ri.c r6 = (Ri.InterfaceC2024c) r6
            Ui.n r0 = r6.d(r0)
            if (r0 == 0) goto L1d2
            boolean r6 = r0.C()
            if (r6 != 0) goto L1d2
            kotlin.jvm.internal.F r6 = new kotlin.jvm.internal.F
            r6.<init>()
            boolean r7 = r0.isFinal()
            r12 = r7 ^ 1
            Qi.i r7 = r5.f18337b
            Qi.f r9 = D1.v.i(r7, r0)
            Ei.k r8 = r5.q()
            Ei.B r10 = Ei.B.FINAL
            Ei.q0 r11 = r0.getVisibility()
            Ei.r r11 = Ni.L.a(r11)
            dj.f r13 = r0.getName()
            Qi.c r14 = r7.f15907a
            Ji.k r15 = r14.f15883j
            Ji.k$a r15 = r15.a(r0)
            boolean r16 = r0.isFinal()
            if (r16 == 0) goto L9f
            boolean r16 = r0.G()
            if (r16 == 0) goto L9f
            r16 = r3
            r3 = r14
            r14 = r15
            r15 = r16
            goto La4
        L9f:
            r16 = r3
            r3 = r14
            r14 = r15
            r15 = r2
        La4:
            Pi.f r8 = Pi.f.T0(r8, r9, r10, r11, r12, r13, r14, r15)
            r6.f62969a = r8
            r8.Q0(r4, r4, r4, r4)
            Ui.w r8 = r0.getType()
            uj.l0 r9 = p426uj.l0.COMMON
            r10 = 7
            Si.a r9 = com.apple.android.music.library3.X0.h(r9, r2, r4, r10)
            Si.d r10 = r7.f15910d
            uj.z r18 = r10.d(r8, r9)
            boolean r8 = Bi.m.H(r18)
            if (r8 != 0) goto Lca
            boolean r8 = Bi.m.I(r18)
            if (r8 == 0) goto Ld3
        Lca:
            boolean r8 = r0.isFinal()
            if (r8 == 0) goto Ld3
            r0.G()
        Ld3:
            T r8 = r6.f62969a
            r17 = r8
            Hi.T r17 = (Hi.T) r17
            bi.x r19 = p042bi.x.f36258a
            Ei.X r20 = r5.p()
            r21 = 0
            r22 = r19
            r17.S0(r18, r19, r20, r21, r22)
            Ei.k r8 = r5.q()
            boolean r9 = r8 instanceof Ei.InterfaceC1072e
            if (r9 == 0) goto Lf1
            Ei.e r8 = (Ei.InterfaceC1072e) r8
            goto Lf2
        Lf1:
            r8 = r4
        Lf2:
            if (r8 == 0) goto L100
            T r9 = r6.f62969a
            Hi.T r9 = (Hi.T) r9
            lj.d r10 = r3.f15895x
            Hi.T r7 = r10.b(r8, r9, r7)
            r6.f62969a = r7
        L100:
            T r7 = r6.f62969a
            r8 = r7
            Ei.o0 r8 = (Ei.o0) r8
            Hi.T r7 = (Hi.T) r7
            uj.z r7 = r7.getType()
            if (r8 == 0) goto L1cc
            if (r7 == 0) goto L1c6
            int r9 = p151gj.h.f58874a
            boolean r9 = r8.N()
            if (r9 != 0) goto L167
            boolean r9 = p133g1.c.l(r7)
            if (r9 == 0) goto L11e
            goto L167
        L11e:
            boolean r9 = p426uj.m0.b(r7)
            if (r9 == 0) goto L125
            goto L15b
        L125:
            Bi.m r8 = p232kj.d.e(r8)
            boolean r9 = Bi.m.H(r7)
            if (r9 != 0) goto L15b
            vj.o r9 = vj.d.f77903a
            uj.H r10 = r8.v()
            boolean r10 = r9.c(r10, r7)
            if (r10 != 0) goto L15b
            java.lang.String r10 = "Number"
            Ei.e r10 = r8.k(r10)
            uj.H r10 = r10.m()
            boolean r10 = r9.c(r10, r7)
            if (r10 != 0) goto L15b
            uj.H r8 = r8.e()
            boolean r8 = r9.c(r8, r7)
            if (r8 != 0) goto L15b
            boolean r7 = Bi.w.a(r7)
            if (r7 == 0) goto L167
        L15b:
            T r7 = r6.f62969a
            Hi.T r7 = (Hi.T) r7
            Ri.D r8 = new Ri.D
            r8.<init>(r5, r0, r6)
            r7.M0(r4, r8)
        L167:
            T r0 = r6.f62969a
            Ei.U r0 = (Ei.U) r0
            Oi.j$a r3 = r3.f15880g
            r3.getClass()
            if (r0 == 0) goto L178
            T r0 = r6.f62969a
            r4 = r0
            Ei.U r4 = (Ei.U) r4
            goto L1d2
        L178:
            r0 = 6
            r3 = 3
            java.lang.Object[] r3 = new java.lang.Object[r3]
            switch(r0) {
                case 1: goto L196;
                case 2: goto L191;
                case 3: goto L18c;
                case 4: goto L191;
                case 5: goto L187;
                case 6: goto L191;
                case 7: goto L182;
                case 8: goto L191;
                default: goto L17f;
            }
        L17f:
            r3[r2] = r1
            goto L19a
        L182:
            java.lang.String r1 = "javaClass"
            r3[r2] = r1
            goto L19a
        L187:
            java.lang.String r1 = "field"
            r3[r2] = r1
            goto L19a
        L18c:
            java.lang.String r1 = "element"
            r3[r2] = r1
            goto L19a
        L191:
            java.lang.String r1 = "descriptor"
            r3[r2] = r1
            goto L19a
        L196:
            java.lang.String r1 = "member"
            r3[r2] = r1
        L19a:
            java.lang.String r1 = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1"
            r3[r16] = r1
            r1 = 2
            switch(r0) {
                case 1: goto L1b6;
                case 2: goto L1b6;
                case 3: goto L1b1;
                case 4: goto L1b1;
                case 5: goto L1ac;
                case 6: goto L1ac;
                case 7: goto L1a7;
                case 8: goto L1a7;
                default: goto L1a2;
            }
        L1a2:
            java.lang.String r0 = "getClassResolvedFromSource"
            r3[r1] = r0
            goto L1ba
        L1a7:
            java.lang.String r0 = "recordClass"
            r3[r1] = r0
            goto L1ba
        L1ac:
            java.lang.String r0 = "recordField"
            r3[r1] = r0
            goto L1ba
        L1b1:
            java.lang.String r0 = "recordConstructor"
            r3[r1] = r0
            goto L1ba
        L1b6:
            java.lang.String r0 = "recordMethod"
            r3[r1] = r0
        L1ba:
            java.lang.String r0 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r0 = java.lang.String.format(r0, r3)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
        L1c6:
            r0 = 67
            p151gj.h.a(r0)
            throw r4
        L1cc:
            r0 = 66
            p151gj.h.a(r0)
            throw r4
        L1d2:
            return r4
        L1d3:
            r0 = r24
            dj.c r0 = (p087dj.c) r0
            kotlin.jvm.internal.l.g(r0, r1)
            Hi.N r5 = (Hi.N) r5
            Hi.Q r1 = r5.f6407f
            tj.c r2 = r5.f6404c
            Hi.H r0 = r1.a(r5, r0, r2)
            return r0
    }
}
