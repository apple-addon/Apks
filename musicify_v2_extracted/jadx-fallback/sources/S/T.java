package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p020ai.InterfaceC2824d
public abstract class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.T.a f18668a;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<S.T.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ S.T.a[] $VALUES = null;
        public static final S.T.a Clip = null;
        public static final S.T.a ExpandIndicator = null;
        public static final S.T.a ExpandOrCollapseIndicator = null;
        public static final S.T.a Visible = null;

        static {
                S.T$a r0 = new S.T$a
                java.lang.String r1 = "Visible"
                r2 = 0
                r0.<init>(r1, r2)
                S.T.a.Visible = r0
                S.T$a r1 = new S.T$a
                java.lang.String r2 = "Clip"
                r3 = 1
                r1.<init>(r2, r3)
                S.T.a.Clip = r1
                S.T$a r2 = new S.T$a
                java.lang.String r3 = "ExpandIndicator"
                r4 = 2
                r2.<init>(r3, r4)
                S.T.a.ExpandIndicator = r2
                S.T$a r3 = new S.T$a
                java.lang.String r4 = "ExpandOrCollapseIndicator"
                r5 = 3
                r3.<init>(r4, r5)
                S.T.a.ExpandOrCollapseIndicator = r3
                S.T$a[] r0 = new S.T.a[]{r0, r1, r2, r3}
                S.T.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                S.T.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static S.T.a valueOf(java.lang.String r1) {
                java.lang.Class<S.T$a> r0 = S.T.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                S.T$a r1 = (S.T.a) r1
                return r1
        }

        public static S.T.a[] values() {
                S.T$a[] r0 = S.T.a.$VALUES
                java.lang.Object r0 = r0.clone()
                S.T$a[] r0 = (S.T.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18669a = null;

        static {
                S.T$a[] r0 = S.T.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                S.T$a r1 = S.T.a.ExpandIndicator     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                S.T$a r1 = S.T.a.ExpandOrCollapseIndicator     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                S.T.b.f18669a = r0
                return
        }
    }

    public T(S.T.a r1) {
            r0 = this;
            r0.<init>()
            r0.f18668a = r1
            return
    }
}
