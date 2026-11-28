package p516zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum f extends java.lang.Enum<p516zb.f> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p516zb.f[] $VALUES = null;
    public static final p516zb.f Begin = null;
    public static final p516zb.f Download = null;
    public static final p516zb.f Renew = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87322a = null;

        static {
                zb.f[] r0 = p516zb.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                zb.f r1 = p516zb.f.Begin     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                zb.f r1 = p516zb.f.Download     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                zb.f r1 = p516zb.f.Renew     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                zb.f.a.f87322a = r0
                return
        }
    }

    static {
            zb.f r0 = new zb.f
            java.lang.String r1 = "Begin"
            r2 = 0
            r0.<init>(r1, r2)
            p516zb.f.Begin = r0
            zb.f r1 = new zb.f
            java.lang.String r2 = "Download"
            r3 = 1
            r1.<init>(r2, r3)
            p516zb.f.Download = r1
            zb.f r2 = new zb.f
            java.lang.String r3 = "Renew"
            r4 = 2
            r2.<init>(r3, r4)
            p516zb.f.Renew = r2
            zb.f[] r0 = new p516zb.f[]{r0, r1, r2}
            p516zb.f.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p516zb.f.$ENTRIES = r0
            return
    }

    public f() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p516zb.f valueOf(java.lang.String r1) {
            java.lang.Class<zb.f> r0 = p516zb.f.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            zb.f r1 = (p516zb.f) r1
            return r1
    }

    public static p516zb.f[] values() {
            zb.f[] r0 = p516zb.f.$VALUES
            java.lang.Object r0 = r0.clone()
            zb.f[] r0 = (p516zb.f[]) r0
            return r0
    }
}
