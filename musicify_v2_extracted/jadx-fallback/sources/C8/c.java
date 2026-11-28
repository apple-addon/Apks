package C8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C8.c.a f1924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H8.b f1925b;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<C8.c.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ C8.c.a[] $VALUES = null;
        public static final C8.c.a DOWNLOADING_STARTED = null;
        public static final C8.c.a DOWNLOADS_CANCELED = null;
        public static final C8.c.a DOWNLOADS_RESTARTED = null;
        public static final C8.c.a DOWNLOADS_STOPPED = null;
        public static final C8.c.a DOWNLOAD_CANCELED = null;
        public static final C8.c.a DOWNLOAD_COMPLETE = null;
        public static final C8.c.a DOWNLOAD_PAUSED = null;
        public static final C8.c.a DOWNLOAD_PREPARED = null;
        public static final C8.c.a DOWNLOAD_PROGRESS = null;
        public static final C8.c.a DOWNLOAD_RESUMED = null;
        public static final C8.c.a ERROR = null;
        public static final C8.c.a NONE = null;

        static {
                C8.c$a r0 = new C8.c$a
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2)
                C8.c.a.NONE = r0
                C8.c$a r1 = new C8.c$a
                java.lang.String r2 = "DOWNLOAD_PREPARED"
                r3 = 1
                r1.<init>(r2, r3)
                C8.c.a.DOWNLOAD_PREPARED = r1
                C8.c$a r2 = new C8.c$a
                java.lang.String r3 = "DOWNLOADING_STARTED"
                r4 = 2
                r2.<init>(r3, r4)
                C8.c.a.DOWNLOADING_STARTED = r2
                C8.c$a r3 = new C8.c$a
                java.lang.String r4 = "DOWNLOAD_PROGRESS"
                r5 = 3
                r3.<init>(r4, r5)
                C8.c.a.DOWNLOAD_PROGRESS = r3
                C8.c$a r4 = new C8.c$a
                java.lang.String r5 = "DOWNLOAD_COMPLETE"
                r6 = 4
                r4.<init>(r5, r6)
                C8.c.a.DOWNLOAD_COMPLETE = r4
                C8.c$a r5 = new C8.c$a
                java.lang.String r6 = "DOWNLOAD_CANCELED"
                r7 = 5
                r5.<init>(r6, r7)
                C8.c.a.DOWNLOAD_CANCELED = r5
                C8.c$a r6 = new C8.c$a
                java.lang.String r7 = "DOWNLOADS_CANCELED"
                r8 = 6
                r6.<init>(r7, r8)
                C8.c.a.DOWNLOADS_CANCELED = r6
                C8.c$a r7 = new C8.c$a
                java.lang.String r8 = "DOWNLOAD_PAUSED"
                r9 = 7
                r7.<init>(r8, r9)
                C8.c.a.DOWNLOAD_PAUSED = r7
                C8.c$a r8 = new C8.c$a
                java.lang.String r9 = "DOWNLOAD_RESUMED"
                r10 = 8
                r8.<init>(r9, r10)
                C8.c.a.DOWNLOAD_RESUMED = r8
                C8.c$a r9 = new C8.c$a
                java.lang.String r10 = "DOWNLOADS_RESTARTED"
                r11 = 9
                r9.<init>(r10, r11)
                C8.c.a.DOWNLOADS_RESTARTED = r9
                C8.c$a r10 = new C8.c$a
                java.lang.String r11 = "DOWNLOADS_STOPPED"
                r12 = 10
                r10.<init>(r11, r12)
                C8.c.a.DOWNLOADS_STOPPED = r10
                C8.c$a r11 = new C8.c$a
                java.lang.String r12 = "ERROR"
                r13 = 11
                r11.<init>(r12, r13)
                C8.c.a.ERROR = r11
                C8.c$a[] r0 = new C8.c.a[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
                C8.c.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                C8.c.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static C8.c.a valueOf(java.lang.String r1) {
                java.lang.Class<C8.c$a> r0 = C8.c.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                C8.c$a r1 = (C8.c.a) r1
                return r1
        }

        public static C8.c.a[] values() {
                C8.c$a[] r0 = C8.c.a.$VALUES
                java.lang.Object r0 = r0.clone()
                C8.c$a[] r0 = (C8.c.a[]) r0
                return r0
        }
    }

    public c(C8.c.a r2, H8.b r3) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f1924a = r2
            r1.f1925b = r3
            return
    }
}
