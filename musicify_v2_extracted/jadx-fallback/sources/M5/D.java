package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"AddedAbstractMethod"})
public abstract class D {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<M5.D.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ M5.D.a[] $VALUES = null;
        public static final M5.D.a APPLIED_FOR_NEXT_RUN = null;
        public static final M5.D.a APPLIED_IMMEDIATELY = null;
        public static final M5.D.a NOT_APPLIED = null;

        static {
                M5.D$a r0 = new M5.D$a
                java.lang.String r1 = "NOT_APPLIED"
                r2 = 0
                r0.<init>(r1, r2)
                M5.D.a.NOT_APPLIED = r0
                M5.D$a r1 = new M5.D$a
                java.lang.String r2 = "APPLIED_IMMEDIATELY"
                r3 = 1
                r1.<init>(r2, r3)
                M5.D.a.APPLIED_IMMEDIATELY = r1
                M5.D$a r2 = new M5.D$a
                java.lang.String r3 = "APPLIED_FOR_NEXT_RUN"
                r4 = 2
                r2.<init>(r3, r4)
                M5.D.a.APPLIED_FOR_NEXT_RUN = r2
                M5.D$a[] r0 = new M5.D.a[]{r0, r1, r2}
                M5.D.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                M5.D.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static M5.D.a valueOf(java.lang.String r1) {
                java.lang.Class<M5.D$a> r0 = M5.D.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                M5.D$a r1 = (M5.D.a) r1
                return r1
        }

        public static M5.D.a[] values() {
                M5.D$a[] r0 = M5.D.a.$VALUES
                java.lang.Object r0 = r0.clone()
                M5.D$a[] r0 = (M5.D.a[]) r0
                return r0
        }
    }

    public final M5.v a(java.lang.String r2, M5.j r3, M5.u r4) {
            r1 = this;
            java.lang.String r0 = "uniqueWorkName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "existingWorkPolicy"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.List r4 = Bd.c.l(r4)
            M5.v r1 = r1.b(r2, r3, r4)
            return r1
    }

    public abstract M5.v b(java.lang.String r1, M5.j r2, java.util.List<M5.u> r3);
}
