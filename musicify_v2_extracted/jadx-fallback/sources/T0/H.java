package T0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum H extends java.lang.Enum<T0.H> implements T0.G {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ T0.H[] $VALUES = null;
    public static final T0.H Active = null;
    public static final T0.H ActiveParent = null;
    public static final T0.H Captured = null;
    public static final T0.H Inactive = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20684a = null;

        static {
                T0.H[] r0 = T0.H.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T0.H r1 = T0.H.Captured     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                T0.H r1 = T0.H.Active     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                T0.H r1 = T0.H.ActiveParent     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                T0.H r1 = T0.H.Inactive     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                T0.H.a.f20684a = r0
                return
        }
    }

    static {
            T0.H r0 = new T0.H
            java.lang.String r1 = "Active"
            r2 = 0
            r0.<init>(r1, r2)
            T0.H.Active = r0
            T0.H r1 = new T0.H
            java.lang.String r2 = "ActiveParent"
            r3 = 1
            r1.<init>(r2, r3)
            T0.H.ActiveParent = r1
            T0.H r2 = new T0.H
            java.lang.String r3 = "Captured"
            r4 = 2
            r2.<init>(r3, r4)
            T0.H.Captured = r2
            T0.H r3 = new T0.H
            java.lang.String r4 = "Inactive"
            r5 = 3
            r3.<init>(r4, r5)
            T0.H.Inactive = r3
            T0.H[] r0 = new T0.H[]{r0, r1, r2, r3}
            T0.H.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            T0.H.$ENTRIES = r0
            return
    }

    public H() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static T0.H valueOf(java.lang.String r1) {
            java.lang.Class<T0.H> r0 = T0.H.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            T0.H r1 = (T0.H) r1
            return r1
    }

    public static T0.H[] values() {
            T0.H[] r0 = T0.H.$VALUES
            java.lang.Object r0 = r0.clone()
            T0.H[] r0 = (T0.H[]) r0
            return r0
    }

    @Override // T0.G
    public final boolean a() {
            r2 = this;
            int[] r0 = T0.H.a.f20684a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L1d
            r1 = 2
            if (r2 == r1) goto L1d
            r0 = 3
            if (r2 == r0) goto L1b
            r0 = 4
            if (r2 != r0) goto L15
            goto L1b
        L15:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L1b:
            r2 = 0
            return r2
        L1d:
            return r0
    }

    @Override // T0.G
    public final boolean e() {
            r2 = this;
            int[] r0 = T0.H.a.f20684a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L1c
            r1 = 2
            if (r2 == r1) goto L1c
            r1 = 3
            if (r2 == r1) goto L1c
            r0 = 4
            if (r2 != r0) goto L16
            r2 = 0
            return r2
        L16:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L1c:
            return r0
    }
}
