package p496yb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p496yb.b f85200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.LinkedHashMap f85201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f85202c;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<yb.d.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ yb.d.a[] $VALUES = null;
        public static final yb.d.a None = null;

        static {
                yb.d$a r0 = new yb.d$a
                java.lang.String r1 = "None"
                r2 = 0
                r0.<init>(r1, r2)
                yb.d.a.None = r0
                yb.d$a[] r0 = new yb.d.a[]{r0}
                yb.d.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                yb.d.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static yb.d.a valueOf(java.lang.String r1) {
                java.lang.Class<yb.d$a> r0 = yb.d.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                yb.d$a r1 = (yb.d.a) r1
                return r1
        }

        public static yb.d.a[] values() {
                yb.d$a[] r0 = yb.d.a.$VALUES
                java.lang.Object r0 = r0.clone()
                yb.d$a[] r0 = (yb.d.a[]) r0
                return r0
        }
    }

    public d() {
            r1 = this;
            r1.<init>()
            yb.d$a r0 = yb.d.a.None
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f85201b = r0
            return
    }
}
