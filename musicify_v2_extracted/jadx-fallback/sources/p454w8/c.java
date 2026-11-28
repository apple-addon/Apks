package p454w8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w8.c.a f80572a;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<w8.c.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ w8.c.a[] $VALUES = null;
        public static final w8.c.a CANCEL = null;
        public static final w8.c.a CANCELALL = null;
        public static final w8.c.a ENQUEUE = null;
        public static final w8.c.a PAUSE = null;
        public static final w8.c.a RESUME = null;
        public static final w8.c.a START = null;
        public static final w8.c.a STOP = null;

        static {
                w8.c$a r0 = new w8.c$a
                java.lang.String r1 = "ENQUEUE"
                r2 = 0
                r0.<init>(r1, r2)
                w8.c.a.ENQUEUE = r0
                w8.c$a r1 = new w8.c$a
                java.lang.String r2 = "PAUSE"
                r3 = 1
                r1.<init>(r2, r3)
                w8.c.a.PAUSE = r1
                w8.c$a r2 = new w8.c$a
                java.lang.String r3 = "RESUME"
                r4 = 2
                r2.<init>(r3, r4)
                w8.c.a.RESUME = r2
                w8.c$a r3 = new w8.c$a
                java.lang.String r4 = "STOP"
                r5 = 3
                r3.<init>(r4, r5)
                w8.c.a.STOP = r3
                w8.c$a r4 = new w8.c$a
                java.lang.String r5 = "START"
                r6 = 4
                r4.<init>(r5, r6)
                w8.c.a.START = r4
                w8.c$a r5 = new w8.c$a
                java.lang.String r6 = "CANCEL"
                r7 = 5
                r5.<init>(r6, r7)
                w8.c.a.CANCEL = r5
                w8.c$a r6 = new w8.c$a
                java.lang.String r7 = "CANCELALL"
                r8 = 6
                r6.<init>(r7, r8)
                w8.c.a.CANCELALL = r6
                w8.c$a[] r0 = new w8.c.a[]{r0, r1, r2, r3, r4, r5, r6}
                w8.c.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                w8.c.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static w8.c.a valueOf(java.lang.String r1) {
                java.lang.Class<w8.c$a> r0 = w8.c.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                w8.c$a r1 = (w8.c.a) r1
                return r1
        }

        public static w8.c.a[] values() {
                w8.c$a[] r0 = w8.c.a.$VALUES
                java.lang.Object r0 = r0.clone()
                w8.c$a[] r0 = (w8.c.a[]) r0
                return r0
        }
    }

    public c(w8.c.a r2) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f80572a = r2
            return
    }
}
