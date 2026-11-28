package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Wi.D f25070k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f25072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f25073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f25074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f25075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Wi.D f25076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f25077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Wi.D f25078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Wi.D f25079i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f25080j;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25081a = null;

        static {
                uj.p0[] r0 = p426uj.p0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                uj.p0 r1 = p426uj.p0.IN_VARIANCE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                uj.p0 r1 = p426uj.p0.INVARIANT     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Wi.D.a.f25081a = r0
                return
        }
    }

    static {
            Wi.D r0 = new Wi.D
            r8 = 0
            r9 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r10 = 1023(0x3ff, float:1.434E-42)
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            Wi.D r1 = new Wi.D
            r6 = r0
            r0 = r1
            r1 = 0
            r10 = 988(0x3dc, float:1.384E-42)
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            Wi.D.f25070k = r0
            return
    }

    public D(boolean r4, boolean r5, boolean r6, boolean r7, boolean r8, Wi.D r9, boolean r10, Wi.D r11, Wi.D r12, int r13) {
            r3 = this;
            r0 = r13 & 1
            r1 = 1
            if (r0 == 0) goto L6
            r4 = r1
        L6:
            r0 = r13 & 2
            if (r0 == 0) goto Lb
            r5 = r1
        Lb:
            r0 = r13 & 4
            r2 = 0
            if (r0 == 0) goto L11
            r6 = r2
        L11:
            r0 = r13 & 8
            if (r0 == 0) goto L16
            r7 = r2
        L16:
            r0 = r13 & 16
            if (r0 == 0) goto L1b
            r8 = r2
        L1b:
            r0 = r13 & 32
            if (r0 == 0) goto L20
            r9 = 0
        L20:
            r0 = r13 & 64
            if (r0 == 0) goto L25
            r10 = r1
        L25:
            r0 = r13 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L2a
            r11 = r9
        L2a:
            r0 = r13 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L2f
            r12 = r9
        L2f:
            r13 = r13 & 512(0x200, float:7.17E-43)
            if (r13 == 0) goto L34
            r1 = r2
        L34:
            r3.<init>()
            r3.f25071a = r4
            r3.f25072b = r5
            r3.f25073c = r6
            r3.f25074d = r7
            r3.f25075e = r8
            r3.f25076f = r9
            r3.f25077g = r10
            r3.f25078h = r11
            r3.f25079i = r12
            r3.f25080j = r1
            return
    }
}
