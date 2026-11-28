package p024b0;

/* JADX INFO: renamed from: b0.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3059y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p024b0.U0 f34772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p311p0.p0 f34773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E1.L f34774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p311p0.z0 f34777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final E1.B f34778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p024b0.Z1 f34779h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p024b0.D0 f34780i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b0.P0.a f34781j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final U5.V f34782k;
    public final int l;

    /* JADX INFO: renamed from: b0.y1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34783a = null;

        static {
                b0.N0[] r0 = p024b0.N0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                b0.N0 r1 = p024b0.N0.COPY     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                b0.N0 r1 = p024b0.N0.PASTE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                b0.N0 r1 = p024b0.N0.CUT     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                b0.N0 r1 = p024b0.N0.LEFT_CHAR     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                b0.N0 r1 = p024b0.N0.RIGHT_CHAR     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                b0.N0 r1 = p024b0.N0.LEFT_WORD     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                b0.N0 r1 = p024b0.N0.RIGHT_WORD     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                b0.N0 r1 = p024b0.N0.PREV_PARAGRAPH     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                b0.N0 r1 = p024b0.N0.NEXT_PARAGRAPH     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                b0.N0 r1 = p024b0.N0.UP     // Catch: java.lang.NoSuchFieldError -> L64
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                b0.N0 r1 = p024b0.N0.DOWN     // Catch: java.lang.NoSuchFieldError -> L6e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6e
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6e
            L6e:
                b0.N0 r1 = p024b0.N0.PAGE_UP     // Catch: java.lang.NoSuchFieldError -> L78
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L78
                r2 = 12
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L78
            L78:
                b0.N0 r1 = p024b0.N0.PAGE_DOWN     // Catch: java.lang.NoSuchFieldError -> L82
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L82
                r2 = 13
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L82
            L82:
                b0.N0 r1 = p024b0.N0.LINE_START     // Catch: java.lang.NoSuchFieldError -> L8c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8c
                r2 = 14
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L8c
            L8c:
                b0.N0 r1 = p024b0.N0.LINE_END     // Catch: java.lang.NoSuchFieldError -> L96
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L96
                r2 = 15
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L96
            L96:
                b0.N0 r1 = p024b0.N0.LINE_LEFT     // Catch: java.lang.NoSuchFieldError -> La0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> La0
                r2 = 16
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> La0
            La0:
                b0.N0 r1 = p024b0.N0.LINE_RIGHT     // Catch: java.lang.NoSuchFieldError -> Laa
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Laa
                r2 = 17
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Laa
            Laa:
                b0.N0 r1 = p024b0.N0.HOME     // Catch: java.lang.NoSuchFieldError -> Lb4
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lb4
                r2 = 18
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lb4
            Lb4:
                b0.N0 r1 = p024b0.N0.END     // Catch: java.lang.NoSuchFieldError -> Lbe
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lbe
                r2 = 19
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lbe
            Lbe:
                b0.N0 r1 = p024b0.N0.DELETE_PREV_CHAR     // Catch: java.lang.NoSuchFieldError -> Lc8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lc8
                r2 = 20
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lc8
            Lc8:
                b0.N0 r1 = p024b0.N0.DELETE_NEXT_CHAR     // Catch: java.lang.NoSuchFieldError -> Ld2
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ld2
                r2 = 21
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Ld2
            Ld2:
                b0.N0 r1 = p024b0.N0.DELETE_PREV_WORD     // Catch: java.lang.NoSuchFieldError -> Ldc
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ldc
                r2 = 22
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Ldc
            Ldc:
                b0.N0 r1 = p024b0.N0.DELETE_NEXT_WORD     // Catch: java.lang.NoSuchFieldError -> Le6
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Le6
                r2 = 23
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Le6
            Le6:
                b0.N0 r1 = p024b0.N0.DELETE_FROM_LINE_START     // Catch: java.lang.NoSuchFieldError -> Lf0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lf0
                r2 = 24
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lf0
            Lf0:
                b0.N0 r1 = p024b0.N0.DELETE_TO_LINE_END     // Catch: java.lang.NoSuchFieldError -> Lfa
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lfa
                r2 = 25
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lfa
            Lfa:
                b0.N0 r1 = p024b0.N0.NEW_LINE     // Catch: java.lang.NoSuchFieldError -> L104
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L104
                r2 = 26
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L104
            L104:
                b0.N0 r1 = p024b0.N0.TAB     // Catch: java.lang.NoSuchFieldError -> L10e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10e
                r2 = 27
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10e
            L10e:
                b0.N0 r1 = p024b0.N0.SELECT_ALL     // Catch: java.lang.NoSuchFieldError -> L118
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L118
                r2 = 28
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L118
            L118:
                b0.N0 r1 = p024b0.N0.SELECT_LEFT_CHAR     // Catch: java.lang.NoSuchFieldError -> L122
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L122
                r2 = 29
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L122
            L122:
                b0.N0 r1 = p024b0.N0.SELECT_RIGHT_CHAR     // Catch: java.lang.NoSuchFieldError -> L12c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12c
                r2 = 30
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12c
            L12c:
                b0.N0 r1 = p024b0.N0.SELECT_LEFT_WORD     // Catch: java.lang.NoSuchFieldError -> L136
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L136
                r2 = 31
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L136
            L136:
                b0.N0 r1 = p024b0.N0.SELECT_RIGHT_WORD     // Catch: java.lang.NoSuchFieldError -> L140
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L140
                r2 = 32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L140
            L140:
                b0.N0 r1 = p024b0.N0.SELECT_PREV_PARAGRAPH     // Catch: java.lang.NoSuchFieldError -> L14a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L14a
                r2 = 33
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L14a
            L14a:
                b0.N0 r1 = p024b0.N0.SELECT_NEXT_PARAGRAPH     // Catch: java.lang.NoSuchFieldError -> L154
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L154
                r2 = 34
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L154
            L154:
                b0.N0 r1 = p024b0.N0.SELECT_LINE_START     // Catch: java.lang.NoSuchFieldError -> L15e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15e
                r2 = 35
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L15e
            L15e:
                b0.N0 r1 = p024b0.N0.SELECT_LINE_END     // Catch: java.lang.NoSuchFieldError -> L168
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L168
                r2 = 36
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L168
            L168:
                b0.N0 r1 = p024b0.N0.SELECT_LINE_LEFT     // Catch: java.lang.NoSuchFieldError -> L172
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L172
                r2 = 37
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L172
            L172:
                b0.N0 r1 = p024b0.N0.SELECT_LINE_RIGHT     // Catch: java.lang.NoSuchFieldError -> L17c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17c
                r2 = 38
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17c
            L17c:
                b0.N0 r1 = p024b0.N0.SELECT_UP     // Catch: java.lang.NoSuchFieldError -> L186
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L186
                r2 = 39
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L186
            L186:
                b0.N0 r1 = p024b0.N0.SELECT_DOWN     // Catch: java.lang.NoSuchFieldError -> L190
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L190
                r2 = 40
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L190
            L190:
                b0.N0 r1 = p024b0.N0.SELECT_PAGE_UP     // Catch: java.lang.NoSuchFieldError -> L19a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19a
                r2 = 41
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19a
            L19a:
                b0.N0 r1 = p024b0.N0.SELECT_PAGE_DOWN     // Catch: java.lang.NoSuchFieldError -> L1a4
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1a4
                r2 = 42
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1a4
            L1a4:
                b0.N0 r1 = p024b0.N0.SELECT_HOME     // Catch: java.lang.NoSuchFieldError -> L1ae
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1ae
                r2 = 43
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1ae
            L1ae:
                b0.N0 r1 = p024b0.N0.SELECT_END     // Catch: java.lang.NoSuchFieldError -> L1b8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1b8
                r2 = 44
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1b8
            L1b8:
                b0.N0 r1 = p024b0.N0.DESELECT     // Catch: java.lang.NoSuchFieldError -> L1c2
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1c2
                r2 = 45
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1c2
            L1c2:
                b0.N0 r1 = p024b0.N0.UNDO     // Catch: java.lang.NoSuchFieldError -> L1cc
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1cc
                r2 = 46
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1cc
            L1cc:
                b0.N0 r1 = p024b0.N0.REDO     // Catch: java.lang.NoSuchFieldError -> L1d6
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d6
                r2 = 47
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d6
            L1d6:
                b0.N0 r1 = p024b0.N0.CHARACTER_PALETTE     // Catch: java.lang.NoSuchFieldError -> L1e0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1e0
                r2 = 48
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1e0
            L1e0:
                b0.N0 r1 = p024b0.N0.CENTER     // Catch: java.lang.NoSuchFieldError -> L1ea
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1ea
                r2 = 49
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1ea
            L1ea:
                p024b0.C3059y1.a.f34783a = r0
                return
        }
    }

    public C3059y1() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C3059y1(p024b0.U0 r2, p311p0.p0 r3, E1.L r4, boolean r5, boolean r6, p311p0.z0 r7, E1.B r8, p024b0.Z1 r9, p024b0.D0 r10, U5.V r11, int r12) {
            r1 = this;
            b0.P0$a r0 = p024b0.P0.f34338a
            r1.<init>()
            r1.f34772a = r2
            r1.f34773b = r3
            r1.f34774c = r4
            r1.f34775d = r5
            r1.f34776e = r6
            r1.f34777f = r7
            r1.f34778g = r8
            r1.f34779h = r9
            r1.f34780i = r10
            r1.f34781j = r0
            r1.f34782k = r11
            r1.l = r12
            return
    }

    public final void a(java.util.List<? extends E1.InterfaceC1051j> r4) {
            r3 = this;
            b0.U0 r0 = r3.f34772a
            E1.l r0 = r0.f34393d
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.ArrayList r4 = p042bi.v.O0(r4)
            E1.n r1 = new E1.n
            r1.<init>()
            r2 = 0
            r4.add(r2, r1)
            E1.L r4 = r0.a(r4)
            U5.V r3 = r3.f34782k
            r3.invoke(r4)
            return
    }
}
