package p279n9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: n9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0777a extends java.lang.Enum<p279n9.a.EnumC0777a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ p279n9.a.EnumC0777a[] $VALUES = null;
        public static final p279n9.a.EnumC0777a COMPLETE = null;
        public static final p279n9.a.EnumC0777a ERROR = null;

        static {
                n9.a$a r0 = new n9.a$a
                java.lang.String r1 = "COMPLETE"
                r2 = 0
                r0.<init>(r1, r2)
                p279n9.a.EnumC0777a.COMPLETE = r0
                n9.a$a r1 = new n9.a$a
                java.lang.String r2 = "ERROR"
                r3 = 1
                r1.<init>(r2, r3)
                p279n9.a.EnumC0777a.ERROR = r1
                n9.a$a[] r0 = new p279n9.a.EnumC0777a[]{r0, r1}
                p279n9.a.EnumC0777a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                p279n9.a.EnumC0777a.$ENTRIES = r0
                return
        }

        public EnumC0777a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p279n9.a.EnumC0777a valueOf(java.lang.String r1) {
                java.lang.Class<n9.a$a> r0 = p279n9.a.EnumC0777a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                n9.a$a r1 = (p279n9.a.EnumC0777a) r1
                return r1
        }

        public static p279n9.a.EnumC0777a[] values() {
                n9.a$a[] r0 = p279n9.a.EnumC0777a.$VALUES
                java.lang.Object r0 = r0.clone()
                n9.a$a[] r0 = (p279n9.a.EnumC0777a[]) r0
                return r0
        }
    }

    public a(p279n9.a.EnumC0777a r2) {
            r1 = this;
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            return
    }
}
