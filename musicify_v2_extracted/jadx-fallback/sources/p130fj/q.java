package p130fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends p130fj.n implements p130fj.s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f58196f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p130fj.w f58197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p020ai.t f58198e;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Ei.InterfaceC1080m<kotlin.Unit, java.lang.StringBuilder> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p130fj.q f58199a;

        /* JADX INFO: renamed from: fj.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0688a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f58200a = null;

            static {
                    fj.B[] r0 = p130fj.B.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    fj.B r1 = p130fj.B.PRETTY     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    fj.B r1 = p130fj.B.DEBUG     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    fj.B r1 = p130fj.B.NONE     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    fj.q.a.C0688a.f58200a = r0
                    return
            }
        }

        public a(p130fj.q r1) {
                r0 = this;
                r0.<init>()
                r0.f58199a = r1
                return
        }

        public final void a(Ei.InterfaceC1088v r10, java.lang.StringBuilder r11) {
                r9 = this;
                java.lang.String r0 = "builder"
                kotlin.jvm.internal.l.g(r11, r0)
                fj.q r9 = r9.f58199a
                boolean r0 = r9.r()
                fj.w r1 = r9.f58197d
                java.lang.String r2 = "getTypeParameters(...)"
                r3 = 1
                if (r0 != 0) goto L15e
                fj.v r0 = r1.f58237g
                vi.l<java.lang.Object>[] r4 = p130fj.w.f58206Y
                r5 = 5
                r5 = r4[r5]
                java.lang.Object r0 = r0.c(r1, r5)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 != 0) goto L143
                java.util.List r0 = r10.w0()
                java.lang.String r5 = "getContextReceiverParameters(...)"
                kotlin.jvm.internal.l.f(r0, r5)
                r9.C(r11, r0)
                r0 = 0
                r9.y(r11, r10, r0)
                Ei.r r0 = r10.getVisibility()
                java.lang.String r5 = "getVisibility(...)"
                kotlin.jvm.internal.l.f(r0, r5)
                r9.i0(r0, r11)
                r9.N(r10, r11)
                fj.v r0 = r1.f58226T
                r5 = 44
                r6 = r4[r5]
                java.lang.Object r0 = r0.c(r1, r6)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L59
                r9.L(r10, r11)
            L59:
                r9.T(r10, r11)
                fj.v r0 = r1.f58226T
                r4 = r4[r5]
                java.lang.Object r0 = r0.c(r1, r4)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                java.lang.String r4 = "suspend"
                if (r0 == 0) goto L11d
                boolean r0 = r10.isOperator()
                r5 = 39
                r6 = 0
                java.lang.String r7 = "getOverriddenDescriptors(...)"
                if (r0 == 0) goto Lb6
                java.util.Collection r0 = r10.k()
                kotlin.jvm.internal.l.f(r0, r7)
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                r8 = r0
                java.util.Collection r8 = (java.util.Collection) r8
                boolean r8 = r8.isEmpty()
                if (r8 == 0) goto L8c
                goto Lb4
            L8c:
                java.util.Iterator r0 = r0.iterator()
            L90:
                boolean r8 = r0.hasNext()
                if (r8 == 0) goto Lb4
                java.lang.Object r8 = r0.next()
                Ei.v r8 = (Ei.InterfaceC1088v) r8
                boolean r8 = r8.isOperator()
                if (r8 == 0) goto L90
                fj.v r0 = r1.f58221O
                vi.l<java.lang.Object>[] r8 = p130fj.w.f58206Y
                r8 = r8[r5]
                java.lang.Object r0 = r0.c(r1, r8)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto Lb6
            Lb4:
                r0 = r3
                goto Lb7
            Lb6:
                r0 = r6
            Lb7:
                boolean r8 = r10.isInfix()
                if (r8 == 0) goto Lf9
                java.util.Collection r8 = r10.k()
                kotlin.jvm.internal.l.f(r8, r7)
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                r7 = r8
                java.util.Collection r7 = (java.util.Collection) r7
                boolean r7 = r7.isEmpty()
                if (r7 == 0) goto Ld0
                goto Lf8
            Ld0:
                java.util.Iterator r7 = r8.iterator()
            Ld4:
                boolean r8 = r7.hasNext()
                if (r8 == 0) goto Lf8
                java.lang.Object r8 = r7.next()
                Ei.v r8 = (Ei.InterfaceC1088v) r8
                boolean r8 = r8.isInfix()
                if (r8 == 0) goto Ld4
                fj.v r7 = r1.f58221O
                vi.l<java.lang.Object>[] r8 = p130fj.w.f58206Y
                r5 = r8[r5]
                java.lang.Object r5 = r7.c(r1, r5)
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto Lf9
            Lf8:
                r6 = r3
            Lf9:
                boolean r5 = r10.D()
                java.lang.String r7 = "tailrec"
                r9.O(r11, r5, r7)
                boolean r5 = r10.isSuspend()
                r9.O(r11, r5, r4)
                boolean r4 = r10.isInline()
                java.lang.String r5 = "inline"
                r9.O(r11, r4, r5)
                java.lang.String r4 = "infix"
                r9.O(r11, r6, r4)
                java.lang.String r4 = "operator"
                r9.O(r11, r0, r4)
                goto L124
            L11d:
                boolean r0 = r10.isSuspend()
                r9.O(r11, r0, r4)
            L124:
                r9.K(r10, r11)
                boolean r0 = r9.u()
                if (r0 == 0) goto L143
                boolean r0 = r10.B0()
                if (r0 == 0) goto L138
                java.lang.String r0 = "/*isHiddenToOvercomeSignatureClash*/ "
                r11.append(r0)
            L138:
                boolean r0 = r10.E0()
                if (r0 == 0) goto L143
                java.lang.String r0 = "/*isHiddenForResolutionEverywhereBesideSupercalls*/ "
                r11.append(r0)
            L143:
                java.lang.String r0 = "fun"
                java.lang.String r0 = r9.J(r0)
                r11.append(r0)
                java.lang.String r0 = " "
                r11.append(r0)
                java.util.List r0 = r10.getTypeParameters()
                kotlin.jvm.internal.l.f(r0, r2)
                r9.d0(r0, r11, r3)
                r9.V(r10, r11)
            L15e:
                r9.Q(r10, r11, r3)
                java.util.List r0 = r10.g()
                java.lang.String r3 = "getValueParameters(...)"
                kotlin.jvm.internal.l.f(r0, r3)
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r3 = r10.e0()
                r9.h0(r0, r3, r11)
                r9.W(r10, r11)
                uj.z r0 = r10.getReturnType()
                fj.v r3 = r1.l
                vi.l<java.lang.Object>[] r4 = p130fj.w.f58206Y
                r5 = 10
                r5 = r4[r5]
                java.lang.Object r3 = r3.c(r1, r5)
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                if (r3 != 0) goto L1bd
                r3 = 9
                r3 = r4[r3]
                fj.v r4 = r1.f58241k
                java.lang.Object r1 = r4.c(r1, r3)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 != 0) goto L1ac
                if (r0 == 0) goto L1ac
                dj.f r1 = Bi.m.f1460e
                dj.d r1 = Bi.s.a.f1525d
                boolean r1 = Bi.m.E(r0, r1)
                if (r1 != 0) goto L1bd
            L1ac:
                java.lang.String r1 = ": "
                r11.append(r1)
                if (r0 != 0) goto L1b6
                java.lang.String r0 = "[NULL]"
                goto L1ba
            L1b6:
                java.lang.String r0 = r9.Y(r0)
            L1ba:
                r11.append(r0)
            L1bd:
                java.util.List r10 = r10.getTypeParameters()
                kotlin.jvm.internal.l.f(r10, r2)
                r9.j0(r11, r10)
                return
        }

        @Override // Ei.InterfaceC1080m
        public final java.lang.Object b(Hi.J r11, java.lang.Object r12) {
                r10 = this;
                r1 = r12
                java.lang.StringBuilder r1 = (java.lang.StringBuilder) r1
                java.lang.String r12 = "builder"
                kotlin.jvm.internal.l.g(r1, r12)
                fj.q r10 = r10.f58199a
                r10.getClass()
                Ei.f r12 = r11.getKind()
                Ei.f r0 = Ei.EnumC1073f.ENUM_ENTRY
                r2 = 0
                r3 = 1
                if (r12 != r0) goto L19
                r12 = r3
                goto L1a
            L19:
                r12 = r2
            L1a:
                boolean r0 = r10.r()
                r4 = 0
                java.lang.String r5 = "companion object"
                java.lang.String r6 = "getVisibility(...)"
                if (r0 != 0) goto L133
                java.util.List r0 = r11.Y()
                java.lang.String r7 = "getContextReceivers(...)"
                kotlin.jvm.internal.l.f(r0, r7)
                r10.C(r1, r0)
                r10.y(r1, r11, r4)
                if (r12 != 0) goto L40
                Ei.r r0 = r11.getVisibility()
                kotlin.jvm.internal.l.f(r0, r6)
                r10.i0(r0, r1)
            L40:
                Ei.f r0 = r11.getKind()
                Ei.f r7 = Ei.EnumC1073f.INTERFACE
                if (r0 != r7) goto L50
                Ei.B r0 = r11.p()
                Ei.B r7 = Ei.B.ABSTRACT
                if (r0 == r7) goto L72
            L50:
                Ei.f r0 = r11.getKind()
                boolean r0 = r0.a()
                if (r0 == 0) goto L62
                Ei.B r0 = r11.p()
                Ei.B r7 = Ei.B.FINAL
                if (r0 == r7) goto L72
            L62:
                Ei.B r0 = r11.p()
                java.lang.String r7 = "getModality(...)"
                kotlin.jvm.internal.l.f(r0, r7)
                Ei.B r7 = p130fj.q.v(r11)
                r10.M(r0, r1, r7)
            L72:
                r10.L(r11, r1)
                java.util.Set r0 = r10.q()
                fj.r r7 = p130fj.r.INNER
                boolean r0 = r0.contains(r7)
                if (r0 == 0) goto L89
                boolean r0 = r11.A()
                if (r0 == 0) goto L89
                r0 = r3
                goto L8a
            L89:
                r0 = r2
            L8a:
                java.lang.String r7 = "inner"
                r10.O(r1, r0, r7)
                java.util.Set r0 = r10.q()
                fj.r r7 = p130fj.r.DATA
                boolean r0 = r0.contains(r7)
                if (r0 == 0) goto La3
                boolean r0 = r11.G0()
                if (r0 == 0) goto La3
                r0 = r3
                goto La4
            La3:
                r0 = r2
            La4:
                java.lang.String r7 = "data"
                r10.O(r1, r0, r7)
                java.util.Set r0 = r10.q()
                fj.r r7 = p130fj.r.INLINE
                boolean r0 = r0.contains(r7)
                if (r0 == 0) goto Lbd
                boolean r0 = r11.isInline()
                if (r0 == 0) goto Lbd
                r0 = r3
                goto Lbe
            Lbd:
                r0 = r2
            Lbe:
                java.lang.String r7 = "inline"
                r10.O(r1, r0, r7)
                java.util.Set r0 = r10.q()
                fj.r r7 = p130fj.r.VALUE
                boolean r0 = r0.contains(r7)
                if (r0 == 0) goto Ld7
                boolean r0 = r11.q()
                if (r0 == 0) goto Ld7
                r0 = r3
                goto Ld8
            Ld7:
                r0 = r2
            Ld8:
                java.lang.String r7 = "value"
                r10.O(r1, r0, r7)
                java.util.Set r0 = r10.q()
                fj.r r7 = p130fj.r.FUN
                boolean r0 = r0.contains(r7)
                if (r0 == 0) goto Lf1
                boolean r0 = r11.c0()
                if (r0 == 0) goto Lf1
                r0 = r3
                goto Lf2
            Lf1:
                r0 = r2
            Lf2:
                java.lang.String r7 = "fun"
                r10.O(r1, r0, r7)
                boolean r0 = r11 instanceof Ei.f0
                if (r0 == 0) goto Lfe
                java.lang.String r0 = "typealias"
                goto L12c
            Lfe:
                boolean r0 = r11.Z()
                if (r0 == 0) goto L106
                r0 = r5
                goto L12c
            L106:
                Ei.f r0 = r11.getKind()
                int[] r7 = fj.n.a.C0687a.f58192a
                int r0 = r0.ordinal()
                r0 = r7[r0]
                switch(r0) {
                    case 1: goto L12a;
                    case 2: goto L127;
                    case 3: goto L124;
                    case 4: goto L121;
                    case 5: goto L11e;
                    case 6: goto L11b;
                    default: goto L115;
                }
            L115:
                ai.n r10 = new ai.n
                r10.<init>()
                throw r10
            L11b:
                java.lang.String r0 = "enum entry"
                goto L12c
            L11e:
                java.lang.String r0 = "annotation class"
                goto L12c
            L121:
                java.lang.String r0 = "object"
                goto L12c
            L124:
                java.lang.String r0 = "enum class"
                goto L12c
            L127:
                java.lang.String r0 = "interface"
                goto L12c
            L12a:
                java.lang.String r0 = "class"
            L12c:
                java.lang.String r0 = r10.J(r0)
                r1.append(r0)
            L133:
                boolean r0 = p151gj.h.l(r11)
                fj.w r7 = r10.f58197d
                if (r0 != 0) goto L148
                boolean r0 = r10.r()
                if (r0 != 0) goto L144
                p130fj.q.X(r1)
            L144:
                r10.Q(r11, r1, r3)
                goto L1ac
            L148:
                fj.v r0 = r7.f58213G
                vi.l<java.lang.Object>[] r8 = p130fj.w.f58206Y
                r9 = 31
                r8 = r8[r9]
                java.lang.Object r0 = r0.c(r7, r8)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                java.lang.String r8 = "getName(...)"
                if (r0 == 0) goto L183
                boolean r0 = r10.r()
                if (r0 == 0) goto L167
                r1.append(r5)
            L167:
                p130fj.q.X(r1)
                Ei.k r0 = r11.d()
                if (r0 == 0) goto L183
                java.lang.String r5 = "of "
                r1.append(r5)
                dj.f r0 = r0.getName()
                kotlin.jvm.internal.l.f(r0, r8)
                java.lang.String r0 = r10.P(r0, r2)
                r1.append(r0)
            L183:
                boolean r0 = r10.u()
                if (r0 != 0) goto L195
                dj.f r0 = r11.getName()
                dj.f r5 = p087dj.h.f56910b
                boolean r0 = kotlin.jvm.internal.l.c(r0, r5)
                if (r0 != 0) goto L1ac
            L195:
                boolean r0 = r10.r()
                if (r0 != 0) goto L19e
                p130fj.q.X(r1)
            L19e:
                dj.f r0 = r11.getName()
                kotlin.jvm.internal.l.f(r0, r8)
                java.lang.String r0 = r10.P(r0, r3)
                r1.append(r0)
            L1ac:
                if (r12 == 0) goto L1b0
                goto L276
            L1b0:
                java.util.List r12 = r11.n()
                java.lang.String r0 = "getDeclaredTypeParameters(...)"
                kotlin.jvm.internal.l.f(r12, r0)
                r10.d0(r12, r1, r2)
                r10.A(r11, r1)
                Ei.f r0 = r11.getKind()
                boolean r0 = r0.a()
                if (r0 != 0) goto L20f
                fj.v r0 = r7.f58239i
                vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
                r5 = 7
                r2 = r2[r5]
                java.lang.Object r0 = r0.c(r7, r2)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L20f
                Ei.d r0 = r11.F()
                if (r0 == 0) goto L20f
                java.lang.String r2 = " "
                r1.append(r2)
                r10.y(r1, r0, r4)
                Ei.r r2 = r0.getVisibility()
                kotlin.jvm.internal.l.f(r2, r6)
                r10.i0(r2, r1)
                java.lang.String r2 = "constructor"
                java.lang.String r2 = r10.J(r2)
                r1.append(r2)
                java.util.List r2 = r0.g()
                java.lang.String r4 = "getValueParameters(...)"
                kotlin.jvm.internal.l.f(r2, r4)
                java.util.Collection r2 = (java.util.Collection) r2
                boolean r0 = r0.e0()
                r10.h0(r2, r0, r1)
            L20f:
                fj.v r0 = r7.f58252x
                vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
                r4 = 22
                r2 = r2[r4]
                java.lang.Object r0 = r0.c(r7, r2)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L224
                goto L273
            L224:
                uj.H r0 = r11.m()
                boolean r0 = Bi.m.F(r0)
                if (r0 == 0) goto L22f
                goto L273
            L22f:
                uj.Y r11 = r11.i()
                java.util.Collection r11 = r11.b()
                java.lang.String r0 = "getSupertypes(...)"
                kotlin.jvm.internal.l.f(r11, r0)
                boolean r0 = r11.isEmpty()
                if (r0 != 0) goto L273
                int r0 = r11.size()
                if (r0 != r3) goto L259
                java.util.Iterator r0 = r11.iterator()
                java.lang.Object r0 = r0.next()
                uj.z r0 = (p426uj.AbstractC6333z) r0
                boolean r0 = Bi.m.y(r0)
                if (r0 == 0) goto L259
                goto L273
            L259:
                p130fj.q.X(r1)
                java.lang.String r0 = ": "
                r1.append(r0)
                r0 = r11
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                Bi.l r5 = new Bi.l
                r11 = 2
                r5.<init>(r10, r11)
                r3 = 0
                r4 = 0
                java.lang.String r2 = ", "
                r6 = 60
                p042bi.v.h0(r0, r1, r2, r3, r4, r5, r6)
            L273:
                r10.j0(r1, r12)
            L276:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }

        @Override // Ei.InterfaceC1080m
        public final java.lang.Object c(Hi.N r2, java.lang.Object r3) {
                r1 = this;
                java.lang.StringBuilder r3 = (java.lang.StringBuilder) r3
                java.lang.String r0 = "builder"
                kotlin.jvm.internal.l.g(r3, r0)
                fj.q r1 = r1.f58199a
                r0 = 1
                r1.Q(r2, r3, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        @Override // Ei.InterfaceC1080m
        public final java.lang.Object d(Hi.P r3, java.lang.Object r4) {
                r2 = this;
                java.lang.StringBuilder r4 = (java.lang.StringBuilder) r4
                java.lang.String r0 = "builder"
                kotlin.jvm.internal.l.g(r4, r0)
                fj.q r2 = r2.f58199a
                r2.getClass()
                java.lang.String r0 = "package-fragment"
                java.lang.String r0 = r2.J(r0)
                r4.append(r0)
                dj.c r0 = r3.f6418e
                dj.d r0 = r0.f56897a
                java.lang.String r0 = r2.H(r0)
                int r1 = r0.length()
                if (r1 <= 0) goto L2b
                java.lang.String r1 = " "
                r4.append(r1)
                r4.append(r0)
            L2b:
                fj.w r0 = r2.f58197d
                boolean r0 = r0.n()
                if (r0 == 0) goto L40
                java.lang.String r0 = " in "
                r4.append(r0)
                Ei.D r3 = r3.d()
                r0 = 0
                r2.Q(r3, r4, r0)
            L40:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }

        public final void e(Ei.T r6, java.lang.StringBuilder r7, java.lang.String r8) {
                r5 = this;
                fj.q r0 = r5.f58199a
                fj.w r1 = r0.f58197d
                fj.v r2 = r1.f58214H
                vi.l<java.lang.Object>[] r3 = p130fj.w.f58206Y
                r4 = 32
                r3 = r3[r4]
                java.lang.Object r1 = r2.c(r1, r3)
                fj.B r1 = (p130fj.B) r1
                int[] r2 = fj.q.a.C0688a.f58200a
                int r1 = r1.ordinal()
                r1 = r2[r1]
                r2 = 1
                if (r1 == r2) goto L2e
                r8 = 2
                if (r1 == r8) goto L2a
                r5 = 3
                if (r1 != r5) goto L24
                return
            L24:
                ai.n r5 = new ai.n
                r5.<init>()
                throw r5
            L2a:
                r5.a(r6, r7)
                return
            L2e:
                r0.L(r6, r7)
                java.lang.String r5 = " for "
                java.lang.String r5 = r8.concat(r5)
                r7.append(r5)
                Ei.U r5 = r6.V()
                java.lang.String r6 = "getCorrespondingProperty(...)"
                kotlin.jvm.internal.l.f(r5, r6)
                p130fj.q.n(r0, r5, r7)
                return
        }

        @Override // Ei.InterfaceC1080m
        public final java.lang.Object f(Hi.H r3, java.lang.Object r4) {
                r2 = this;
                java.lang.StringBuilder r4 = (java.lang.StringBuilder) r4
                java.lang.String r0 = "builder"
                kotlin.jvm.internal.l.g(r4, r0)
                fj.q r2 = r2.f58199a
                r2.getClass()
                java.lang.String r0 = "package"
                java.lang.String r0 = r2.J(r0)
                r4.append(r0)
                dj.c r0 = r3.f6389d
                dj.d r0 = r0.f56897a
                java.lang.String r0 = r2.H(r0)
                int r1 = r0.length()
                if (r1 <= 0) goto L2b
                java.lang.String r1 = " "
                r4.append(r1)
                r4.append(r0)
            L2b:
                fj.w r0 = r2.f58197d
                boolean r0 = r0.n()
                if (r0 == 0) goto L3e
                java.lang.String r0 = " in context of "
                r4.append(r0)
                r0 = 0
                Hi.N r3 = r3.f6388c
                r2.Q(r3, r4, r0)
            L3e:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }

        @Override // Ei.InterfaceC1080m
        public final java.lang.Object g(Hi.AbstractC1215n r2, java.lang.Object r3) {
                r1 = this;
                java.lang.StringBuilder r3 = (java.lang.StringBuilder) r3
                java.lang.String r0 = "builder"
                kotlin.jvm.internal.l.g(r3, r0)
                fj.q r1 = r1.f58199a
                r0 = 1
                r1.b0(r2, r3, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        @Override // Ei.InterfaceC1080m
        public final java.lang.Object h(Hi.AbstractC1207f r1, java.lang.Object r2) {
                r0 = this;
                java.lang.StringBuilder r2 = (java.lang.StringBuilder) r2
                java.lang.String r0 = "builder"
                kotlin.jvm.internal.l.g(r2, r0)
                dj.f r0 = r1.getName()
                r2.append(r0)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // Ei.InterfaceC1080m
        public final java.lang.Object i(Hi.T r2, java.lang.Object r3) {
                r1 = this;
                java.lang.StringBuilder r3 = (java.lang.StringBuilder) r3
                java.lang.String r0 = "descriptor"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "builder"
                kotlin.jvm.internal.l.g(r3, r0)
                fj.q r1 = r1.f58199a
                p130fj.q.n(r1, r2, r3)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        @Override // Ei.InterfaceC1080m
        public final java.lang.Object j(Hi.U r2, java.lang.Object r3) {
                r1 = this;
                java.lang.StringBuilder r3 = (java.lang.StringBuilder) r3
                java.lang.String r0 = "builder"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "getter"
                r1.e(r2, r3, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        @Override // Ei.InterfaceC1080m
        public final /* bridge */ /* synthetic */ kotlin.Unit k(Ei.InterfaceC1088v r1, java.lang.StringBuilder r2) {
                r0 = this;
                java.lang.StringBuilder r2 = (java.lang.StringBuilder) r2
                r0.a(r1, r2)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // Ei.InterfaceC1080m
        public final java.lang.Object l(Hi.AbstractC1211j r3, java.lang.Object r4) {
                r2 = this;
                java.lang.StringBuilder r4 = (java.lang.StringBuilder) r4
                java.lang.String r0 = "builder"
                kotlin.jvm.internal.l.g(r4, r0)
                fj.q r2 = r2.f58199a
                r2.getClass()
                r0 = 0
                r2.y(r4, r3, r0)
                java.lang.String r0 = "getVisibility(...)"
                Ei.p r1 = r3.f6506f
                kotlin.jvm.internal.l.f(r1, r0)
                r2.i0(r1, r4)
                r2.L(r3, r4)
                java.lang.String r0 = "typealias"
                java.lang.String r0 = r2.J(r0)
                r4.append(r0)
                java.lang.String r0 = " "
                r4.append(r0)
                r0 = 1
                r2.Q(r3, r4, r0)
                java.util.List r0 = r3.n()
                r1 = 0
                r2.d0(r0, r4, r1)
                r2.A(r3, r4)
                java.lang.String r0 = " = "
                r4.append(r0)
                sj.w r3 = (p388sj.w) r3
                uj.H r3 = r3.s0()
                java.lang.String r2 = r2.Y(r3)
                r4.append(r2)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }

        @Override // Ei.InterfaceC1080m
        public final java.lang.Object m(Hi.e0 r2, java.lang.Object r3) {
                r1 = this;
                java.lang.StringBuilder r3 = (java.lang.StringBuilder) r3
                java.lang.String r0 = "builder"
                kotlin.jvm.internal.l.g(r3, r0)
                fj.q r1 = r1.f58199a
                r0 = 1
                r1.g0(r2, r0, r3, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        @Override // Ei.InterfaceC1080m
        public final java.lang.Object n(Hi.C1216o r11, java.lang.Object r12) {
                r10 = this;
                java.lang.StringBuilder r12 = (java.lang.StringBuilder) r12
                java.lang.String r0 = "builder"
                kotlin.jvm.internal.l.g(r12, r0)
                fj.q r10 = r10.f58199a
                r10.getClass()
                r0 = 0
                r10.y(r12, r11, r0)
                fj.w r0 = r10.f58197d
                r0.getClass()
                vi.l<java.lang.Object>[] r1 = p130fj.w.f58206Y
                r2 = 13
                r2 = r1[r2]
                fj.v r3 = r0.f58244o
                java.lang.Object r2 = r3.c(r0, r2)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                r3 = 0
                r4 = 1
                if (r2 != 0) goto L37
                Ei.e r2 = r11.b0()
                Ei.B r2 = r2.p()
                Ei.B r5 = Ei.B.SEALED
                if (r2 == r5) goto L48
            L37:
                Ei.r r2 = r11.getVisibility()
                java.lang.String r5 = "getVisibility(...)"
                kotlin.jvm.internal.l.f(r2, r5)
                boolean r2 = r10.i0(r2, r12)
                if (r2 == 0) goto L48
                r2 = r4
                goto L49
            L48:
                r2 = r3
            L49:
                r10.K(r11, r12)
                r5 = 40
                r5 = r1[r5]
                fj.v r6 = r0.f58222P
                java.lang.Object r5 = r6.c(r0, r5)
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                boolean r6 = r11.f6524g0
                if (r5 != 0) goto L67
                if (r6 == 0) goto L67
                if (r2 == 0) goto L65
                goto L67
            L65:
                r2 = r3
                goto L68
            L67:
                r2 = r4
            L68:
                if (r2 == 0) goto L73
                java.lang.String r5 = "constructor"
                java.lang.String r5 = r10.J(r5)
                r12.append(r5)
            L73:
                Ei.e r5 = r11.X0()
                java.lang.String r7 = "getContainingDeclaration(...)"
                kotlin.jvm.internal.l.f(r5, r7)
                fj.v r7 = r0.f58207A
                r8 = 25
                r9 = r1[r8]
                java.lang.Object r7 = r7.c(r0, r9)
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L9f
                if (r2 == 0) goto L95
                java.lang.String r2 = " "
                r12.append(r2)
            L95:
                r10.Q(r5, r12, r4)
                java.util.List r2 = r11.getTypeParameters()
                r10.d0(r2, r12, r3)
            L9f:
                java.util.List r2 = r11.g()
                java.lang.String r3 = "getValueParameters(...)"
                kotlin.jvm.internal.l.f(r2, r3)
                java.util.Collection r2 = (java.util.Collection) r2
                boolean r4 = r11.e0()
                r10.h0(r2, r4, r12)
                r2 = 15
                r1 = r1[r2]
                fj.v r2 = r0.f58246q
                java.lang.Object r1 = r2.c(r0, r1)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 == 0) goto L11f
                if (r6 != 0) goto L11f
                Ei.d r1 = r5.F()
                if (r1 == 0) goto L11f
                java.util.List r1 = r1.g()
                kotlin.jvm.internal.l.f(r1, r3)
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                java.util.Iterator r1 = r1.iterator()
            Ldd:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto Lfa
                java.lang.Object r3 = r1.next()
                r4 = r3
                Ei.n0 r4 = (Ei.n0) r4
                boolean r5 = r4.z0()
                if (r5 != 0) goto Ldd
                uj.z r4 = r4.t0()
                if (r4 != 0) goto Ldd
                r2.add(r3)
                goto Ldd
            Lfa:
                boolean r1 = r2.isEmpty()
                if (r1 != 0) goto L11f
                java.lang.String r1 = " : "
                r12.append(r1)
                java.lang.String r1 = "this"
                java.lang.String r1 = r10.J(r1)
                r12.append(r1)
                fj.p r6 = p130fj.p.f58195a
                java.lang.String r5 = ")"
                r7 = 24
                java.lang.String r3 = ", "
                java.lang.String r4 = "("
                java.lang.String r1 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
                r12.append(r1)
            L11f:
                fj.v r1 = r0.f58207A
                vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
                r2 = r2[r8]
                java.lang.Object r0 = r1.c(r0, r2)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L138
                java.util.List r11 = r11.getTypeParameters()
                r10.j0(r12, r11)
            L138:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }

        @Override // Ei.InterfaceC1080m
        public final java.lang.Object o(Hi.V r2, java.lang.Object r3) {
                r1 = this;
                java.lang.StringBuilder r3 = (java.lang.StringBuilder) r3
                java.lang.String r0 = "builder"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "setter"
                r1.e(r2, r3, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f58201a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f58202b = null;

        static {
                fj.C[] r0 = p130fj.C.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                fj.C r2 = p130fj.C.PLAIN     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                fj.C r3 = p130fj.C.HTML     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                fj.q.b.f58201a = r0
                fj.A[] r0 = p130fj.A.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                fj.A r3 = p130fj.A.ALL     // Catch: java.lang.NoSuchFieldError -> L2a
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L2a
            L2a:
                fj.A r1 = p130fj.A.ONLY_NON_SYNTHESIZED     // Catch: java.lang.NoSuchFieldError -> L32
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L32
            L32:
                fj.A r1 = p130fj.A.NONE     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                fj.q.b.f58202b = r0
                return
        }
    }

    public q(p130fj.w r2) {
            r1 = this;
            r1.<init>()
            r1.f58197d = r2
            Ri.l r2 = new Ri.l
            r0 = 1
            r2.<init>(r1, r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.f58198e = r2
            return
    }

    public static void X(java.lang.StringBuilder r2) {
            int r0 = r2.length()
            r1 = 32
            if (r0 == 0) goto L12
            int r0 = r0 + (-1)
            char r0 = r2.charAt(r0)
            if (r0 == r1) goto L11
            goto L12
        L11:
            return
        L12:
            r2.append(r1)
            return
    }

    public static boolean k0(p426uj.AbstractC6333z r1) {
            boolean r0 = Bi.i.h(r1)
            if (r0 == 0) goto L33
            java.util.List r1 = r1.y()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L1a
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1a
            goto L31
        L1a:
            java.util.Iterator r1 = r1.iterator()
        L1e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r1.next()
            uj.d0 r0 = (p426uj.d0) r0
            boolean r0 = r0.b()
            if (r0 == 0) goto L1e
            goto L33
        L31:
            r1 = 1
            return r1
        L33:
            r1 = 0
            return r1
    }

    public static final void n(p130fj.q r7, Ei.U r8, java.lang.StringBuilder r9) {
            boolean r0 = r7.r()
            java.lang.String r1 = "getTypeParameters(...)"
            r2 = 1
            if (r0 != 0) goto Leb
            fj.w r0 = r7.f58197d
            fj.v r3 = r0.f58237g
            vi.l<java.lang.Object>[] r4 = p130fj.w.f58206Y
            r5 = 5
            r5 = r4[r5]
            java.lang.Object r3 = r3.c(r0, r5)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r5 = 0
            if (r3 != 0) goto Ldb
            java.util.List r3 = r8.w0()
            java.lang.String r6 = "getContextReceiverParameters(...)"
            kotlin.jvm.internal.l.f(r3, r6)
            r7.C(r9, r3)
            java.util.Set r3 = r7.q()
            fj.r r6 = p130fj.r.ANNOTATIONS
            boolean r3 = r3.contains(r6)
            if (r3 != 0) goto L38
            goto L8f
        L38:
            r3 = 0
            r7.y(r9, r8, r3)
            Hi.A r3 = r8.v0()
            if (r3 == 0) goto L47
            Fi.d r6 = Fi.d.FIELD
            r7.y(r9, r3, r6)
        L47:
            Hi.A r3 = r8.P()
            if (r3 == 0) goto L52
            Fi.d r6 = Fi.d.PROPERTY_DELEGATE_FIELD
            r7.y(r9, r3, r6)
        L52:
            fj.v r3 = r0.f58214H
            r6 = 32
            r4 = r4[r6]
            java.lang.Object r0 = r3.c(r0, r4)
            fj.B r0 = (p130fj.B) r0
            fj.B r3 = p130fj.B.NONE
            if (r0 != r3) goto L8f
            Hi.U r0 = r8.getGetter()
            if (r0 == 0) goto L6d
            Fi.d r3 = Fi.d.PROPERTY_GETTER
            r7.y(r9, r0, r3)
        L6d:
            Ei.W r0 = r8.e()
            if (r0 == 0) goto L8f
            Fi.d r3 = Fi.d.PROPERTY_SETTER
            r7.y(r9, r0, r3)
            java.util.List r0 = r0.g()
            java.lang.String r3 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            java.lang.Object r0 = p042bi.v.z0(r0)
            Ei.n0 r0 = (Ei.n0) r0
            kotlin.jvm.internal.l.d(r0)
            Fi.d r3 = Fi.d.SETTER_PARAMETER
            r7.y(r9, r0, r3)
        L8f:
            Ei.r r0 = r8.getVisibility()
            java.lang.String r3 = "getVisibility(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            r7.i0(r0, r9)
            java.util.Set r0 = r7.q()
            fj.r r3 = p130fj.r.CONST
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto Laf
            boolean r0 = r8.isConst()
            if (r0 == 0) goto Laf
            r0 = r2
            goto Lb0
        Laf:
            r0 = r5
        Lb0:
            java.lang.String r3 = "const"
            r7.O(r9, r0, r3)
            r7.L(r8, r9)
            r7.N(r8, r9)
            r7.T(r8, r9)
            java.util.Set r0 = r7.q()
            fj.r r3 = p130fj.r.LATEINIT
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto Ld2
            boolean r0 = r8.x0()
            if (r0 == 0) goto Ld2
            r0 = r2
            goto Ld3
        Ld2:
            r0 = r5
        Ld3:
            java.lang.String r3 = "lateinit"
            r7.O(r9, r0, r3)
            r7.K(r8, r9)
        Ldb:
            r7.f0(r8, r9, r5)
            java.util.List r0 = r8.getTypeParameters()
            kotlin.jvm.internal.l.f(r0, r1)
            r7.d0(r0, r9, r2)
            r7.V(r8, r9)
        Leb:
            r7.Q(r8, r9, r2)
            java.lang.String r0 = ": "
            r9.append(r0)
            uj.z r0 = r8.getType()
            java.lang.String r2 = "getType(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r0 = r7.Y(r0)
            r9.append(r0)
            r7.W(r8, r9)
            r7.I(r8, r9)
            java.util.List r8 = r8.getTypeParameters()
            kotlin.jvm.internal.l.f(r8, r1)
            r7.j0(r9, r8)
            return
    }

    public static Ei.B v(Ei.A r3) {
            boolean r0 = r3 instanceof Ei.InterfaceC1072e
            if (r0 == 0) goto L14
            Ei.e r3 = (Ei.InterfaceC1072e) r3
            Ei.f r3 = r3.getKind()
            Ei.f r0 = Ei.EnumC1073f.INTERFACE
            if (r3 != r0) goto L11
            Ei.B r3 = Ei.B.ABSTRACT
            return r3
        L11:
            Ei.B r3 = Ei.B.FINAL
            return r3
        L14:
            Ei.k r0 = r3.d()
            boolean r1 = r0 instanceof Ei.InterfaceC1072e
            if (r1 == 0) goto L1f
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            goto L20
        L1f:
            r0 = 0
        L20:
            if (r0 != 0) goto L25
            Ei.B r3 = Ei.B.FINAL
            return r3
        L25:
            boolean r1 = r3 instanceof Ei.InterfaceC1069b
            if (r1 != 0) goto L2c
            Ei.B r3 = Ei.B.FINAL
            return r3
        L2c:
            Ei.b r3 = (Ei.InterfaceC1069b) r3
            java.util.Collection r1 = r3.k()
            java.lang.String r2 = "getOverriddenDescriptors(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L48
            Ei.B r1 = r0.p()
            Ei.B r2 = Ei.B.FINAL
            if (r1 == r2) goto L48
            Ei.B r3 = Ei.B.OPEN
            return r3
        L48:
            Ei.f r0 = r0.getKind()
            Ei.f r1 = Ei.EnumC1073f.INTERFACE
            if (r0 != r1) goto L68
            Ei.r r0 = r3.getVisibility()
            Ei.q$d r1 = Ei.C1084q.f3452a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L68
            Ei.B r3 = r3.p()
            Ei.B r0 = Ei.B.ABSTRACT
            if (r3 != r0) goto L65
            return r0
        L65:
            Ei.B r3 = Ei.B.OPEN
            return r3
        L68:
            Ei.B r3 = Ei.B.FINAL
            return r3
    }

    public static /* synthetic */ void z(p130fj.q r1, java.lang.StringBuilder r2, Fi.a r3) {
            r0 = 0
            r1.y(r2, r3, r0)
            return
    }

    public final void A(Ei.InterfaceC1076i r4, java.lang.StringBuilder r5) {
            r3 = this;
            java.util.List r0 = r4.n()
            java.lang.String r1 = "getDeclaredTypeParameters(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            uj.Y r1 = r4.i()
            java.util.List r1 = r1.getParameters()
            java.lang.String r2 = "getParameters(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            boolean r2 = r3.u()
            if (r2 == 0) goto L45
            boolean r4 = r4.A()
            if (r4 == 0) goto L45
            int r4 = r1.size()
            int r2 = r0.size()
            if (r4 <= r2) goto L45
            java.lang.String r4 = " /*captured type parameters: "
            r5.append(r4)
            int r4 = r0.size()
            int r0 = r1.size()
            java.util.List r4 = r1.subList(r4, r0)
            r3.c0(r5, r4)
            java.lang.String r3 = "*/"
            r5.append(r3)
        L45:
            return
    }

    public final java.lang.String B(p190ij.g<?> r7) {
            r6 = this;
            fj.w r0 = r6.f58197d
            fj.v r1 = r0.f58251v
            vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
            r3 = 20
            r2 = r2[r3]
            java.lang.Object r0 = r1.c(r0, r2)
            oi.l r0 = (p308oi.l) r0
            if (r0 == 0) goto L19
            java.lang.Object r6 = r0.invoke(r7)
            java.lang.String r6 = (java.lang.String) r6
            return r6
        L19:
            boolean r0 = r7 instanceof p190ij.C5079b
            if (r0 == 0) goto L50
            ij.b r7 = (p190ij.C5079b) r7
            T r7 = r7.f59905a
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L2c:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L42
            java.lang.Object r1 = r7.next()
            ij.g r1 = (p190ij.g) r1
            java.lang.String r1 = r6.B(r1)
            if (r1 == 0) goto L2c
            r0.add(r1)
            goto L2c
        L42:
            java.lang.String r3 = "}"
            r4 = 0
            java.lang.String r1 = ", "
            java.lang.String r2 = "{"
            r5 = 56
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            return r6
        L50:
            boolean r0 = r7 instanceof p190ij.C5078a
            if (r0 == 0) goto L66
            ij.a r7 = (p190ij.C5078a) r7
            T r7 = r7.f59905a
            Fi.b r7 = (Fi.b) r7
            r0 = 0
            java.lang.String r6 = r6.x(r7, r0)
            java.lang.String r7 = "@"
            java.lang.String r6 = Gj.A.V(r6, r7)
            return r6
        L66:
            boolean r6 = r7 instanceof p190ij.t
            if (r6 == 0) goto Lb9
            ij.t r7 = (p190ij.t) r7
            T r6 = r7.f59905a
            ij.t$a r6 = (ij.t.a) r6
            boolean r7 = r6 instanceof ij.t.a.C0711a
            java.lang.String r0 = "::class"
            if (r7 == 0) goto L8a
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            ij.t$a$a r6 = (ij.t.a.C0711a) r6
            uj.z r6 = r6.f59914a
            r7.append(r6)
            r7.append(r0)
            java.lang.String r6 = r7.toString()
            return r6
        L8a:
            boolean r7 = r6 instanceof ij.t.a.b
            if (r7 == 0) goto Lb3
            ij.t$a$b r6 = (ij.t.a.b) r6
            ij.f r7 = r6.f59915a
            dj.b r7 = r7.f59903a
            dj.c r7 = r7.a()
            dj.d r7 = r7.f56897a
            java.lang.String r7 = r7.f56900a
            ij.f r6 = r6.f59915a
            int r6 = r6.f59904b
            r1 = 0
        La1:
            if (r1 >= r6) goto Lae
            java.lang.String r2 = "kotlin.Array<"
            r3 = 62
            java.lang.String r7 = J3.J.c(r3, r2, r7)
            int r1 = r1 + 1
            goto La1
        Lae:
            java.lang.String r6 = A.c.d(r7, r0)
            return r6
        Lb3:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        Lb9:
            java.lang.String r6 = r7.toString()
            return r6
    }

    public final void C(java.lang.StringBuilder r6, java.util.List r7) {
            r5 = this;
            r0 = r7
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L4c
            java.lang.String r0 = "context("
            r6.append(r0)
            r0 = r7
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L16:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L4c
            int r2 = r1 + 1
            java.lang.Object r3 = r0.next()
            Ei.X r3 = (Ei.X) r3
            Fi.d r4 = Fi.d.RECEIVER
            r5.y(r6, r3, r4)
            uj.z r3 = r3.getType()
            java.lang.String r4 = "getType(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.lang.String r3 = r5.G(r3)
            r6.append(r3)
            int r3 = p042bi.o.s(r7)
            if (r1 != r3) goto L45
            java.lang.String r1 = ") "
            r6.append(r1)
            goto L4a
        L45:
            java.lang.String r1 = ", "
            r6.append(r1)
        L4a:
            r1 = r2
            goto L16
        L4c:
            return
    }

    public final void D(java.lang.StringBuilder r7, p426uj.H r8) {
            r6 = this;
            z(r6, r7, r8)
            boolean r0 = r8 instanceof p426uj.C6322n
            r1 = 0
            if (r0 == 0) goto Lc
            r0 = r8
            uj.n r0 = (p426uj.C6322n) r0
            goto Ld
        Lc:
            r0 = r1
        Ld:
            if (r0 == 0) goto L12
            uj.H r0 = r0.f77070b
            goto L13
        L12:
            r0 = r1
        L13:
            boolean r2 = p133g1.c.l(r8)
            r3 = 0
            if (r2 == 0) goto L9e
            boolean r0 = r8 instanceof wj.i
            if (r0 == 0) goto L2b
            r1 = r8
            wj.i r1 = (wj.i) r1
            wj.k r1 = r1.f82353d
            boolean r1 = r1.e()
            if (r1 == 0) goto L2b
            r1 = 1
            goto L2c
        L2b:
            r1 = r3
        L2c:
            fj.w r2 = r6.f58197d
            if (r1 == 0) goto L68
            fj.v r1 = r2.f58228V
            vi.l<java.lang.Object>[] r4 = p130fj.w.f58206Y
            r5 = 47
            r4 = r4[r5]
            java.lang.Object r1 = r1.c(r2, r4)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L68
            wj.l r1 = wj.l.f82361a
            if (r0 == 0) goto L51
            r0 = r8
            wj.i r0 = (wj.i) r0
            wj.k r0 = r0.f82353d
            boolean r0 = r0.e()
        L51:
            uj.Y r0 = r8.n0()
            java.lang.String r1 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor"
            kotlin.jvm.internal.l.e(r0, r1)
            wj.j r0 = (wj.j) r0
            java.lang.String[] r0 = r0.f82359b
            r0 = r0[r3]
            java.lang.String r6 = r6.E(r0)
            r7.append(r6)
            goto Ld7
        L68:
            if (r0 == 0) goto L87
            fj.v r0 = r2.f58230X
            vi.l<java.lang.Object>[] r1 = p130fj.w.f58206Y
            r3 = 49
            r1 = r1[r3]
            java.lang.Object r0 = r0.c(r2, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L87
            r0 = r8
            wj.i r0 = (wj.i) r0
            java.lang.String r0 = r0.f82357h
            r7.append(r0)
            goto L92
        L87:
            uj.Y r0 = r8.n0()
            java.lang.String r0 = r0.toString()
            r7.append(r0)
        L92:
            java.util.List r0 = r8.y()
            java.lang.String r6 = r6.Z(r0)
            r7.append(r6)
            goto Ld7
        L9e:
            boolean r2 = r8 instanceof p426uj.Q
            if (r2 != 0) goto Lf2
            boolean r2 = r0 instanceof p426uj.Q
            if (r2 != 0) goto Lec
            uj.Y r0 = r8.n0()
            uj.Y r2 = r8.n0()
            Ei.h r2 = r2.d()
            boolean r4 = r2 instanceof Ei.InterfaceC1076i
            if (r4 == 0) goto Lb9
            r1 = r2
            Ei.i r1 = (Ei.InterfaceC1076i) r1
        Lb9:
            Ei.S r1 = Ei.k0.f(r8, r1, r3)
            if (r1 != 0) goto Ld2
            java.lang.String r0 = r6.a0(r0)
            r7.append(r0)
            java.util.List r0 = r8.y()
            java.lang.String r6 = r6.Z(r0)
            r7.append(r6)
            goto Ld5
        Ld2:
            r6.U(r7, r1)
        Ld5:
            kotlin.Unit r6 = kotlin.Unit.f62964a
        Ld7:
            boolean r6 = r8.I0()
            if (r6 == 0) goto Le2
            java.lang.String r6 = "?"
            r7.append(r6)
        Le2:
            boolean r6 = r8 instanceof p426uj.C6322n
            if (r6 == 0) goto Leb
            java.lang.String r6 = " & Any"
            r7.append(r6)
        Leb:
            return
        Lec:
            uj.Q r0 = (p426uj.Q) r0
            r0.getClass()
            throw r1
        Lf2:
            throw r1
    }

    public final java.lang.String E(java.lang.String r2) {
            r1 = this;
            fj.C r1 = r1.s()
            int[] r0 = fj.q.b.f58201a
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L21
            r0 = 2
            if (r1 != r0) goto L1b
            java.lang.String r1 = "<font color=red><b>"
            java.lang.String r0 = "</b></font>"
            java.lang.String r1 = F9.j.c(r1, r2, r0)
            return r1
        L1b:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L21:
            return r2
    }

    public final java.lang.String F(java.lang.String r6, java.lang.String r7, Bi.m r8) {
            r5 = this;
            java.lang.String r0 = "lowerRendered"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "upperRendered"
            kotlin.jvm.internal.l.g(r7, r0)
            boolean r0 = Bj.a.p(r6, r7)
            java.lang.String r1 = "("
            if (r0 == 0) goto L27
            r5 = 0
            boolean r5 = Gj.w.E(r7, r1, r5)
            if (r5 == 0) goto L20
            java.lang.String r5 = ")!"
            java.lang.String r5 = F9.j.c(r1, r6, r5)
            return r5
        L20:
            java.lang.String r5 = "!"
            java.lang.String r5 = r6.concat(r5)
            return r5
        L27:
            fj.b r0 = r5.p()
            dj.c r2 = Bi.s.a.f1495C
            Ei.e r2 = r8.j(r2)
            java.lang.String r0 = r0.a(r2, r5)
            java.lang.String r2 = "Collection"
            java.lang.String r0 = Gj.A.i0(r0, r2)
            java.lang.String r2 = "Mutable"
            java.lang.String r2 = r0.concat(r2)
            java.lang.String r3 = "(Mutable)"
            java.lang.String r3 = r0.concat(r3)
            java.lang.String r2 = Bj.a.m(r6, r2, r7, r0, r3)
            if (r2 == 0) goto L4e
            return r2
        L4e:
            java.lang.String r2 = "MutableMap.MutableEntry"
            java.lang.String r2 = r0.concat(r2)
            java.lang.String r3 = "Map.Entry"
            java.lang.String r3 = r0.concat(r3)
            java.lang.String r4 = "(Mutable)Map.(Mutable)Entry"
            java.lang.String r0 = r0.concat(r4)
            java.lang.String r0 = Bj.a.m(r6, r2, r7, r3, r0)
            if (r0 == 0) goto L67
            return r0
        L67:
            fj.b r0 = r5.p()
            java.lang.String r2 = "Array"
            Ei.e r8 = r8.k(r2)
            java.lang.String r8 = r0.a(r8, r5)
            java.lang.String r8 = Gj.A.i0(r8, r2)
            java.lang.String r0 = "Array<"
            java.lang.String r0 = r5.o(r0)
            java.lang.String r0 = r8.concat(r0)
            java.lang.String r2 = "Array<out "
            java.lang.String r2 = r5.o(r2)
            java.lang.String r2 = r8.concat(r2)
            java.lang.String r3 = "Array<(out) "
            java.lang.String r5 = r5.o(r3)
            java.lang.String r5 = r8.concat(r5)
            java.lang.String r5 = Bj.a.m(r6, r0, r7, r2, r5)
            if (r5 == 0) goto L9e
            return r5
        L9e:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r1)
            r5.append(r6)
            java.lang.String r6 = ".."
            r5.append(r6)
            r5.append(r7)
            r6 = 41
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            return r5
    }

    public final java.lang.String G(p426uj.AbstractC6333z r2) {
            r1 = this;
            java.lang.String r1 = r1.Y(r2)
            boolean r0 = k0(r2)
            if (r0 == 0) goto L10
            boolean r0 = p426uj.m0.e(r2)
            if (r0 == 0) goto L14
        L10:
            boolean r2 = r2 instanceof p426uj.C6322n
            if (r2 == 0) goto L1c
        L14:
            java.lang.String r2 = "("
            r0 = 41
            java.lang.String r1 = J3.J.c(r0, r2, r1)
        L1c:
            return r1
    }

    public final java.lang.String H(p087dj.d r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.List r2 = p087dj.d.e(r2)
            java.lang.String r2 = Bj.a.l(r2)
            java.lang.String r1 = r1.o(r2)
            return r1
    }

    public final void I(Ei.o0 r5, java.lang.StringBuilder r6) {
            r4 = this;
            fj.w r0 = r4.f58197d
            fj.v r1 = r0.f58250u
            vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
            r3 = 19
            r2 = r2[r3]
            java.lang.Object r0 = r1.c(r0, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2e
            ij.g r5 = r5.l0()
            if (r5 == 0) goto L2e
            java.lang.String r5 = r4.B(r5)
            if (r5 == 0) goto L2e
            java.lang.String r0 = " = "
            r6.append(r0)
            java.lang.String r4 = r4.o(r5)
            r6.append(r4)
        L2e:
            return
    }

    public final java.lang.String J(java.lang.String r4) {
            r3 = this;
            fj.C r0 = r3.s()
            int[] r1 = fj.q.b.f58201a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L38
            r1 = 2
            if (r0 != r1) goto L32
            fj.w r3 = r3.f58197d
            fj.v r0 = r3.f58229W
            vi.l<java.lang.Object>[] r1 = p130fj.w.f58206Y
            r2 = 48
            r1 = r1[r2]
            java.lang.Object r3 = r0.c(r3, r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L29
            goto L38
        L29:
            java.lang.String r3 = "<b>"
            java.lang.String r0 = "</b>"
            java.lang.String r3 = F9.j.c(r3, r4, r0)
            return r3
        L32:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L38:
            return r4
    }

    public final void K(Ei.InterfaceC1069b r3, java.lang.StringBuilder r4) {
            r2 = this;
            java.util.Set r0 = r2.q()
            fj.r r1 = p130fj.r.MEMBER_KIND
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto Ld
            goto L34
        Ld:
            boolean r2 = r2.u()
            if (r2 == 0) goto L34
            Ei.b$a r2 = r3.getKind()
            Ei.b$a r0 = Ei.InterfaceC1069b.a.DECLARATION
            if (r2 == r0) goto L34
            java.lang.String r2 = "/*"
            r4.append(r2)
            Ei.b$a r2 = r3.getKind()
            java.lang.String r2 = r2.name()
            java.lang.String r2 = Bj.a.o(r2)
            r4.append(r2)
            java.lang.String r2 = "*/ "
            r4.append(r2)
        L34:
            return
    }

    public final void L(Ei.A r5, java.lang.StringBuilder r6) {
            r4 = this;
            boolean r0 = r5.isExternal()
            java.lang.String r1 = "external"
            r4.O(r6, r0, r1)
            java.util.Set r0 = r4.q()
            fj.r r1 = p130fj.r.EXPECT
            boolean r0 = r0.contains(r1)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1f
            boolean r0 = r5.h0()
            if (r0 == 0) goto L1f
            r0 = r2
            goto L20
        L1f:
            r0 = r1
        L20:
            java.lang.String r3 = "expect"
            r4.O(r6, r0, r3)
            java.util.Set r0 = r4.q()
            fj.r r3 = p130fj.r.ACTUAL
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L38
            boolean r5 = r5.X()
            if (r5 == 0) goto L38
            r1 = r2
        L38:
            java.lang.String r5 = "actual"
            r4.O(r6, r1, r5)
            return
    }

    public final void M(Ei.B r5, java.lang.StringBuilder r6, Ei.B r7) {
            r4 = this;
            fj.w r0 = r4.f58197d
            fj.v r1 = r0.f58245p
            vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
            r3 = 14
            r2 = r2[r3]
            java.lang.Object r0 = r1.c(r0, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L19
            if (r5 != r7) goto L19
            return
        L19:
            java.util.Set r7 = r4.q()
            fj.r r0 = p130fj.r.MODALITY
            boolean r7 = r7.contains(r0)
            java.lang.String r5 = r5.name()
            java.lang.String r5 = Bj.a.o(r5)
            r4.O(r6, r7, r5)
            return
    }

    public final void N(Ei.InterfaceC1069b r5, java.lang.StringBuilder r6) {
            r4 = this;
            boolean r0 = p151gj.h.s(r5)
            if (r0 == 0) goto Le
            Ei.B r0 = r5.p()
            Ei.B r1 = Ei.B.FINAL
            if (r0 == r1) goto L34
        Le:
            fj.w r0 = r4.f58197d
            fj.v r1 = r0.f58208B
            vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
            r3 = 26
            r2 = r2[r3]
            java.lang.Object r0 = r1.c(r0, r2)
            fj.z r0 = (p130fj.z) r0
            fj.z r1 = p130fj.z.RENDER_OVERRIDE
            if (r0 != r1) goto L35
            Ei.B r0 = r5.p()
            Ei.B r1 = Ei.B.OPEN
            if (r0 != r1) goto L35
            java.util.Collection r0 = r5.k()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L35
        L34:
            return
        L35:
            Ei.B r0 = r5.p()
            java.lang.String r1 = "getModality(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            Ei.B r5 = v(r5)
            r4.M(r0, r6, r5)
            return
    }

    public final void O(java.lang.StringBuilder r1, boolean r2, java.lang.String r3) {
            r0 = this;
            if (r2 == 0) goto Le
            java.lang.String r0 = r0.J(r3)
            r1.append(r0)
            java.lang.String r0 = " "
            r1.append(r0)
        Le:
            return
    }

    public final java.lang.String P(p087dj.f r5, boolean r6) {
            r4 = this;
            java.lang.String r5 = Bj.a.k(r5)
            java.lang.String r5 = r4.o(r5)
            fj.w r0 = r4.f58197d
            fj.v r1 = r0.f58229W
            vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
            r3 = 48
            r2 = r2[r3]
            java.lang.Object r0 = r1.c(r0, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L31
            fj.C r4 = r4.s()
            fj.C r0 = p130fj.C.HTML
            if (r4 != r0) goto L31
            if (r6 == 0) goto L31
            java.lang.String r4 = "<b>"
            java.lang.String r6 = "</b>"
            java.lang.String r4 = F9.j.c(r4, r5, r6)
            return r4
        L31:
            return r5
    }

    public final void Q(Ei.InterfaceC1078k r2, java.lang.StringBuilder r3, boolean r4) {
            r1 = this;
            dj.f r2 = r2.getName()
            java.lang.String r0 = "getName(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r1 = r1.P(r2, r4)
            r3.append(r1)
            return
    }

    public final void R(java.lang.StringBuilder r9, p426uj.AbstractC6333z r10) {
            r8 = this;
            uj.o0 r0 = r10.K0()
            boolean r1 = r0 instanceof p426uj.C6309a
            if (r1 == 0) goto Lb
            uj.a r0 = (p426uj.C6309a) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 == 0) goto La0
            fj.w r10 = r8.f58197d
            fj.v r1 = r10.f58224R
            vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
            r3 = 42
            r3 = r2[r3]
            java.lang.Object r1 = r1.c(r10, r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            java.lang.String r3 = "</i></font>"
            java.lang.String r4 = " */"
            java.lang.String r5 = " /* "
            java.lang.String r6 = "<font color=\"808080\"><i>"
            uj.H r7 = r0.f77034c
            uj.H r0 = r0.f77033b
            if (r1 == 0) goto L68
            r8.S(r9, r0)
            r0 = 43
            r0 = r2[r0]
            fj.v r1 = r10.f58225S
            java.lang.Object r10 = r1.c(r10, r0)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L9f
            fj.C r10 = r8.s()
            fj.C r0 = p130fj.C.HTML
            if (r10 != r0) goto L50
            r9.append(r6)
        L50:
            r9.append(r5)
            java.lang.String r10 = "from: "
            r9.append(r10)
            r8.S(r9, r7)
            r9.append(r4)
            fj.C r8 = r8.s()
            if (r8 != r0) goto L9f
            r9.append(r3)
            return
        L68:
            r8.S(r9, r7)
            r1 = 41
            r1 = r2[r1]
            fj.v r2 = r10.f58223Q
            java.lang.Object r10 = r2.c(r10, r1)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L9f
            fj.C r10 = r8.s()
            fj.C r1 = p130fj.C.HTML
            if (r10 != r1) goto L88
            r9.append(r6)
        L88:
            r9.append(r5)
            java.lang.String r10 = "= "
            r9.append(r10)
            r8.S(r9, r0)
            r9.append(r4)
            fj.C r8 = r8.s()
            if (r8 != r1) goto L9f
            r9.append(r3)
        L9f:
            return
        La0:
            r8.S(r9, r10)
            return
    }

    public final void S(java.lang.StringBuilder r18, p426uj.AbstractC6333z r19) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r2 instanceof p426uj.q0
            fj.w r4 = r0.f58197d
            if (r3 == 0) goto L21
            boolean r3 = r4.n()
            if (r3 == 0) goto L21
            r3 = r2
            uj.q0 r3 = (p426uj.q0) r3
            boolean r3 = r3.M0()
            if (r3 != 0) goto L21
            java.lang.String r0 = "<Not computed yet>"
            r1.append(r0)
            return
        L21:
            uj.o0 r2 = r2.K0()
            boolean r3 = r2 instanceof p426uj.AbstractC6327t
            if (r3 == 0) goto L33
            uj.t r2 = (p426uj.AbstractC6327t) r2
            java.lang.String r0 = r2.P0(r0, r0)
            r1.append(r0)
            return
        L33:
            boolean r3 = r2 instanceof p426uj.H
            if (r3 == 0) goto L253
            uj.H r2 = (p426uj.H) r2
            wj.i r3 = p426uj.m0.f77066b
            boolean r3 = r2.equals(r3)
            java.lang.String r5 = "???"
            if (r3 != 0) goto L24f
            uj.Y r3 = r2.n0()
            wj.i r6 = p426uj.m0.f77065a
            uj.Y r6 = r6.f82351b
            if (r3 != r6) goto L4f
            goto L24f
        L4f:
            uj.Y r3 = r2.n0()
            boolean r6 = r3 instanceof wj.j
            r7 = 0
            if (r6 == 0) goto L8f
            wj.j r3 = (wj.j) r3
            wj.k r3 = r3.f82358a
            wj.k r6 = wj.k.UNINFERRED_TYPE_VARIABLE
            if (r3 != r6) goto L8f
            fj.v r3 = r4.f58249t
            vi.l<java.lang.Object>[] r6 = p130fj.w.f58206Y
            r8 = 18
            r6 = r6[r8]
            java.lang.Object r3 = r3.c(r4, r6)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L8b
            uj.Y r2 = r2.n0()
            java.lang.String r3 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor"
            kotlin.jvm.internal.l.e(r2, r3)
            wj.j r2 = (wj.j) r2
            java.lang.String[] r2 = r2.f82359b
            r2 = r2[r7]
            java.lang.String r0 = r0.E(r2)
            r1.append(r0)
            return
        L8b:
            r1.append(r5)
            return
        L8f:
            boolean r3 = p133g1.c.l(r2)
            if (r3 == 0) goto L99
            r0.D(r1, r2)
            return
        L99:
            boolean r3 = k0(r2)
            if (r3 == 0) goto L24b
            int r3 = r1.length()
            ai.t r6 = r0.f58198e
            java.lang.Object r6 = r6.getValue()
            fj.q r6 = (p130fj.q) r6
            z(r6, r1, r2)
            int r6 = r1.length()
            r8 = 1
            if (r6 == r3) goto Lb7
            r6 = r8
            goto Lb8
        Lb7:
            r6 = r7
        Lb8:
            uj.z r9 = Bi.i.f(r2)
            java.util.List r10 = Bi.i.d(r2)
            boolean r11 = Bi.i.i(r2)
            boolean r12 = r2.I0()
            if (r12 != 0) goto Ld1
            if (r6 == 0) goto Lcf
            if (r9 == 0) goto Lcf
            goto Ld1
        Lcf:
            r13 = r7
            goto Ld2
        Ld1:
            r13 = r8
        Ld2:
            java.lang.String r14 = "("
            if (r13 == 0) goto L100
            if (r11 == 0) goto Lde
            r6 = 40
            r1.insert(r3, r6)
            goto L100
        Lde:
            if (r6 == 0) goto Lfd
            char r3 = Gj.B.p0(r1)
            Gj.C1149a.q(r3)
            int r3 = Gj.A.K(r1)
            int r3 = r3 - r8
            char r3 = r1.charAt(r3)
            r6 = 41
            if (r3 == r6) goto Lfd
            int r3 = Gj.A.K(r1)
            java.lang.String r6 = "()"
            r1.insert(r3, r6)
        Lfd:
            r1.append(r14)
        L100:
            r3 = r10
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            java.lang.String r6 = ") "
            java.lang.String r15 = ", "
            if (r3 != 0) goto L140
            java.lang.String r3 = "context("
            r1.append(r3)
            int r3 = p042bi.o.s(r10)
            java.util.List r3 = r10.subList(r7, r3)
            java.util.Iterator r3 = r3.iterator()
        L11e:
            boolean r16 = r3.hasNext()
            if (r16 == 0) goto L134
            java.lang.Object r16 = r3.next()
            r7 = r16
            uj.z r7 = (p426uj.AbstractC6333z) r7
            r0.R(r1, r7)
            r1.append(r15)
            r7 = 0
            goto L11e
        L134:
            java.lang.Object r3 = p042bi.v.l0(r10)
            uj.z r3 = (p426uj.AbstractC6333z) r3
            r0.R(r1, r3)
            r1.append(r6)
        L140:
            java.lang.String r3 = "suspend"
            r0.O(r1, r11, r3)
            java.lang.String r3 = ")"
            if (r9 == 0) goto L180
            boolean r7 = k0(r9)
            if (r7 == 0) goto L155
            boolean r7 = r9.I0()
            if (r7 == 0) goto L16d
        L155:
            boolean r7 = Bi.i.i(r9)
            if (r7 != 0) goto L16d
            Fi.g r7 = r9.getAnnotations()
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L166
            goto L16d
        L166:
            boolean r7 = r9 instanceof p426uj.C6322n
            if (r7 == 0) goto L16b
            goto L16d
        L16b:
            r7 = 0
            goto L16e
        L16d:
            r7 = r8
        L16e:
            if (r7 == 0) goto L173
            r1.append(r14)
        L173:
            r0.R(r1, r9)
            if (r7 == 0) goto L17b
            r1.append(r3)
        L17b:
            java.lang.String r7 = "."
            r1.append(r7)
        L180:
            r1.append(r14)
            boolean r7 = Bi.i.h(r2)
            java.lang.String r9 = "getType(...)"
            if (r7 == 0) goto L1a5
            Fi.g r7 = r2.getAnnotations()
            dj.c r10 = Bi.s.a.f1537p
            Fi.b r7 = r7.x(r10)
            if (r7 == 0) goto L1a5
            java.util.List r7 = r2.y()
            int r7 = r7.size()
            if (r7 > r8) goto L1a5
            r1.append(r5)
            goto L1fc
        L1a5:
            java.util.List r5 = Bi.i.g(r2)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
            r7 = 0
        L1b0:
            boolean r10 = r5.hasNext()
            if (r10 == 0) goto L1fc
            int r10 = r7 + 1
            java.lang.Object r11 = r5.next()
            uj.d0 r11 = (p426uj.d0) r11
            if (r7 <= 0) goto L1c3
            r1.append(r15)
        L1c3:
            fj.v r7 = r4.f58227U
            vi.l<java.lang.Object>[] r14 = p130fj.w.f58206Y
            r16 = 45
            r14 = r14[r16]
            java.lang.Object r7 = r7.c(r4, r14)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L1e3
            uj.z r7 = r11.getType()
            kotlin.jvm.internal.l.f(r7, r9)
            dj.f r7 = Bi.i.c(r7)
            goto L1e4
        L1e3:
            r7 = 0
        L1e4:
            r14 = 0
            if (r7 == 0) goto L1f3
            java.lang.String r7 = r0.P(r7, r14)
            r1.append(r7)
            java.lang.String r7 = ": "
            r1.append(r7)
        L1f3:
            java.lang.String r7 = r0.e0(r11)
            r1.append(r7)
            r7 = r10
            goto L1b0
        L1fc:
            r1.append(r6)
            fj.C r4 = r0.s()
            int[] r5 = fj.q.b.f58201a
            int r4 = r4.ordinal()
            r4 = r5[r4]
            if (r4 == r8) goto L219
            r5 = 2
            if (r4 != r5) goto L213
            java.lang.String r4 = "&rarr;"
            goto L21f
        L213:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L219:
            java.lang.String r4 = "->"
            java.lang.String r4 = r0.o(r4)
        L21f:
            r1.append(r4)
            java.lang.String r4 = " "
            r1.append(r4)
            Bi.i.h(r2)
            java.util.List r2 = r2.y()
            java.lang.Object r2 = p042bi.v.l0(r2)
            uj.d0 r2 = (p426uj.d0) r2
            uj.z r2 = r2.getType()
            kotlin.jvm.internal.l.f(r2, r9)
            r0.R(r1, r2)
            if (r13 == 0) goto L243
            r1.append(r3)
        L243:
            if (r12 == 0) goto L24a
            java.lang.String r0 = "?"
            r1.append(r0)
        L24a:
            return
        L24b:
            r0.D(r1, r2)
            return
        L24f:
            r1.append(r5)
            return
        L253:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }

    public final void T(Ei.InterfaceC1069b r5, java.lang.StringBuilder r6) {
            r4 = this;
            java.util.Set r0 = r4.q()
            fj.r r1 = p130fj.r.OVERRIDE
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto Ld
            goto L4c
        Ld:
            java.util.Collection r0 = r5.k()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L4c
            fj.w r0 = r4.f58197d
            fj.v r1 = r0.f58208B
            vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
            r3 = 26
            r2 = r2[r3]
            java.lang.Object r0 = r1.c(r0, r2)
            fj.z r0 = (p130fj.z) r0
            fj.z r1 = p130fj.z.RENDER_OPEN
            if (r0 == r1) goto L4c
            r0 = 1
            java.lang.String r1 = "override"
            r4.O(r6, r0, r1)
            boolean r4 = r4.u()
            if (r4 == 0) goto L4c
            java.lang.String r4 = "/*"
            r6.append(r4)
            java.util.Collection r4 = r5.k()
            int r4 = r4.size()
            r6.append(r4)
            java.lang.String r4 = "*/ "
            r6.append(r4)
        L4c:
            return
    }

    public final void U(java.lang.StringBuilder r3, Ei.S r4) {
            r2 = this;
            java.lang.Object r0 = r4.f3422d
            Ei.S r0 = (Ei.S) r0
            java.lang.Object r1 = r4.f3420b
            Ei.i r1 = (Ei.InterfaceC1076i) r1
            if (r0 == 0) goto L24
            r2.U(r3, r0)
            r0 = 46
            r3.append(r0)
            dj.f r0 = r1.getName()
            java.lang.String r1 = "getName(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 0
            java.lang.String r0 = r2.P(r0, r1)
            r3.append(r0)
            goto L34
        L24:
            uj.Y r0 = r1.i()
            java.lang.String r1 = "getTypeConstructor(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r0 = r2.a0(r0)
            r3.append(r0)
        L34:
            java.lang.Object r4 = r4.f3421c
            java.util.List r4 = (java.util.List) r4
            java.lang.String r2 = r2.Z(r4)
            r3.append(r2)
            return
    }

    public final void V(Ei.InterfaceC1069b r2, java.lang.StringBuilder r3) {
            r1 = this;
            Ei.X r2 = r2.O()
            if (r2 == 0) goto L20
            Fi.d r0 = Fi.d.RECEIVER
            r1.y(r3, r2, r0)
            uj.z r2 = r2.getType()
            java.lang.String r0 = "getType(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r1 = r1.G(r2)
            r3.append(r1)
            java.lang.String r1 = "."
            r3.append(r1)
        L20:
            return
    }

    public final void W(Ei.InterfaceC1069b r5, java.lang.StringBuilder r6) {
            r4 = this;
            fj.w r0 = r4.f58197d
            fj.v r1 = r0.f58212F
            vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
            r3 = 30
            r2 = r2[r3]
            java.lang.Object r0 = r1.c(r0, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L17
            goto L32
        L17:
            Ei.X r5 = r5.O()
            if (r5 == 0) goto L32
            java.lang.String r0 = " on "
            r6.append(r0)
            uj.z r5 = r5.getType()
            java.lang.String r0 = "getType(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            java.lang.String r4 = r4.Y(r5)
            r6.append(r4)
        L32:
            return
    }

    public final java.lang.String Y(p426uj.AbstractC6333z r6) {
            r5 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            fj.w r1 = r5.f58197d
            fj.v r2 = r1.f58253y
            vi.l<java.lang.Object>[] r3 = p130fj.w.f58206Y
            r4 = 23
            r3 = r3[r4]
            java.lang.Object r1 = r2.c(r1, r3)
            oi.l r1 = (p308oi.l) r1
            java.lang.Object r6 = r1.invoke(r6)
            uj.z r6 = (p426uj.AbstractC6333z) r6
            r5.R(r0, r6)
            java.lang.String r5 = r0.toString()
            return r5
    }

    public final java.lang.String Z(java.util.List<? extends p426uj.d0> r8) {
            r7 = this;
            java.lang.String r0 = "typeArguments"
            kotlin.jvm.internal.l.g(r8, r0)
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto Le
            java.lang.String r7 = ""
            return r7
        Le:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r0 = "<"
            java.lang.String r0 = r7.o(r0)
            r1.append(r0)
            r0 = r8
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            Vi.u r5 = new Vi.u
            r8 = 1
            r5.<init>(r7, r8)
            java.lang.String r2 = ", "
            r6 = 60
            r3 = 0
            r4 = 0
            p042bi.v.h0(r0, r1, r2, r3, r4, r5, r6)
            java.lang.String r8 = ">"
            java.lang.String r7 = r7.o(r8)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            return r7
    }

    @Override // p130fj.s
    public final void a() {
            r0 = this;
            fj.w r0 = r0.f58197d
            r0.a()
            return
    }

    public final java.lang.String a0(p426uj.Y r3) {
            r2 = this;
            java.lang.String r0 = "typeConstructor"
            kotlin.jvm.internal.l.g(r3, r0)
            Ei.h r0 = r3.d()
            boolean r1 = r0 instanceof Ei.g0
            if (r1 != 0) goto L46
            boolean r1 = r0 instanceof Ei.InterfaceC1072e
            if (r1 != 0) goto L46
            boolean r1 = r0 instanceof Ei.f0
            if (r1 == 0) goto L16
            goto L46
        L16:
            if (r0 != 0) goto L2a
            boolean r2 = r3 instanceof p426uj.C6332y
            if (r2 == 0) goto L25
            uj.y r3 = (p426uj.C6332y) r3
            fj.o r2 = p130fj.o.f58194a
            java.lang.String r2 = r3.g(r2)
            return r2
        L25:
            java.lang.String r2 = r3.toString()
            return r2
        L2a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected classifier: "
            r3.<init>(r1)
            java.lang.Class r0 = r0.getClass()
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L46:
            java.lang.String r3 = "klass"
            kotlin.jvm.internal.l.g(r0, r3)
            boolean r3 = wj.l.f(r0)
            if (r3 == 0) goto L5a
            uj.Y r2 = r0.i()
            java.lang.String r2 = r2.toString()
            return r2
        L5a:
            fj.b r3 = r2.p()
            java.lang.String r2 = r3.a(r0, r2)
            return r2
    }

    @Override // p130fj.s
    public final void b() {
            r0 = this;
            fj.w r0 = r0.f58197d
            r0.b()
            return
    }

    public final void b0(Ei.g0 r8, java.lang.StringBuilder r9, boolean r10) {
            r7 = this;
            if (r10 == 0) goto Lb
            java.lang.String r0 = "<"
            java.lang.String r0 = r7.o(r0)
            r9.append(r0)
        Lb:
            boolean r0 = r7.u()
            if (r0 == 0) goto L22
            java.lang.String r0 = "/*"
            r9.append(r0)
            int r0 = r8.getIndex()
            r9.append(r0)
            java.lang.String r0 = "*/ "
            r9.append(r0)
        L22:
            boolean r0 = r8.x()
            java.lang.String r1 = "reified"
            r7.O(r9, r0, r1)
            uj.p0 r0 = r8.B()
            java.lang.String r0 = r0.getLabel()
            int r1 = r0.length()
            r2 = 0
            r3 = 1
            if (r1 <= 0) goto L3d
            r1 = r3
            goto L3e
        L3d:
            r1 = r2
        L3e:
            r7.O(r9, r1, r0)
            r0 = 0
            r7.y(r9, r8, r0)
            r7.Q(r8, r9, r10)
            java.util.List r1 = r8.getUpperBounds()
            int r1 = r1.size()
            r4 = 141(0x8d, float:1.98E-43)
            java.lang.String r5 = " : "
            if (r1 <= r3) goto L58
            if (r10 == 0) goto L5a
        L58:
            if (r1 != r3) goto L86
        L5a:
            java.util.List r8 = r8.getUpperBounds()
            java.util.Iterator r8 = r8.iterator()
            java.lang.Object r8 = r8.next()
            uj.z r8 = (p426uj.AbstractC6333z) r8
            if (r8 == 0) goto L82
            boolean r0 = Bi.m.y(r8)
            if (r0 == 0) goto L77
            boolean r0 = r8.I0()
            if (r0 == 0) goto L77
            goto Lc3
        L77:
            r9.append(r5)
            java.lang.String r8 = r7.Y(r8)
            r9.append(r8)
            goto Lc3
        L82:
            Bi.m.a(r4)
            throw r0
        L86:
            if (r10 == 0) goto Lc3
            java.util.List r8 = r8.getUpperBounds()
            java.util.Iterator r8 = r8.iterator()
        L90:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto Lc3
            java.lang.Object r1 = r8.next()
            uj.z r1 = (p426uj.AbstractC6333z) r1
            if (r1 == 0) goto Lbf
            boolean r6 = Bi.m.y(r1)
            if (r6 == 0) goto Lab
            boolean r6 = r1.I0()
            if (r6 == 0) goto Lab
            goto L90
        Lab:
            if (r3 == 0) goto Lb1
            r9.append(r5)
            goto Lb6
        Lb1:
            java.lang.String r3 = " & "
            r9.append(r3)
        Lb6:
            java.lang.String r1 = r7.Y(r1)
            r9.append(r1)
            r3 = r2
            goto L90
        Lbf:
            Bi.m.a(r4)
            throw r0
        Lc3:
            if (r10 == 0) goto Lce
            java.lang.String r8 = ">"
            java.lang.String r7 = r7.o(r8)
            r9.append(r7)
        Lce:
            return
    }

    @Override // p130fj.s
    public final void c() {
            r0 = this;
            fj.w r0 = r0.f58197d
            r0.c()
            return
    }

    public final void c0(java.lang.StringBuilder r3, java.util.List<? extends Ei.g0> r4) {
            r2 = this;
            java.util.Iterator r4 = r4.iterator()
        L4:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L20
            java.lang.Object r0 = r4.next()
            Ei.g0 r0 = (Ei.g0) r0
            r1 = 0
            r2.b0(r0, r3, r1)
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4
            java.lang.String r0 = ", "
            r3.append(r0)
            goto L4
        L20:
            return
    }

    @Override // p130fj.s
    public final void d(p130fj.C r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            fj.w r1 = r1.f58197d
            r1.d(r2)
            return
    }

    public final void d0(java.util.List<? extends Ei.g0> r5, java.lang.StringBuilder r6, boolean r7) {
            r4 = this;
            fj.w r0 = r4.f58197d
            fj.v r1 = r0.w
            vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
            r3 = 21
            r2 = r2[r3]
            java.lang.Object r0 = r1.c(r0, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L17
            goto L3c
        L17:
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L3c
            java.lang.String r0 = "<"
            java.lang.String r0 = r4.o(r0)
            r6.append(r0)
            r4.c0(r6, r5)
            java.lang.String r5 = ">"
            java.lang.String r4 = r4.o(r5)
            r6.append(r4)
            if (r7 == 0) goto L3c
            java.lang.String r4 = " "
            r6.append(r4)
        L3c:
            return
    }

    @Override // p130fj.s
    public final void e(p130fj.InterfaceC4953b r1) {
            r0 = this;
            fj.w r0 = r0.f58197d
            r0.e(r1)
            return
    }

    public final java.lang.String e0(p426uj.d0 r9) {
            r8 = this;
            java.lang.String r0 = "typeProjection"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.util.List r9 = Bd.c.l(r9)
            r1 = r9
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            Vi.u r6 = new Vi.u
            r9 = 1
            r6.<init>(r8, r9)
            java.lang.String r3 = ", "
            r7 = 60
            r4 = 0
            r5 = 0
            p042bi.v.h0(r1, r2, r3, r4, r5, r6, r7)
            java.lang.String r8 = r2.toString()
            return r8
    }

    @Override // p130fj.s
    public final void f() {
            r0 = this;
            fj.w r0 = r0.f58197d
            r0.f()
            return
    }

    public final void f0(Ei.o0 r1, java.lang.StringBuilder r2, boolean r3) {
            r0 = this;
            if (r3 != 0) goto L8
            boolean r3 = r1 instanceof Ei.n0
            if (r3 != 0) goto L7
            goto L8
        L7:
            return
        L8:
            boolean r1 = r1.N()
            if (r1 == 0) goto L11
            java.lang.String r1 = "var"
            goto L13
        L11:
            java.lang.String r1 = "val"
        L13:
            java.lang.String r0 = r0.J(r1)
            r2.append(r0)
            java.lang.String r0 = " "
            r2.append(r0)
            return
    }

    @Override // p130fj.s
    public final void g(p130fj.A r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            fj.w r1 = r1.f58197d
            r1.g(r2)
            return
    }

    public final void g0(Ei.n0 r11, boolean r12, java.lang.StringBuilder r13, boolean r14) {
            r10 = this;
            if (r14 == 0) goto L10
            java.lang.String r0 = "value-parameter"
            java.lang.String r0 = r10.J(r0)
            r13.append(r0)
            java.lang.String r0 = " "
            r13.append(r0)
        L10:
            boolean r0 = r10.u()
            if (r0 == 0) goto L27
            java.lang.String r0 = "/*"
            r13.append(r0)
            int r0 = r11.getIndex()
            r13.append(r0)
            java.lang.String r0 = "*/ "
            r13.append(r0)
        L27:
            r0 = 0
            r10.y(r13, r11, r0)
            boolean r1 = r11.p0()
            java.lang.String r2 = "crossinline"
            r10.O(r13, r1, r2)
            boolean r1 = r11.m0()
            java.lang.String r2 = "noinline"
            r10.O(r13, r1, r2)
            fj.w r1 = r10.f58197d
            fj.v r2 = r1.f58247r
            vi.l<java.lang.Object>[] r3 = p130fj.w.f58206Y
            r4 = 16
            r4 = r3[r4]
            java.lang.Object r2 = r2.c(r1, r4)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L6a
            Ei.a r2 = r11.d()
            boolean r6 = r2 instanceof Ei.InterfaceC1071d
            if (r6 == 0) goto L60
            r0 = r2
            Ei.d r0 = (Ei.InterfaceC1071d) r0
        L60:
            if (r0 == 0) goto L6a
            boolean r0 = r0.a0()
            if (r0 != r5) goto L6a
            r0 = r5
            goto L6b
        L6a:
            r0 = r4
        L6b:
            if (r0 == 0) goto L82
            r2 = 17
            r2 = r3[r2]
            fj.v r6 = r1.f58248s
            java.lang.Object r2 = r6.c(r1, r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.lang.String r6 = "actual"
            r10.O(r13, r2, r6)
        L82:
            uj.z r2 = r11.getType()
            java.lang.String r6 = "getType(...)"
            kotlin.jvm.internal.l.f(r2, r6)
            uj.z r6 = r11.t0()
            if (r6 != 0) goto L93
            r7 = r2
            goto L94
        L93:
            r7 = r6
        L94:
            if (r6 == 0) goto L98
            r8 = r5
            goto L99
        L98:
            r8 = r4
        L99:
            java.lang.String r9 = "vararg"
            r10.O(r13, r8, r9)
            if (r0 != 0) goto La8
            if (r14 == 0) goto Lab
            boolean r8 = r10.r()
            if (r8 != 0) goto Lab
        La8:
            r10.f0(r11, r13, r0)
        Lab:
            if (r12 == 0) goto Lb5
            r10.Q(r11, r13, r14)
            java.lang.String r12 = ": "
            r13.append(r12)
        Lb5:
            java.lang.String r12 = r10.Y(r7)
            r13.append(r12)
            r10.I(r11, r13)
            boolean r12 = r10.u()
            if (r12 == 0) goto Ld8
            if (r6 == 0) goto Ld8
            java.lang.String r12 = " /*"
            r13.append(r12)
            java.lang.String r10 = r10.Y(r2)
            r13.append(r10)
            java.lang.String r10 = "*/"
            r13.append(r10)
        Ld8:
            fj.v r10 = r1.f58254z
            r12 = 24
            r14 = r3[r12]
            java.lang.Object r10 = r10.c(r1, r14)
            oi.l r10 = (p308oi.l) r10
            if (r10 == 0) goto Lf8
            boolean r10 = r1.n()
            if (r10 == 0) goto Lf1
            boolean r10 = r11.z0()
            goto Lf5
        Lf1:
            boolean r10 = p232kj.d.a(r11)
        Lf5:
            if (r10 == 0) goto Lf8
            r4 = r5
        Lf8:
            if (r4 == 0) goto L11e
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r14 = " = "
            r10.<init>(r14)
            fj.v r14 = r1.f58254z
            r12 = r3[r12]
            java.lang.Object r12 = r14.c(r1, r12)
            oi.l r12 = (p308oi.l) r12
            kotlin.jvm.internal.l.d(r12)
            java.lang.Object r11 = r12.invoke(r11)
            java.lang.String r11 = (java.lang.String) r11
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r13.append(r10)
        L11e:
            return
    }

    @Override // p130fj.s
    public final java.util.Set<p087dj.c> h() {
            r0 = this;
            fj.w r0 = r0.f58197d
            java.util.Set r0 = r0.h()
            return r0
    }

    public final void h0(java.util.Collection<? extends Ei.n0> r7, boolean r8, java.lang.StringBuilder r9) {
            r6 = this;
            fj.w r0 = r6.f58197d
            fj.v r1 = r0.f58211E
            vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
            r3 = 29
            r2 = r2[r3]
            java.lang.Object r0 = r1.c(r0, r2)
            fj.A r0 = (p130fj.A) r0
            int[] r1 = fj.q.b.f58202b
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L2c
            r3 = 2
            if (r0 == r3) goto L2a
            r8 = 3
            if (r0 != r8) goto L24
        L22:
            r1 = r2
            goto L2c
        L24:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L2a:
            if (r8 != 0) goto L22
        L2c:
            int r8 = r7.size()
            fj.n$b r0 = r6.t()
            r0.a(r9)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
            r0 = r2
        L3e:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L5f
            int r3 = r0 + 1
            java.lang.Object r4 = r7.next()
            Ei.n0 r4 = (Ei.n0) r4
            fj.n$b r5 = r6.t()
            r5.c(r4, r9)
            r6.g0(r4, r1, r9, r2)
            fj.n$b r5 = r6.t()
            r5.b(r4, r0, r8, r9)
            r0 = r3
            goto L3e
        L5f:
            fj.n$b r6 = r6.t()
            r6.d(r9)
            return
    }

    @Override // p130fj.s
    public final void i() {
            r0 = this;
            fj.w r0 = r0.f58197d
            r0.i()
            return
    }

    public final boolean i0(Ei.r r5, java.lang.StringBuilder r6) {
            r4 = this;
            java.util.Set r0 = r4.q()
            fj.r r1 = p130fj.r.VISIBILITY
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto Ld
            goto L41
        Ld:
            fj.w r0 = r4.f58197d
            fj.v r1 = r0.f58243n
            vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
            r3 = 12
            r3 = r2[r3]
            java.lang.Object r1 = r1.c(r0, r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L27
            Ei.r r5 = r5.d()
        L27:
            r1 = 13
            r1 = r2[r1]
            fj.v r2 = r0.f58244o
            java.lang.Object r0 = r2.c(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L43
            Ei.q$h r0 = Ei.C1084q.l
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L43
        L41:
            r4 = 0
            return r4
        L43:
            java.lang.String r5 = r5.b()
            java.lang.String r4 = r4.J(r5)
            r6.append(r4)
            java.lang.String r4 = " "
            r6.append(r4)
            r4 = 1
            return r4
    }

    @Override // p130fj.s
    public final void j() {
            r0 = this;
            fj.w r0 = r0.f58197d
            r0.j()
            return
    }

    public final void j0(java.lang.StringBuilder r9, java.util.List r10) {
            r8 = this;
            fj.w r0 = r8.f58197d
            fj.v r1 = r0.w
            vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
            r3 = 21
            r2 = r2[r3]
            java.lang.Object r0 = r1.c(r0, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L18
            goto L9e
        L18:
            java.util.ArrayList r1 = new java.util.ArrayList
            r0 = 0
            r1.<init>(r0)
            java.util.Iterator r10 = r10.iterator()
        L22:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L7c
            java.lang.Object r2 = r10.next()
            Ei.g0 r2 = (Ei.g0) r2
            java.util.List r3 = r2.getUpperBounds()
            java.lang.String r4 = "getUpperBounds(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r4 = 1
            java.util.List r3 = p042bi.v.V(r3, r4)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L44:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L22
            java.lang.Object r4 = r3.next()
            uj.z r4 = (p426uj.AbstractC6333z) r4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            dj.f r6 = r2.getName()
            java.lang.String r7 = "getName(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            java.lang.String r6 = r8.P(r6, r0)
            r5.append(r6)
            java.lang.String r6 = " : "
            r5.append(r6)
            kotlin.jvm.internal.l.d(r4)
            java.lang.String r4 = r8.Y(r4)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r1.add(r4)
            goto L44
        L7c:
            boolean r10 = r1.isEmpty()
            if (r10 != 0) goto L9e
            java.lang.String r10 = " "
            r9.append(r10)
            java.lang.String r0 = "where"
            java.lang.String r8 = r8.J(r0)
            r9.append(r8)
            r9.append(r10)
            r5 = 0
            r6 = 0
            java.lang.String r3 = ", "
            r4 = 0
            r7 = 124(0x7c, float:1.74E-43)
            r2 = r9
            p042bi.v.h0(r1, r2, r3, r4, r5, r6, r7)
        L9e:
            return
    }

    @Override // p130fj.s
    public final void k(java.util.Set<? extends p130fj.r> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            fj.w r1 = r1.f58197d
            r1.k(r2)
            return
    }

    @Override // p130fj.s
    public final void l(java.util.LinkedHashSet r1) {
            r0 = this;
            fj.w r0 = r0.f58197d
            r0.l(r1)
            return
    }

    @Override // p130fj.s
    public final void m() {
            r0 = this;
            fj.w r0 = r0.f58197d
            r0.m()
            return
    }

    public final java.lang.String o(java.lang.String r1) {
            r0 = this;
            fj.C r0 = r0.s()
            java.lang.String r0 = r0.a(r1)
            return r0
    }

    public final p130fj.InterfaceC4953b p() {
            r3 = this;
            fj.w r3 = r3.f58197d
            fj.v r0 = r3.f58232b
            vi.l<java.lang.Object>[] r1 = p130fj.w.f58206Y
            r2 = 0
            r1 = r1[r2]
            java.lang.Object r3 = r0.c(r3, r1)
            fj.b r3 = (p130fj.InterfaceC4953b) r3
            return r3
    }

    public final java.util.Set<p130fj.r> q() {
            r3 = this;
            fj.w r3 = r3.f58197d
            fj.v r0 = r3.f58235e
            vi.l<java.lang.Object>[] r1 = p130fj.w.f58206Y
            r2 = 3
            r1 = r1[r2]
            java.lang.Object r3 = r0.c(r3, r1)
            java.util.Set r3 = (java.util.Set) r3
            return r3
    }

    public final boolean r() {
            r3 = this;
            fj.w r3 = r3.f58197d
            fj.v r0 = r3.f58236f
            vi.l<java.lang.Object>[] r1 = p130fj.w.f58206Y
            r2 = 4
            r1 = r1[r2]
            java.lang.Object r3 = r0.c(r3, r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
    }

    public final p130fj.C s() {
            r3 = this;
            fj.w r3 = r3.f58197d
            fj.v r0 = r3.f58210D
            vi.l<java.lang.Object>[] r1 = p130fj.w.f58206Y
            r2 = 28
            r1 = r1[r2]
            java.lang.Object r3 = r0.c(r3, r1)
            fj.C r3 = (p130fj.C) r3
            return r3
    }

    public final fj.n.b t() {
            r3 = this;
            fj.w r3 = r3.f58197d
            fj.v r0 = r3.f58209C
            vi.l<java.lang.Object>[] r1 = p130fj.w.f58206Y
            r2 = 27
            r1 = r1[r2]
            java.lang.Object r3 = r0.c(r3, r1)
            fj.n$b r3 = (fj.n.b) r3
            return r3
    }

    public final boolean u() {
            r3 = this;
            fj.w r3 = r3.f58197d
            fj.v r0 = r3.f58240j
            vi.l<java.lang.Object>[] r1 = p130fj.w.f58206Y
            r2 = 8
            r1 = r1[r2]
            java.lang.Object r3 = r0.c(r3, r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
    }

    public final java.lang.String w(Ei.InterfaceC1078k r9) {
            r8 = this;
            java.lang.String r0 = "declarationDescriptor"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            fj.q$a r1 = new fj.q$a
            r1.<init>(r8)
            r9.D0(r1, r0)
            fj.w r1 = r8.f58197d
            fj.v r2 = r1.f58233c
            vi.l<java.lang.Object>[] r3 = p130fj.w.f58206Y
            r4 = 1
            r5 = r3[r4]
            java.lang.Object r2 = r2.c(r1, r5)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L9b
            boolean r2 = r9 instanceof Ei.I
            if (r2 != 0) goto L9b
            boolean r2 = r9 instanceof Ei.P
            if (r2 == 0) goto L30
            goto L9b
        L30:
            Ei.k r2 = r9.d()
            if (r2 == 0) goto L9b
            boolean r5 = r2 instanceof Ei.D
            if (r5 != 0) goto L9b
            java.lang.String r5 = " "
            r0.append(r5)
            fj.C r6 = r8.s()
            int[] r7 = fj.q.b.f58201a
            int r6 = r6.ordinal()
            r6 = r7[r6]
            r7 = 2
            if (r6 == r4) goto L59
            if (r6 != r7) goto L53
            java.lang.String r4 = "<i>defined in</i>"
            goto L5b
        L53:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        L59:
            java.lang.String r4 = "defined in"
        L5b:
            r0.append(r4)
            r0.append(r5)
            dj.d r4 = p151gj.h.g(r2)
            java.lang.String r5 = "getFqName(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            boolean r5 = r4.c()
            if (r5 == 0) goto L73
            java.lang.String r8 = "root package"
            goto L77
        L73:
            java.lang.String r8 = r8.H(r4)
        L77:
            r0.append(r8)
            fj.v r8 = r1.f58234d
            r3 = r3[r7]
            java.lang.Object r8 = r8.c(r1, r3)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L9b
            boolean r8 = r2 instanceof Ei.I
            if (r8 == 0) goto L9b
            boolean r8 = r9 instanceof Ei.InterfaceC1081n
            if (r8 == 0) goto L9b
            Ei.n r9 = (Ei.InterfaceC1081n) r9
            Ei.b0 r8 = r9.h()
            r8.getClass()
        L9b:
            java.lang.String r8 = r0.toString()
            return r8
    }

    public final java.lang.String x(Fi.b r12, Fi.d r13) {
            r11 = this;
            java.lang.String r0 = "annotation"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r0 = 64
            r2.append(r0)
            if (r13 == 0) goto L29
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r13 = r13.a()
            r0.append(r13)
            r13 = 58
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            r2.append(r13)
        L29:
            uj.z r13 = r12.getType()
            java.lang.String r0 = r11.Y(r13)
            r2.append(r0)
            fj.w r0 = r11.f58197d
            r0.getClass()
            vi.l<java.lang.Object>[] r1 = p130fj.w.f58206Y
            r3 = 38
            r4 = r1[r3]
            fj.v r5 = r0.f58220N
            java.lang.Object r4 = r5.c(r0, r4)
            fj.a r4 = (p130fj.EnumC4952a) r4
            boolean r4 = r4.a()
            if (r4 == 0) goto L19b
            java.util.Map r4 = r12.a()
            r6 = 33
            r1 = r1[r6]
            fj.v r6 = r0.f58215I
            java.lang.Object r1 = r6.c(r0, r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r6 = 0
            if (r1 == 0) goto L69
            Ei.e r12 = p232kj.d.d(r12)
            goto L6a
        L69:
            r12 = r6
        L6a:
            r1 = 10
            if (r12 == 0) goto Lbe
            Ei.d r12 = r12.F()
            if (r12 == 0) goto Lbe
            java.util.List r12 = r12.g()
            if (r12 == 0) goto Lbe
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r12 = r12.iterator()
        L85:
            boolean r7 = r12.hasNext()
            if (r7 == 0) goto L9c
            java.lang.Object r7 = r12.next()
            r8 = r7
            Ei.n0 r8 = (Ei.n0) r8
            boolean r8 = r8.z0()
            if (r8 == 0) goto L85
            r6.add(r7)
            goto L85
        L9c:
            java.util.ArrayList r12 = new java.util.ArrayList
            int r7 = p042bi.p.A(r6, r1)
            r12.<init>(r7)
            java.util.Iterator r6 = r6.iterator()
        La9:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto Lbd
            java.lang.Object r7 = r6.next()
            Ei.n0 r7 = (Ei.n0) r7
            dj.f r7 = r7.getName()
            r12.add(r7)
            goto La9
        Lbd:
            r6 = r12
        Lbe:
            if (r6 != 0) goto Lc2
            bi.x r6 = p042bi.x.f36258a
        Lc2:
            r12 = r6
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r12 = r12.iterator()
        Lce:
            boolean r8 = r12.hasNext()
            if (r8 == 0) goto Le5
            java.lang.Object r8 = r12.next()
            r9 = r8
            dj.f r9 = (p087dj.f) r9
            boolean r9 = r4.containsKey(r9)
            if (r9 != 0) goto Lce
            r7.add(r8)
            goto Lce
        Le5:
            java.util.ArrayList r12 = new java.util.ArrayList
            int r8 = p042bi.p.A(r7, r1)
            r12.<init>(r8)
            java.util.Iterator r7 = r7.iterator()
        Lf2:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L117
            java.lang.Object r8 = r7.next()
            dj.f r8 = (p087dj.f) r8
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r8 = r8.e()
            r9.append(r8)
            java.lang.String r8 = " = ..."
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r12.add(r8)
            goto Lf2
        L117:
            java.util.Set r4 = r4.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r7 = new java.util.ArrayList
            int r1 = p042bi.p.A(r4, r1)
            r7.<init>(r1)
            java.util.Iterator r1 = r4.iterator()
        L12a:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L16b
            java.lang.Object r4 = r1.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r8 = r4.getKey()
            dj.f r8 = (p087dj.f) r8
            java.lang.Object r4 = r4.getValue()
            ij.g r4 = (p190ij.g) r4
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = r8.e()
            r9.append(r10)
            java.lang.String r10 = " = "
            r9.append(r10)
            boolean r8 = r6.contains(r8)
            if (r8 != 0) goto L15e
            java.lang.String r4 = r11.B(r4)
            goto L160
        L15e:
            java.lang.String r4 = "..."
        L160:
            r9.append(r4)
            java.lang.String r4 = r9.toString()
            r7.add(r4)
            goto L12a
        L16b:
            java.util.ArrayList r12 = p042bi.v.u0(r7, r12)
            java.util.List r12 = p042bi.v.D0(r12)
            vi.l<java.lang.Object>[] r1 = p130fj.w.f58206Y
            r1 = r1[r3]
            java.lang.Object r0 = r5.c(r0, r1)
            fj.a r0 = (p130fj.EnumC4952a) r0
            boolean r0 = r0.e()
            if (r0 != 0) goto L18c
            r0 = r12
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L19b
        L18c:
            r1 = r12
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.lang.String r5 = ")"
            r6 = 0
            java.lang.String r3 = ", "
            java.lang.String r4 = "("
            r7 = 112(0x70, float:1.57E-43)
            p042bi.v.h0(r1, r2, r3, r4, r5, r6, r7)
        L19b:
            boolean r11 = r11.u()
            if (r11 == 0) goto L1b8
            boolean r11 = p133g1.c.l(r13)
            if (r11 != 0) goto L1b3
            uj.Y r11 = r13.n0()
            Ei.h r11 = r11.d()
            boolean r11 = r11 instanceof Ei.H.b
            if (r11 == 0) goto L1b8
        L1b3:
            java.lang.String r11 = " /* annotation class not found */"
            r2.append(r11)
        L1b8:
            java.lang.String r11 = r2.toString()
            return r11
    }

    public final void y(java.lang.StringBuilder r7, Fi.a r8, Fi.d r9) {
            r6 = this;
            java.util.Set r0 = r6.q()
            fj.r r1 = p130fj.r.ANNOTATIONS
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto Le
            goto L97
        Le:
            boolean r0 = r8 instanceof p426uj.AbstractC6333z
            fj.w r1 = r6.f58197d
            if (r0 == 0) goto L19
            java.util.Set r0 = r1.h()
            goto L27
        L19:
            fj.v r0 = r1.f58217K
            vi.l<java.lang.Object>[] r2 = p130fj.w.f58206Y
            r3 = 35
            r2 = r2[r3]
            java.lang.Object r0 = r0.c(r1, r2)
            java.util.Set r0 = (java.util.Set) r0
        L27:
            fj.v r2 = r1.f58219M
            vi.l<java.lang.Object>[] r3 = p130fj.w.f58206Y
            r4 = 37
            r3 = r3[r4]
            java.lang.Object r2 = r2.c(r1, r3)
            oi.l r2 = (p308oi.l) r2
            Fi.g r8 = r8.getAnnotations()
            java.util.Iterator r8 = r8.iterator()
        L3d:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L97
            java.lang.Object r3 = r8.next()
            Fi.b r3 = (Fi.b) r3
            r4 = r0
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            dj.c r5 = r3.c()
            boolean r4 = p042bi.v.T(r4, r5)
            if (r4 != 0) goto L3d
            dj.c r4 = r3.c()
            dj.c r5 = Bi.s.a.f1539r
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L3d
            if (r2 == 0) goto L70
            java.lang.Object r4 = r2.invoke(r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L3d
        L70:
            java.lang.String r3 = r6.x(r3, r9)
            r7.append(r3)
            vi.l<java.lang.Object>[] r3 = p130fj.w.f58206Y
            r4 = 34
            r3 = r3[r4]
            fj.v r4 = r1.f58216J
            java.lang.Object r3 = r4.c(r1, r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L91
            r3 = 10
            r7.append(r3)
            goto L3d
        L91:
            java.lang.String r3 = " "
            r7.append(r3)
            goto L3d
        L97:
            return
    }
}
