package H;

/* JADX INFO: renamed from: H.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1191u0 extends kotlin.jvm.internal.n implements p308oi.l<H.EnumC1176m0, java.lang.Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H.M0 f5889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H.O0 f5890b;

    /* JADX INFO: renamed from: H.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5891a = null;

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
                H.C1191u0.a.f5891a = r0
                return
        }
    }

    public C1191u0(H.M0 r1, H.O0 r2) {
            r0 = this;
            r0.f5889a = r1
            r0.f5890b = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Float invoke(H.EnumC1176m0 r3) {
            r2 = this;
            H.m0 r3 = (H.EnumC1176m0) r3
            int[] r0 = H.C1191u0.a.f5891a
            int r3 = r3.ordinal()
            r3 = r0[r3]
            r0 = 1
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r3 == r0) goto L34
            r0 = 2
            if (r3 == r0) goto L28
            r0 = 3
            if (r3 != r0) goto L22
            H.O0 r2 = r2.f5890b
            H.f1 r2 = r2.a()
            H.V0 r2 = r2.f5795d
            if (r2 == 0) goto L34
            float r1 = r2.f5703a
            goto L34
        L22:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L28:
            H.M0 r2 = r2.f5889a
            H.f1 r2 = r2.a()
            H.V0 r2 = r2.f5795d
            if (r2 == 0) goto L34
            float r1 = r2.f5703a
        L34:
            java.lang.Float r2 = java.lang.Float.valueOf(r1)
            return r2
    }
}
