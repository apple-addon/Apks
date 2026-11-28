package p075d7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p075d7.a.EnumC0660a f56663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList<p075d7.b<? extends java.lang.Object>> f56664b;

    /* JADX INFO: renamed from: d7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0660a extends java.lang.Enum<p075d7.a.EnumC0660a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ p075d7.a.EnumC0660a[] $VALUES = null;
        public static final p075d7.a.EnumC0660a Initialized = null;
        public static final p075d7.a.EnumC0660a Initializing = null;
        public static final p075d7.a.EnumC0660a ShuttingDown = null;
        public static final p075d7.a.EnumC0660a Uninitialized = null;

        static {
                d7.a$a r0 = new d7.a$a
                java.lang.String r1 = "Uninitialized"
                r2 = 0
                r0.<init>(r1, r2)
                p075d7.a.EnumC0660a.Uninitialized = r0
                d7.a$a r1 = new d7.a$a
                java.lang.String r2 = "ShuttingDown"
                r3 = 1
                r1.<init>(r2, r3)
                p075d7.a.EnumC0660a.ShuttingDown = r1
                d7.a$a r2 = new d7.a$a
                java.lang.String r3 = "Initializing"
                r4 = 2
                r2.<init>(r3, r4)
                p075d7.a.EnumC0660a.Initializing = r2
                d7.a$a r3 = new d7.a$a
                java.lang.String r4 = "Initialized"
                r5 = 3
                r3.<init>(r4, r5)
                p075d7.a.EnumC0660a.Initialized = r3
                d7.a$a[] r0 = new p075d7.a.EnumC0660a[]{r0, r1, r2, r3}
                p075d7.a.EnumC0660a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                p075d7.a.EnumC0660a.$ENTRIES = r0
                return
        }

        public EnumC0660a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p075d7.a.EnumC0660a valueOf(java.lang.String r1) {
                java.lang.Class<d7.a$a> r0 = p075d7.a.EnumC0660a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                d7.a$a r1 = (p075d7.a.EnumC0660a) r1
                return r1
        }

        public static p075d7.a.EnumC0660a[] values() {
                d7.a$a[] r0 = p075d7.a.EnumC0660a.$VALUES
                java.lang.Object r0 = r0.clone()
                d7.a$a[] r0 = (p075d7.a.EnumC0660a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56665a = null;

        static {
                d7.a$a[] r0 = p075d7.a.EnumC0660a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                d7.a$a r1 = p075d7.a.EnumC0660a.Initializing     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                d7.a$a r1 = p075d7.a.EnumC0660a.Initialized     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                d7.a$a r1 = p075d7.a.EnumC0660a.Uninitialized     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                d7.a$a r1 = p075d7.a.EnumC0660a.ShuttingDown     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                d7.a.b.f56665a = r0
                return
        }
    }

    public a() {
            r4 = this;
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<d7.a> r1 = p075d7.a.class
            vi.d r0 = r0.b(r1)
            r0.i()
            d7.a$a r0 = p075d7.a.EnumC0660a.Uninitialized
            r4.f56663a = r0
            g7.e r0 = new g7.e
            r0.<init>()
            e7.a r1 = new e7.a
            r1.<init>()
            r2 = 2
            d7.b[] r2 = new p075d7.b[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r2[r0] = r1
            java.util.ArrayList r0 = p042bi.o.p(r2)
            r4.f56664b = r0
            return
    }
}
