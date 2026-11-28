package Hi;

/* JADX INFO: renamed from: Hi.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1215n extends Hi.AbstractC1220t implements Ei.g0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p426uj.p0 f6516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p408tj.i<p426uj.Y> f6519h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p408tj.i<p426uj.H> f6520j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p408tj.l f6521k;

    /* JADX INFO: renamed from: Hi.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends p426uj.AbstractC6314f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ei.e0.a f6522c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Hi.AbstractC1215n f6523d;

        public a(Hi.AbstractC1215n r1, p408tj.l r2, Ei.e0.a r3) {
                r0 = this;
                if (r2 == 0) goto La
                r0.f6523d = r1
                r0.<init>(r2)
                r0.f6522c = r3
                return
            La:
                r0 = 0
                o(r0)
                r0 = 0
                throw r0
        }

        public static /* synthetic */ void o(int r11) {
                r0 = 8
                r1 = 5
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r11 == r5) goto L16
                if (r11 == r4) goto L16
                if (r11 == r3) goto L16
                if (r11 == r2) goto L16
                if (r11 == r1) goto L16
                if (r11 == r0) goto L16
                java.lang.String r6 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                goto L18
            L16:
                java.lang.String r6 = "@NotNull method %s.%s must not return null"
            L18:
                if (r11 == r5) goto L26
                if (r11 == r4) goto L26
                if (r11 == r3) goto L26
                if (r11 == r2) goto L26
                if (r11 == r1) goto L26
                if (r11 == r0) goto L26
                r7 = r3
                goto L27
            L26:
                r7 = r4
            L27:
                java.lang.Object[] r7 = new java.lang.Object[r7]
                java.lang.String r8 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor"
                r9 = 0
                switch(r11) {
                    case 1: goto L43;
                    case 2: goto L43;
                    case 3: goto L43;
                    case 4: goto L43;
                    case 5: goto L43;
                    case 6: goto L3e;
                    case 7: goto L39;
                    case 8: goto L43;
                    case 9: goto L34;
                    default: goto L2f;
                }
            L2f:
                java.lang.String r10 = "storageManager"
                r7[r9] = r10
                goto L45
            L34:
                java.lang.String r10 = "classifier"
                r7[r9] = r10
                goto L45
            L39:
                java.lang.String r10 = "supertypes"
                r7[r9] = r10
                goto L45
            L3e:
                java.lang.String r10 = "type"
                r7[r9] = r10
                goto L45
            L43:
                r7[r9] = r8
            L45:
                java.lang.String r9 = "processSupertypesWithoutCycles"
                if (r11 == r5) goto L6d
                if (r11 == r4) goto L68
                if (r11 == r3) goto L63
                if (r11 == r2) goto L5e
                if (r11 == r1) goto L59
                if (r11 == r0) goto L56
                r7[r5] = r8
                goto L71
            L56:
                r7[r5] = r9
                goto L71
            L59:
                java.lang.String r8 = "getSupertypeLoopChecker"
                r7[r5] = r8
                goto L71
            L5e:
                java.lang.String r8 = "getBuiltIns"
                r7[r5] = r8
                goto L71
            L63:
                java.lang.String r8 = "getDeclarationDescriptor"
                r7[r5] = r8
                goto L71
            L68:
                java.lang.String r8 = "getParameters"
                r7[r5] = r8
                goto L71
            L6d:
                java.lang.String r8 = "computeSupertypes"
                r7[r5] = r8
            L71:
                switch(r11) {
                    case 1: goto L85;
                    case 2: goto L85;
                    case 3: goto L85;
                    case 4: goto L85;
                    case 5: goto L85;
                    case 6: goto L81;
                    case 7: goto L7e;
                    case 8: goto L85;
                    case 9: goto L79;
                    default: goto L74;
                }
            L74:
                java.lang.String r8 = "<init>"
                r7[r4] = r8
                goto L85
            L79:
                java.lang.String r8 = "isSameClassifier"
                r7[r4] = r8
                goto L85
            L7e:
                r7[r4] = r9
                goto L85
            L81:
                java.lang.String r8 = "reportSupertypeLoopError"
                r7[r4] = r8
            L85:
                java.lang.String r6 = java.lang.String.format(r6, r7)
                if (r11 == r5) goto L9b
                if (r11 == r4) goto L9b
                if (r11 == r3) goto L9b
                if (r11 == r2) goto L9b
                if (r11 == r1) goto L9b
                if (r11 == r0) goto L9b
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
                r11.<init>(r6)
                goto La0
            L9b:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                r11.<init>(r6)
            La0:
                throw r11
        }

        @Override // p426uj.Y
        public final Ei.InterfaceC1075h d() {
                r0 = this;
                Hi.n r0 = r0.f6523d
                if (r0 == 0) goto L5
                return r0
            L5:
                r0 = 3
                o(r0)
                r0 = 0
                throw r0
        }

        @Override // p426uj.Y
        public final boolean e() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // p426uj.AbstractC6319k
        public final boolean f(Ei.InterfaceC1075h r4) {
                r3 = this;
                boolean r0 = r4 instanceof Ei.g0
                if (r0 == 0) goto L19
                gj.f r0 = p151gj.f.f58873a
                Ei.g0 r4 = (Ei.g0) r4
                Hi.n r3 = r3.f6523d
                java.lang.String r1 = "a"
                kotlin.jvm.internal.l.g(r3, r1)
                gj.d r1 = p151gj.d.f58869a
                r2 = 1
                boolean r3 = r0.b(r3, r4, r2, r1)
                if (r3 == 0) goto L19
                return r2
            L19:
                r3 = 0
                return r3
        }

        @Override // p426uj.AbstractC6314f
        public final java.util.Collection<p426uj.AbstractC6333z> g() {
                r0 = this;
                Hi.n r0 = r0.f6523d
                java.util.List r0 = r0.O0()
                if (r0 == 0) goto L9
                return r0
            L9:
                r0 = 1
                o(r0)
                r0 = 0
                throw r0
        }

        @Override // p426uj.Y
        public final java.util.List<Ei.g0> getParameters() {
                r0 = this;
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                if (r0 == 0) goto L5
                return r0
            L5:
                r0 = 2
                o(r0)
                r0 = 0
                throw r0
        }

        @Override // p426uj.AbstractC6314f
        public final p426uj.AbstractC6333z h() {
                r1 = this;
                wj.k r1 = wj.k.CYCLIC_UPPER_BOUNDS
                r0 = 0
                java.lang.String[] r0 = new java.lang.String[r0]
                wj.i r1 = wj.l.c(r1, r0)
                return r1
        }

        @Override // p426uj.Y
        public final Bi.m j() {
                r0 = this;
                Hi.n r0 = r0.f6523d
                Bi.m r0 = p232kj.d.e(r0)
                if (r0 == 0) goto L9
                return r0
            L9:
                r0 = 4
                o(r0)
                r0 = 0
                throw r0
        }

        @Override // p426uj.AbstractC6314f
        public final Ei.e0 k() {
                r0 = this;
                Ei.e0$a r0 = r0.f6522c
                if (r0 == 0) goto L5
                return r0
            L5:
                r0 = 5
                o(r0)
                r0 = 0
                throw r0
        }

        @Override // p426uj.AbstractC6314f
        public final java.util.List<p426uj.AbstractC6333z> m(java.util.List<p426uj.AbstractC6333z> r1) {
                r0 = this;
                Hi.n r0 = r0.f6523d
                java.util.List r0 = r0.M0(r1)
                if (r0 == 0) goto L9
                return r0
            L9:
                r0 = 8
                o(r0)
                r0 = 0
                throw r0
        }

        @Override // p426uj.AbstractC6314f
        public final void n(p426uj.AbstractC6333z r1) {
                r0 = this;
                if (r1 == 0) goto L8
                Hi.n r0 = r0.f6523d
                r0.N0(r1)
                return
            L8:
                r0 = 6
                o(r0)
                r0 = 0
                throw r0
        }

        public final java.lang.String toString() {
                r0 = this;
                Hi.n r0 = r0.f6523d
                dj.f r0 = r0.getName()
                java.lang.String r0 = r0.f56905a
                return r0
        }
    }

    public AbstractC1215n(p408tj.l r3, Ei.InterfaceC1078k r4, Fi.g r5, p087dj.f r6, p426uj.p0 r7, boolean r8, int r9, Ei.e0.a r10) {
            r2 = this;
            Ei.b0$a r0 = Ei.b0.f3431a
            r1 = 0
            if (r3 == 0) goto L4a
            if (r4 == 0) goto L45
            if (r5 == 0) goto L40
            if (r6 == 0) goto L3b
            if (r7 == 0) goto L36
            if (r10 == 0) goto L31
            r2.<init>(r4, r5, r6, r0)
            r2.f6516e = r7
            r2.f6517f = r8
            r2.f6518g = r9
            Hi.k r4 = new Hi.k
            r4.<init>(r2, r3, r10)
            tj.c$h r4 = r3.c(r4)
            r2.f6519h = r4
            Hi.m r4 = new Hi.m
            r4.<init>(r2, r6)
            tj.c$h r4 = r3.c(r4)
            r2.f6520j = r4
            r2.f6521k = r3
            return
        L31:
            r2 = 6
            I0(r2)
            throw r1
        L36:
            r2 = 4
            I0(r2)
            throw r1
        L3b:
            r2 = 3
            I0(r2)
            throw r1
        L40:
            r2 = 2
            I0(r2)
            throw r1
        L45:
            r2 = 1
            I0(r2)
            throw r1
        L4a:
            r2 = 0
            I0(r2)
            throw r1
    }

    public static /* synthetic */ void I0(int r6) {
            switch(r6) {
                case 7: goto L6;
                case 8: goto L6;
                case 9: goto L6;
                case 10: goto L6;
                case 11: goto L6;
                case 12: goto L3;
                case 13: goto L6;
                case 14: goto L6;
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
                case 7: goto Le;
                case 8: goto Le;
                case 9: goto Le;
                case 10: goto Le;
                case 11: goto Le;
                case 12: goto Lc;
                case 13: goto Le;
                case 14: goto Le;
                default: goto Lc;
            }
        Lc:
            r2 = 3
            goto Lf
        Le:
            r2 = r1
        Lf:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor"
            r4 = 0
            switch(r6) {
                case 1: goto L3d;
                case 2: goto L38;
                case 3: goto L33;
                case 4: goto L2e;
                case 5: goto L29;
                case 6: goto L24;
                case 7: goto L21;
                case 8: goto L21;
                case 9: goto L21;
                case 10: goto L21;
                case 11: goto L21;
                case 12: goto L1c;
                case 13: goto L21;
                case 14: goto L21;
                default: goto L17;
            }
        L17:
            java.lang.String r5 = "storageManager"
            r2[r4] = r5
            goto L41
        L1c:
            java.lang.String r5 = "bounds"
            r2[r4] = r5
            goto L41
        L21:
            r2[r4] = r3
            goto L41
        L24:
            java.lang.String r5 = "supertypeLoopChecker"
            r2[r4] = r5
            goto L41
        L29:
            java.lang.String r5 = "source"
            r2[r4] = r5
            goto L41
        L2e:
            java.lang.String r5 = "variance"
            r2[r4] = r5
            goto L41
        L33:
            java.lang.String r5 = "name"
            r2[r4] = r5
            goto L41
        L38:
            java.lang.String r5 = "annotations"
            r2[r4] = r5
            goto L41
        L3d:
            java.lang.String r5 = "containingDeclaration"
            r2[r4] = r5
        L41:
            java.lang.String r4 = "processBoundsWithoutCycles"
            r5 = 1
            switch(r6) {
                case 7: goto L66;
                case 8: goto L61;
                case 9: goto L5c;
                case 10: goto L57;
                case 11: goto L52;
                case 12: goto L47;
                case 13: goto L4f;
                case 14: goto L4a;
                default: goto L47;
            }
        L47:
            r2[r5] = r3
            goto L6a
        L4a:
            java.lang.String r3 = "getStorageManager"
            r2[r5] = r3
            goto L6a
        L4f:
            r2[r5] = r4
            goto L6a
        L52:
            java.lang.String r3 = "getOriginal"
            r2[r5] = r3
            goto L6a
        L57:
            java.lang.String r3 = "getDefaultType"
            r2[r5] = r3
            goto L6a
        L5c:
            java.lang.String r3 = "getTypeConstructor"
            r2[r5] = r3
            goto L6a
        L61:
            java.lang.String r3 = "getUpperBounds"
            r2[r5] = r3
            goto L6a
        L66:
            java.lang.String r3 = "getVariance"
            r2[r5] = r3
        L6a:
            switch(r6) {
                case 7: goto L74;
                case 8: goto L74;
                case 9: goto L74;
                case 10: goto L74;
                case 11: goto L74;
                case 12: goto L72;
                case 13: goto L74;
                case 14: goto L74;
                default: goto L6d;
            }
        L6d:
            java.lang.String r3 = "<init>"
            r2[r1] = r3
            goto L74
        L72:
            r2[r1] = r4
        L74:
            java.lang.String r0 = java.lang.String.format(r0, r2)
            switch(r6) {
                case 7: goto L81;
                case 8: goto L81;
                case 9: goto L81;
                case 10: goto L81;
                case 11: goto L81;
                case 12: goto L7b;
                case 13: goto L81;
                case 14: goto L81;
                default: goto L7b;
            }
        L7b:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r0)
            goto L86
        L81:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r0)
        L86:
            throw r6
    }

    @Override // Ei.g0
    public final p426uj.p0 B() {
            r0 = this;
            uj.p0 r0 = r0.f6516e
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 7
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(Ei.InterfaceC1080m<R, D> r1, D r2) {
            r0 = this;
            java.lang.Object r0 = r1.g(r0, r2)
            return r0
    }

    @Override // Hi.AbstractC1220t
    public final Ei.InterfaceC1081n L0() {
            r0 = this;
            return r0
    }

    @Override // Ei.g0
    public final p408tj.l M() {
            r0 = this;
            tj.l r0 = r0.f6521k
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 14
            I0(r0)
            r0 = 0
            throw r0
    }

    public java.util.List<p426uj.AbstractC6333z> M0(java.util.List<p426uj.AbstractC6333z> r1) {
            r0 = this;
            return r1
    }

    public abstract void N0(p426uj.AbstractC6333z r1);

    public abstract java.util.List<p426uj.AbstractC6333z> O0();

    @Override // Ei.g0
    public final boolean Q() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final Ei.g0 a() {
            r0 = this;
            return r0
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final Ei.InterfaceC1075h a() {
            r0 = this;
            return r0
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final Ei.InterfaceC1078k a() {
            r0 = this;
            return r0
    }

    @Override // Ei.g0
    public final int getIndex() {
            r0 = this;
            int r0 = r0.f6518g
            return r0
    }

    @Override // Ei.g0
    public final java.util.List<p426uj.AbstractC6333z> getUpperBounds() {
            r0 = this;
            uj.Y r0 = r0.i()
            Hi.n$a r0 = (Hi.AbstractC1215n.a) r0
            java.util.List r0 = r0.l()
            if (r0 == 0) goto Ld
            return r0
        Ld:
            r0 = 8
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.g0, Ei.InterfaceC1075h
    public final p426uj.Y i() {
            r0 = this;
            tj.i<uj.Y> r0 = r0.f6519h
            java.lang.Object r0 = r0.invoke()
            uj.Y r0 = (p426uj.Y) r0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            r0 = 9
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1075h
    public final p426uj.H m() {
            r0 = this;
            tj.i<uj.H> r0 = r0.f6520j
            java.lang.Object r0 = r0.invoke()
            uj.H r0 = (p426uj.H) r0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            r0 = 10
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.g0
    public final boolean x() {
            r0 = this;
            boolean r0 = r0.f6517f
            return r0
    }
}
