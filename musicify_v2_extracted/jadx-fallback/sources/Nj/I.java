package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum I extends java.lang.Enum<Nj.I> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Nj.I[] $VALUES = null;
    public static final Nj.I ATOMIC = null;
    public static final Nj.I DEFAULT = null;
    public static final Nj.I LAZY = null;
    public static final Nj.I UNDISPATCHED = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13567a = null;

        static {
                Nj.I[] r0 = Nj.I.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Nj.I r1 = Nj.I.DEFAULT     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Nj.I r1 = Nj.I.ATOMIC     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Nj.I r1 = Nj.I.UNDISPATCHED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Nj.I r1 = Nj.I.LAZY     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                Nj.I.a.f13567a = r0
                return
        }
    }

    static {
            Nj.I r0 = new Nj.I
            java.lang.String r1 = "DEFAULT"
            r2 = 0
            r0.<init>(r1, r2)
            Nj.I.DEFAULT = r0
            Nj.I r1 = new Nj.I
            java.lang.String r2 = "LAZY"
            r3 = 1
            r1.<init>(r2, r3)
            Nj.I.LAZY = r1
            Nj.I r2 = new Nj.I
            java.lang.String r3 = "ATOMIC"
            r4 = 2
            r2.<init>(r3, r4)
            Nj.I.ATOMIC = r2
            Nj.I r3 = new Nj.I
            java.lang.String r4 = "UNDISPATCHED"
            r5 = 3
            r3.<init>(r4, r5)
            Nj.I.UNDISPATCHED = r3
            Nj.I[] r0 = new Nj.I[]{r0, r1, r2, r3}
            Nj.I.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Nj.I.$ENTRIES = r0
            return
    }

    public I() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Nj.I valueOf(java.lang.String r1) {
            java.lang.Class<Nj.I> r0 = Nj.I.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Nj.I r1 = (Nj.I) r1
            return r1
    }

    public static Nj.I[] values() {
            Nj.I[] r0 = Nj.I.$VALUES
            java.lang.Object r0 = r0.clone()
            Nj.I[] r0 = (Nj.I[]) r0
            return r0
    }
}
