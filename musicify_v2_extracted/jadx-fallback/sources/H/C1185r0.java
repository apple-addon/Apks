package H;

/* JADX INFO: renamed from: H.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1185r0 extends kotlin.jvm.internal.n implements p308oi.l<H.EnumC1176m0, java.lang.Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H.M0 f5875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H.O0 f5876b;

    /* JADX INFO: renamed from: H.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5877a = null;

        static {
                H.m0[] r0 = H.EnumC1176m0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                H.m0 r1 = H.EnumC1176m0.Visible     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                H.m0 r1 = H.EnumC1176m0.PreEnter     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                H.m0 r1 = H.EnumC1176m0.PostExit     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                H.C1185r0.a.f5877a = r0
                return
        }
    }

    public C1185r0(H.M0 r1, H.O0 r2) {
            r0 = this;
            r0.f5875a = r1
            r0.f5876b = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Float invoke(H.EnumC1176m0 r4) {
            r3 = this;
            H.m0 r4 = (H.EnumC1176m0) r4
            int[] r0 = H.C1185r0.a.f5877a
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 1
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r4 == r0) goto L33
            r0 = 2
            r2 = 0
            if (r4 == r0) goto L28
            r0 = 3
            if (r4 != r0) goto L22
            H.O0 r3 = r3.f5876b
            H.f1 r3 = r3.a()
            H.Q0 r3 = r3.f5792a
            if (r3 == 0) goto L33
        L20:
            r1 = r2
            goto L33
        L22:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L28:
            H.M0 r3 = r3.f5875a
            H.f1 r3 = r3.a()
            H.Q0 r3 = r3.f5792a
            if (r3 == 0) goto L33
            goto L20
        L33:
            java.lang.Float r3 = java.lang.Float.valueOf(r1)
            return r3
    }
}
