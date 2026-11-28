package U1;

/* JADX INFO: renamed from: U1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2423f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f21781j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f21782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y1.f f21783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U1.C2424g f21784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final U1.t f21785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U1.C2426i f21786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final U1.t f21787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U1.C2426i f21788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final U1.C2423f.a f21789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final U1.C2423f.a f21790i;

    /* JADX INFO: renamed from: U1.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends p368ri.a<U1.v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U1.C2423f f21791b;

        public a(U1.C2423f r1, U1.w r2) {
                r0 = this;
                r0.f21791b = r1
                r0.<init>(r2)
                return
        }

        @Override // p368ri.a
        public final void a(p445vi.l r4, U1.v r5, U1.v r6) {
                r3 = this;
                U1.v r5 = (U1.v) r5
                U1.v r6 = (U1.v) r6
                U1.f r3 = r3.f21791b
                Y1.f r3 = r3.f21783b
                java.lang.String r4 = r4.getName()
                java.lang.String r5 = "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription"
                kotlin.jvm.internal.l.e(r6, r5)
                U1.w r6 = (U1.w) r6
                Ji.d r5 = r6.f21831b
                java.lang.Object r0 = r5.f9410a
                java.lang.String r0 = (java.lang.String) r0
                r1 = 0
                if (r0 != 0) goto L1e
                r0 = 1
                goto L1f
            L1e:
                r0 = r1
            L1f:
                Ji.d r2 = r6.f21830a
                Ji.d r6 = r6.f21832c
                if (r0 == 0) goto L30
                java.lang.Object r0 = r6.f9410a
                java.lang.String r0 = (java.lang.String) r0
                if (r0 != 0) goto L30
                Y1.c r5 = r2.c()
                goto L61
            L30:
                Y1.f r0 = new Y1.f
                char[] r1 = new char[r1]
                r0.<init>(r1)
                java.lang.Object r1 = r5.f9410a
                java.lang.String r1 = (java.lang.String) r1
                if (r1 != 0) goto L3e
                goto L47
            L3e:
                Y1.c r5 = r5.c()
                java.lang.String r1 = "min"
                r0.P(r1, r5)
            L47:
                java.lang.Object r5 = r6.f9410a
                java.lang.String r5 = (java.lang.String) r5
                if (r5 != 0) goto L4e
                goto L57
            L4e:
                Y1.c r5 = r6.c()
                java.lang.String r6 = "max"
                r0.P(r6, r5)
            L57:
                Y1.c r5 = r2.c()
                java.lang.String r6 = "value"
                r0.P(r6, r5)
                r5 = r0
            L61:
                r3.P(r4, r5)
                return
        }
    }

    static {
            kotlin.jvm.internal.r r0 = new kotlin.jvm.internal.r
            java.lang.Class<U1.f> r1 = U1.C2423f.class
            java.lang.String r2 = "width"
            java.lang.String r3 = "getWidth()Landroidx/constraintlayout/compose/Dimension;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.j r0 = r2.e(r0)
            java.lang.String r3 = "height"
            java.lang.String r5 = "getHeight()Landroidx/constraintlayout/compose/Dimension;"
            vi.j r3 = G4.I.c(r1, r3, r5, r4, r2)
            java.lang.String r5 = "visibility"
            java.lang.String r6 = "getVisibility()Landroidx/constraintlayout/compose/Visibility;"
            vi.j r5 = G4.I.c(r1, r5, r6, r4, r2)
            java.lang.String r6 = "scaleX"
            java.lang.String r7 = "getScaleX()F"
            vi.j r6 = G4.I.c(r1, r6, r7, r4, r2)
            java.lang.String r7 = "scaleY"
            java.lang.String r8 = "getScaleY()F"
            vi.j r7 = G4.I.c(r1, r7, r8, r4, r2)
            java.lang.String r8 = "rotationX"
            java.lang.String r9 = "getRotationX()F"
            vi.j r8 = G4.I.c(r1, r8, r9, r4, r2)
            java.lang.String r9 = "rotationY"
            java.lang.String r10 = "getRotationY()F"
            vi.j r9 = G4.I.c(r1, r9, r10, r4, r2)
            java.lang.String r10 = "rotationZ"
            java.lang.String r11 = "getRotationZ()F"
            vi.j r10 = G4.I.c(r1, r10, r11, r4, r2)
            java.lang.String r11 = "translationX"
            java.lang.String r12 = "getTranslationX-D9Ej5fM()F"
            vi.j r11 = G4.I.c(r1, r11, r12, r4, r2)
            java.lang.String r12 = "translationY"
            java.lang.String r13 = "getTranslationY-D9Ej5fM()F"
            vi.j r12 = G4.I.c(r1, r12, r13, r4, r2)
            java.lang.String r13 = "translationZ"
            java.lang.String r14 = "getTranslationZ-D9Ej5fM()F"
            vi.j r13 = G4.I.c(r1, r13, r14, r4, r2)
            java.lang.String r14 = "pivotX"
            java.lang.String r15 = "getPivotX()F"
            vi.j r14 = G4.I.c(r1, r14, r15, r4, r2)
            java.lang.String r15 = "pivotY"
            r16 = r0
            java.lang.String r0 = "getPivotY()F"
            vi.j r0 = G4.I.c(r1, r15, r0, r4, r2)
            java.lang.String r15 = "horizontalChainWeight"
            r17 = r0
            java.lang.String r0 = "getHorizontalChainWeight()F"
            vi.j r0 = G4.I.c(r1, r15, r0, r4, r2)
            java.lang.String r15 = "verticalChainWeight"
            r18 = r0
            java.lang.String r0 = "getVerticalChainWeight()F"
            vi.j r0 = G4.I.c(r1, r15, r0, r4, r2)
            r1 = 15
            vi.l[] r1 = new p445vi.l[r1]
            r1[r4] = r16
            r2 = 1
            r1[r2] = r3
            r2 = 2
            r1[r2] = r5
            r2 = 3
            r1[r2] = r6
            r2 = 4
            r1[r2] = r7
            r2 = 5
            r1[r2] = r8
            r2 = 6
            r1[r2] = r9
            r2 = 7
            r1[r2] = r10
            r2 = 8
            r1[r2] = r11
            r2 = 9
            r1[r2] = r12
            r2 = 10
            r1[r2] = r13
            r2 = 11
            r1[r2] = r14
            r2 = 12
            r1[r2] = r17
            r2 = 13
            r1[r2] = r18
            r2 = 14
            r1[r2] = r0
            U1.C2423f.f21781j = r1
            return
    }

    public C2423f(java.lang.Object r2, Y1.f r3) {
            r1 = this;
            r1.<init>()
            r1.f21782a = r2
            r1.f21783b = r3
            U1.g r2 = new U1.g
            java.lang.String r0 = "parent"
            r2.<init>(r0)
            r1.f21784c = r2
            U1.t r2 = new U1.t
            r0 = -2
            r2.<init>(r3, r0)
            r1.f21785d = r2
            U1.t r2 = new U1.t
            r0 = 0
            r2.<init>(r3, r0)
            U1.i r2 = new U1.i
            r2.<init>(r3, r0)
            r1.f21786e = r2
            U1.t r2 = new U1.t
            r0 = -1
            r2.<init>(r3, r0)
            r1.f21787f = r2
            U1.t r2 = new U1.t
            r0 = 1
            r2.<init>(r3, r0)
            U1.i r2 = new U1.i
            r2.<init>(r3, r0)
            r1.f21788g = r2
            U1.f$a r2 = new U1.f$a
            U1.w r3 = new U1.w
            java.lang.String r0 = "wrap"
            r3.<init>(r0)
            r2.<init>(r1, r3)
            r1.f21789h = r2
            U1.f$a r2 = new U1.f$a
            U1.w r3 = new U1.w
            r3.<init>(r0)
            r2.<init>(r1, r3)
            r1.f21790i = r2
            return
    }

    public static void a(U1.C2423f r7, U1.C2424g r8) {
            r7.getClass()
            U1.j$a r1 = r8.f21794e
            r4 = 0
            r6 = 60
            U1.j$a r2 = r8.f21796g
            r3 = 0
            r5 = 1056964608(0x3f000000, float:0.5)
            r0 = r7
            b(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static void b(U1.C2423f r2, U1.j.a r3, U1.j.a r4, float r5, float r6, float r7, int r8) {
            r0 = r8 & 4
            r1 = 0
            if (r0 == 0) goto L6
            float r5 = (float) r1
        L6:
            r0 = r8 & 8
            if (r0 == 0) goto Lb
            float r6 = (float) r1
        Lb:
            float r0 = (float) r1
            float r1 = (float) r1
            r8 = r8 & 64
            if (r8 == 0) goto L13
            r7 = 1056964608(0x3f000000, float:0.5)
        L13:
            U1.i r8 = r2.f21786e
            r8.a(r3, r5, r0)
            U1.i r3 = r2.f21788g
            r3.a(r4, r6, r1)
            Y1.f r2 = r2.f21783b
            java.lang.String r3 = "vBias"
            r2.Q(r3, r7)
            return
    }

    public static void c(U1.C2423f r3, U1.j.b r4, U1.j.b r5, float r6, float r7, int r8) {
            r0 = r8 & 4
            r1 = 0
            if (r0 == 0) goto L6
            float r6 = (float) r1
        L6:
            r0 = r8 & 8
            if (r0 == 0) goto Lb
            float r7 = (float) r1
        Lb:
            float r0 = (float) r1
            float r1 = (float) r1
            r8 = r8 & 64
            if (r8 == 0) goto L14
            r8 = 1056964608(0x3f000000, float:0.5)
            goto L15
        L14:
            r8 = 0
        L15:
            U1.t r2 = r3.f21785d
            r2.b(r4, r6, r0)
            U1.t r4 = r3.f21787f
            r4.b(r5, r7, r1)
            Y1.f r3 = r3.f21783b
            java.lang.String r4 = "hRtlBias"
            r3.Q(r4, r8)
            return
    }

    public final void d(U1.w r3) {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = U1.C2423f.f21781j
            r1 = 0
            r0 = r0[r1]
            U1.f$a r2 = r2.f21789h
            r2.d(r3, r0)
            return
    }
}
