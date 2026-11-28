package Hi;

/* JADX INFO: renamed from: Hi.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1226z extends Hi.AbstractC1217p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p426uj.C6318j f6541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Hi.C1226z.a f6542h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p408tj.i<java.util.Set<p087dj.f>> f6543j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Fi.g f6544k;

    /* JADX INFO: renamed from: Hi.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends p288nj.m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p408tj.g<p087dj.f, java.util.Collection<? extends Ei.a0>> f6545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p408tj.g<p087dj.f, java.util.Collection<? extends Ei.U>> f6546c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p408tj.i<java.util.Collection<Ei.InterfaceC1078k>> f6547d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Hi.C1226z f6548e;

        public a(Hi.C1226z r2, p408tj.c r3) {
                r1 = this;
                if (r3 == 0) goto L2a
                r1.f6548e = r2
                r1.<init>()
                Hi.v r2 = new Hi.v
                r2.<init>(r1)
                tj.c$k r2 = r3.e(r2)
                r1.f6545b = r2
                Hi.w r2 = new Hi.w
                r2.<init>(r1)
                tj.c$k r2 = r3.e(r2)
                r1.f6546c = r2
                Hi.x r2 = new Hi.x
                r2.<init>(r1)
                tj.c$h r0 = new tj.c$h
                r0.<init>(r3, r2)
                r1.f6547d = r0
                return
            L2a:
                r1 = 0
                h(r1)
                r1 = 0
                throw r1
        }

        public static /* synthetic */ void h(int r13) {
                r0 = 12
                r1 = 9
                r2 = 7
                r3 = 3
                if (r13 == r3) goto L14
                if (r13 == r2) goto L14
                if (r13 == r1) goto L14
                if (r13 == r0) goto L14
                switch(r13) {
                    case 15: goto L14;
                    case 16: goto L14;
                    case 17: goto L14;
                    case 18: goto L14;
                    case 19: goto L14;
                    default: goto L11;
                }
            L11:
                java.lang.String r4 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                goto L16
            L14:
                java.lang.String r4 = "@NotNull method %s.%s must not return null"
            L16:
                r5 = 2
                if (r13 == r3) goto L24
                if (r13 == r2) goto L24
                if (r13 == r1) goto L24
                if (r13 == r0) goto L24
                switch(r13) {
                    case 15: goto L24;
                    case 16: goto L24;
                    case 17: goto L24;
                    case 18: goto L24;
                    case 19: goto L24;
                    default: goto L22;
                }
            L22:
                r6 = r3
                goto L25
            L24:
                r6 = r5
            L25:
                java.lang.Object[] r6 = new java.lang.Object[r6]
                java.lang.String r7 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope"
                r8 = 0
                switch(r13) {
                    case 1: goto L4e;
                    case 2: goto L49;
                    case 3: goto L46;
                    case 4: goto L4e;
                    case 5: goto L4e;
                    case 6: goto L49;
                    case 7: goto L46;
                    case 8: goto L4e;
                    case 9: goto L46;
                    case 10: goto L4e;
                    case 11: goto L41;
                    case 12: goto L46;
                    case 13: goto L3c;
                    case 14: goto L37;
                    case 15: goto L46;
                    case 16: goto L46;
                    case 17: goto L46;
                    case 18: goto L46;
                    case 19: goto L46;
                    case 20: goto L32;
                    default: goto L2d;
                }
            L2d:
                java.lang.String r9 = "storageManager"
                r6[r8] = r9
                goto L52
            L32:
                java.lang.String r9 = "p"
                r6[r8] = r9
                goto L52
            L37:
                java.lang.String r9 = "nameFilter"
                r6[r8] = r9
                goto L52
            L3c:
                java.lang.String r9 = "kindFilter"
                r6[r8] = r9
                goto L52
            L41:
                java.lang.String r9 = "fromSupertypes"
                r6[r8] = r9
                goto L52
            L46:
                r6[r8] = r7
                goto L52
            L49:
                java.lang.String r9 = "location"
                r6[r8] = r9
                goto L52
            L4e:
                java.lang.String r9 = "name"
                r6[r8] = r9
            L52:
                java.lang.String r8 = "getContributedVariables"
                java.lang.String r9 = "getContributedFunctions"
                java.lang.String r10 = "resolveFakeOverrides"
                java.lang.String r11 = "getContributedDescriptors"
                r12 = 1
                if (r13 == r3) goto L8b
                if (r13 == r2) goto L88
                if (r13 == r1) goto L83
                if (r13 == r0) goto L80
                switch(r13) {
                    case 15: goto L7d;
                    case 16: goto L78;
                    case 17: goto L73;
                    case 18: goto L6e;
                    case 19: goto L69;
                    default: goto L66;
                }
            L66:
                r6[r12] = r7
                goto L8d
            L69:
                java.lang.String r7 = "getVariableNames"
                r6[r12] = r7
                goto L8d
            L6e:
                java.lang.String r7 = "getClassifierNames"
                r6[r12] = r7
                goto L8d
            L73:
                java.lang.String r7 = "getFunctionNames"
                r6[r12] = r7
                goto L8d
            L78:
                java.lang.String r7 = "computeAllDeclarations"
                r6[r12] = r7
                goto L8d
            L7d:
                r6[r12] = r11
                goto L8d
            L80:
                r6[r12] = r10
                goto L8d
            L83:
                java.lang.String r7 = "getSupertypeScope"
                r6[r12] = r7
                goto L8d
            L88:
                r6[r12] = r9
                goto L8d
            L8b:
                r6[r12] = r8
            L8d:
                switch(r13) {
                    case 1: goto Lad;
                    case 2: goto Lad;
                    case 3: goto Laf;
                    case 4: goto La8;
                    case 5: goto La5;
                    case 6: goto La5;
                    case 7: goto Laf;
                    case 8: goto La0;
                    case 9: goto Laf;
                    case 10: goto L9d;
                    case 11: goto L9d;
                    case 12: goto Laf;
                    case 13: goto L9a;
                    case 14: goto L9a;
                    case 15: goto Laf;
                    case 16: goto Laf;
                    case 17: goto Laf;
                    case 18: goto Laf;
                    case 19: goto Laf;
                    case 20: goto L95;
                    default: goto L90;
                }
            L90:
                java.lang.String r7 = "<init>"
                r6[r5] = r7
                goto Laf
            L95:
                java.lang.String r7 = "printScopeStructure"
                r6[r5] = r7
                goto Laf
            L9a:
                r6[r5] = r11
                goto Laf
            L9d:
                r6[r5] = r10
                goto Laf
            La0:
                java.lang.String r7 = "computeFunctions"
                r6[r5] = r7
                goto Laf
            La5:
                r6[r5] = r9
                goto Laf
            La8:
                java.lang.String r7 = "computeProperties"
                r6[r5] = r7
                goto Laf
            Lad:
                r6[r5] = r8
            Laf:
                java.lang.String r4 = java.lang.String.format(r4, r6)
                if (r13 == r3) goto Lc4
                if (r13 == r2) goto Lc4
                if (r13 == r1) goto Lc4
                if (r13 == r0) goto Lc4
                switch(r13) {
                    case 15: goto Lc4;
                    case 16: goto Lc4;
                    case 17: goto Lc4;
                    case 18: goto Lc4;
                    case 19: goto Lc4;
                    default: goto Lbe;
                }
            Lbe:
                java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
                r13.<init>(r4)
                goto Lc9
            Lc4:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                r13.<init>(r4)
            Lc9:
                throw r13
        }

        @Override // p288nj.m, p288nj.l
        public final java.util.Set<p087dj.f> a() {
                r0 = this;
                Hi.z r0 = r0.f6548e
                tj.i<java.util.Set<dj.f>> r0 = r0.f6543j
                java.lang.Object r0 = r0.invoke()
                java.util.Set r0 = (java.util.Set) r0
                if (r0 == 0) goto Ld
                return r0
            Ld:
                r0 = 17
                h(r0)
                r0 = 0
                throw r0
        }

        @Override // p288nj.m, p288nj.l
        public final java.util.Collection b(p087dj.f r2, Mi.c r3) {
                r1 = this;
                r0 = 0
                if (r2 == 0) goto L15
                if (r3 == 0) goto L10
                tj.g<dj.f, java.util.Collection<? extends Ei.U>> r1 = r1.f6546c
                tj.c$k r1 = (tj.c.k) r1
                java.lang.Object r1 = r1.invoke(r2)
                java.util.Collection r1 = (java.util.Collection) r1
                return r1
            L10:
                r1 = 2
                h(r1)
                throw r0
            L15:
                r1 = 1
                h(r1)
                throw r0
        }

        @Override // p288nj.m, p288nj.l
        public final java.util.Set<p087dj.f> c() {
                r0 = this;
                Hi.z r0 = r0.f6548e
                tj.i<java.util.Set<dj.f>> r0 = r0.f6543j
                java.lang.Object r0 = r0.invoke()
                java.util.Set r0 = (java.util.Set) r0
                if (r0 == 0) goto Ld
                return r0
            Ld:
                r0 = 19
                h(r0)
                r0 = 0
                throw r0
        }

        @Override // p288nj.m, p288nj.o
        public final java.util.Collection<Ei.InterfaceC1078k> d(p288nj.d r1, p308oi.l<? super p087dj.f, java.lang.Boolean> r2) {
                r0 = this;
                r2 = 0
                if (r1 == 0) goto L14
                tj.i<java.util.Collection<Ei.k>> r0 = r0.f6547d
                java.lang.Object r0 = r0.invoke()
                java.util.Collection r0 = (java.util.Collection) r0
                if (r0 == 0) goto Le
                return r0
            Le:
                r0 = 15
                h(r0)
                throw r2
            L14:
                r0 = 13
                h(r0)
                throw r2
        }

        @Override // p288nj.m, p288nj.l
        public final java.util.Set<p087dj.f> e() {
                r0 = this;
                java.util.Set r0 = java.util.Collections.EMPTY_SET
                if (r0 == 0) goto L5
                return r0
            L5:
                r0 = 18
                h(r0)
                r0 = 0
                throw r0
        }

        @Override // p288nj.m, p288nj.l
        public final java.util.Collection<? extends Ei.a0> f(p087dj.f r2, Mi.a r3) {
                r1 = this;
                r0 = 0
                if (r2 == 0) goto L15
                if (r3 == 0) goto L10
                tj.g<dj.f, java.util.Collection<? extends Ei.a0>> r1 = r1.f6545b
                tj.c$k r1 = (tj.c.k) r1
                java.lang.Object r1 = r1.invoke(r2)
                java.util.Collection r1 = (java.util.Collection) r1
                return r1
            L10:
                r1 = 6
                h(r1)
                throw r0
            L15:
                r1 = 5
                h(r1)
                throw r0
        }

        public final p288nj.l i() {
                r0 = this;
                Hi.z r0 = r0.f6548e
                uj.Y r0 = r0.i()
                uj.f r0 = (p426uj.AbstractC6314f) r0
                java.util.List r0 = r0.l()
                java.util.Collection r0 = (java.util.Collection) r0
                java.util.Iterator r0 = r0.iterator()
                java.lang.Object r0 = r0.next()
                uj.z r0 = (p426uj.AbstractC6333z) r0
                nj.l r0 = r0.l()
                if (r0 == 0) goto L1f
                return r0
            L1f:
                r0 = 9
                h(r0)
                r0 = 0
                throw r0
        }

        public final java.util.LinkedHashSet j(p087dj.f r8, java.util.Collection r9) {
                r7 = this;
                r0 = 0
                if (r8 == 0) goto L21
                if (r9 == 0) goto L1b
                java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
                r0.<init>()
                gj.l r1 = p151gj.l.f58877e
                java.util.Set r4 = java.util.Collections.EMPTY_SET
                Hi.y r6 = new Hi.y
                r6.<init>(r0)
                Hi.z r5 = r7.f6548e
                r2 = r8
                r3 = r9
                r1.h(r2, r3, r4, r5, r6)
                return r0
            L1b:
                r7 = 11
                h(r7)
                throw r0
            L21:
                r7 = 10
                h(r7)
                throw r0
        }
    }

    public C1226z(p408tj.c r2, Ei.InterfaceC1072e r3, p426uj.H r4, p087dj.f r5, p408tj.i r6, Fi.g r7, Ei.b0 r8) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L46
            if (r3 == 0) goto L41
            if (r4 == 0) goto L3b
            if (r5 == 0) goto L35
            if (r6 == 0) goto L2f
            if (r8 == 0) goto L29
            r1.<init>(r2, r3, r5, r8)
            r1.f6544k = r7
            uj.j r3 = new uj.j
            java.util.List r5 = java.util.Collections.EMPTY_LIST
            java.util.Set r4 = java.util.Collections.singleton(r4)
            r3.<init>(r1, r5, r4, r2)
            r1.f6541g = r3
            Hi.z$a r3 = new Hi.z$a
            r3.<init>(r1, r2)
            r1.f6542h = r3
            r1.f6543j = r6
            return
        L29:
            r1 = 12
            u(r1)
            throw r0
        L2f:
            r1 = 10
            u(r1)
            throw r0
        L35:
            r1 = 9
            u(r1)
            throw r0
        L3b:
            r1 = 8
            u(r1)
            throw r0
        L41:
            r1 = 7
            u(r1)
            throw r0
        L46:
            r1 = 6
            u(r1)
            throw r0
    }

    public static Hi.C1226z U(p408tj.c r9, Ei.InterfaceC1072e r10, p087dj.f r11, p408tj.i r12, Fi.g r13, Ei.b0 r14) {
            r0 = 0
            if (r9 == 0) goto L2f
            if (r10 == 0) goto L2a
            if (r11 == 0) goto L25
            if (r12 == 0) goto L20
            if (r14 == 0) goto L1b
            uj.H r4 = r10.m()
            Hi.z r1 = new Hi.z
            r2 = r9
            r3 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return r1
        L1b:
            r9 = 5
            u(r9)
            throw r0
        L20:
            r9 = 3
            u(r9)
            throw r0
        L25:
            r9 = 2
            u(r9)
            throw r0
        L2a:
            r9 = 1
            u(r9)
            throw r0
        L2f:
            r9 = 0
            u(r9)
            throw r0
    }

    public static /* synthetic */ void u(int r6) {
            switch(r6) {
                case 14: goto L6;
                case 15: goto L6;
                case 16: goto L6;
                case 17: goto L6;
                case 18: goto L6;
                case 19: goto L6;
                case 20: goto L6;
                case 21: goto L6;
                case 22: goto L6;
                case 23: goto L6;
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
                case 14: goto Le;
                case 15: goto Le;
                case 16: goto Le;
                case 17: goto Le;
                case 18: goto Le;
                case 19: goto Le;
                case 20: goto Le;
                case 21: goto Le;
                case 22: goto Le;
                case 23: goto Le;
                default: goto Lc;
            }
        Lc:
            r2 = 3
            goto Lf
        Le:
            r2 = r1
        Lf:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor"
            r4 = 0
            switch(r6) {
                case 1: goto L42;
                case 2: goto L3d;
                case 3: goto L38;
                case 4: goto L33;
                case 5: goto L2e;
                case 6: goto L17;
                case 7: goto L29;
                case 8: goto L24;
                case 9: goto L3d;
                case 10: goto L38;
                case 11: goto L33;
                case 12: goto L2e;
                case 13: goto L1f;
                case 14: goto L1c;
                case 15: goto L1c;
                case 16: goto L1c;
                case 17: goto L1c;
                case 18: goto L1c;
                case 19: goto L1c;
                case 20: goto L1c;
                case 21: goto L1c;
                case 22: goto L1c;
                case 23: goto L1c;
                default: goto L17;
            }
        L17:
            java.lang.String r5 = "storageManager"
            r2[r4] = r5
            goto L46
        L1c:
            r2[r4] = r3
            goto L46
        L1f:
            java.lang.String r5 = "kotlinTypeRefiner"
            r2[r4] = r5
            goto L46
        L24:
            java.lang.String r5 = "supertype"
            r2[r4] = r5
            goto L46
        L29:
            java.lang.String r5 = "containingClass"
            r2[r4] = r5
            goto L46
        L2e:
            java.lang.String r5 = "source"
            r2[r4] = r5
            goto L46
        L33:
            java.lang.String r5 = "annotations"
            r2[r4] = r5
            goto L46
        L38:
            java.lang.String r5 = "enumMemberNames"
            r2[r4] = r5
            goto L46
        L3d:
            java.lang.String r5 = "name"
            r2[r4] = r5
            goto L46
        L42:
            java.lang.String r5 = "enumClass"
            r2[r4] = r5
        L46:
            java.lang.String r4 = "getUnsubstitutedMemberScope"
            r5 = 1
            switch(r6) {
                case 14: goto L7c;
                case 15: goto L77;
                case 16: goto L72;
                case 17: goto L6d;
                case 18: goto L68;
                case 19: goto L63;
                case 20: goto L5e;
                case 21: goto L59;
                case 22: goto L54;
                case 23: goto L4f;
                default: goto L4c;
            }
        L4c:
            r2[r5] = r3
            goto L7e
        L4f:
            java.lang.String r3 = "getSealedSubclasses"
            r2[r5] = r3
            goto L7e
        L54:
            java.lang.String r3 = "getDeclaredTypeParameters"
            r2[r5] = r3
            goto L7e
        L59:
            java.lang.String r3 = "getAnnotations"
            r2[r5] = r3
            goto L7e
        L5e:
            java.lang.String r3 = "getVisibility"
            r2[r5] = r3
            goto L7e
        L63:
            java.lang.String r3 = "getModality"
            r2[r5] = r3
            goto L7e
        L68:
            java.lang.String r3 = "getKind"
            r2[r5] = r3
            goto L7e
        L6d:
            java.lang.String r3 = "getTypeConstructor"
            r2[r5] = r3
            goto L7e
        L72:
            java.lang.String r3 = "getConstructors"
            r2[r5] = r3
            goto L7e
        L77:
            java.lang.String r3 = "getStaticScope"
            r2[r5] = r3
            goto L7e
        L7c:
            r2[r5] = r4
        L7e:
            switch(r6) {
                case 6: goto L89;
                case 7: goto L89;
                case 8: goto L89;
                case 9: goto L89;
                case 10: goto L89;
                case 11: goto L89;
                case 12: goto L89;
                case 13: goto L86;
                case 14: goto L8d;
                case 15: goto L8d;
                case 16: goto L8d;
                case 17: goto L8d;
                case 18: goto L8d;
                case 19: goto L8d;
                case 20: goto L8d;
                case 21: goto L8d;
                case 22: goto L8d;
                case 23: goto L8d;
                default: goto L81;
            }
        L81:
            java.lang.String r3 = "create"
            r2[r1] = r3
            goto L8d
        L86:
            r2[r1] = r4
            goto L8d
        L89:
            java.lang.String r3 = "<init>"
            r2[r1] = r3
        L8d:
            java.lang.String r0 = java.lang.String.format(r0, r2)
            switch(r6) {
                case 14: goto L9a;
                case 15: goto L9a;
                case 16: goto L9a;
                case 17: goto L9a;
                case 18: goto L9a;
                case 19: goto L9a;
                case 20: goto L9a;
                case 21: goto L9a;
                case 22: goto L9a;
                case 23: goto L9a;
                default: goto L94;
            }
        L94:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r0)
            goto L9f
        L9a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r0)
        L9f:
            throw r6
    }

    @Override // Ei.InterfaceC1076i
    public final boolean A() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.InterfaceC1071d F() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean G0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.l0<p426uj.H> T() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.A
    public final boolean X() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean Z() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean c0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final java.util.Collection<Ei.InterfaceC1071d> f() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 16
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
            r0 = this;
            Fi.g r0 = r0.f6544k
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 21
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.EnumC1073f getKind() {
            r0 = this;
            Ei.f r0 = Ei.EnumC1073f.ENUM_ENTRY
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 18
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e, Ei.A, Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
            r0 = this;
            Ei.q$h r0 = Ei.C1084q.f3456e
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 20
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.A
    public final boolean h0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1075h
    public final p426uj.Y i() {
            r0 = this;
            uj.j r0 = r0.f6541g
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 17
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean isInline() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l j0() {
            r0 = this;
            nj.l$b r0 = nj.l.b.f66134b
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 15
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.InterfaceC1072e k0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1076i
    public final java.util.List<Ei.g0> n() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 22
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e, Ei.A
    public final Ei.B p() {
            r0 = this;
            Ei.B r0 = Ei.B.FINAL
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 19
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean q() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.J
    public final p288nj.l t(vj.g r2) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto Le
            Hi.z$a r1 = r1.f6542h
            if (r1 == 0) goto L8
            return r1
        L8:
            r1 = 14
            u(r1)
            throw r0
        Le:
            r1 = 13
            u(r1)
            throw r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "enum entry "
            r0.<init>(r1)
            dj.f r2 = r2.getName()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // Ei.InterfaceC1072e
    public final java.util.Collection<Ei.InterfaceC1072e> z() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 23
            u(r0)
            r0 = 0
            throw r0
    }
}
