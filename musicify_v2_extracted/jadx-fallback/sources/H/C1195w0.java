package H;

/* JADX INFO: renamed from: H.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1195w0 extends kotlin.jvm.internal.n implements p308oi.l<H.EnumC1176m0, V0.l0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V0.l0 f5897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H.M0 f5898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H.O0 f5899c;

    /* JADX INFO: renamed from: H.w0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5900a = null;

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
                H.C1195w0.a.f5900a = r0
                return
        }
    }

    public C1195w0(V0.l0 r1, H.M0 r2, H.O0 r3) {
            r0 = this;
            r0.f5897a = r1
            r0.f5898b = r2
            r0.f5899c = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final V0.l0 invoke(H.EnumC1176m0 r4) {
            r3 = this;
            H.m0 r4 = (H.EnumC1176m0) r4
            int[] r0 = H.C1195w0.a.f5900a
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 1
            if (r4 == r0) goto L5e
            H.M0 r0 = r3.f5898b
            r1 = 2
            r2 = 0
            H.O0 r3 = r3.f5899c
            if (r4 == r1) goto L3e
            r1 = 3
            if (r4 != r1) goto L38
            H.f1 r3 = r3.a()
            H.V0 r3 = r3.f5795d
            if (r3 == 0) goto L28
            V0.l0 r2 = new V0.l0
            long r3 = r3.f5704b
            r2.<init>(r3)
            goto L60
        L28:
            H.f1 r3 = r0.a()
            H.V0 r3 = r3.f5795d
            if (r3 == 0) goto L60
            V0.l0 r2 = new V0.l0
            long r3 = r3.f5704b
            r2.<init>(r3)
            goto L60
        L38:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L3e:
            H.f1 r4 = r0.a()
            H.V0 r4 = r4.f5795d
            if (r4 == 0) goto L4e
            V0.l0 r2 = new V0.l0
            long r3 = r4.f5704b
            r2.<init>(r3)
            goto L60
        L4e:
            H.f1 r3 = r3.a()
            H.V0 r3 = r3.f5795d
            if (r3 == 0) goto L60
            V0.l0 r2 = new V0.l0
            long r3 = r3.f5704b
            r2.<init>(r3)
            goto L60
        L5e:
            V0.l0 r2 = r3.f5897a
        L60:
            if (r2 == 0) goto L65
            long r3 = r2.f23290a
            goto L67
        L65:
            long r3 = V0.l0.f23288b
        L67:
            V0.l0 r0 = new V0.l0
            r0.<init>(r3)
            return r0
    }
}
