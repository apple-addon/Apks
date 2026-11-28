package p458wc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface b {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a();

        void b(p458wc.b.EnumC0873b r1, p458wc.b.EnumC0873b r2);

        void c(byte[] r1);

        void d(p458wc.a[] r1);
    }

    /* JADX INFO: renamed from: wc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0873b extends java.lang.Enum<p458wc.b.EnumC0873b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ p458wc.b.EnumC0873b[] $VALUES = null;
        public static final p458wc.b.EnumC0873b CONNECTED = null;
        public static final p458wc.b.EnumC0873b CONNECTING = null;
        public static final p458wc.b.EnumC0873b ERROR = null;
        public static final p458wc.b.EnumC0873b IDLE = null;
        public static final p458wc.b.EnumC0873b INITIALIZED = null;
        public static final p458wc.b.EnumC0873b INITIALIZING = null;

        static {
                wc.b$b r0 = new wc.b$b
                java.lang.String r1 = "IDLE"
                r2 = 0
                r0.<init>(r1, r2)
                p458wc.b.EnumC0873b.IDLE = r0
                wc.b$b r1 = new wc.b$b
                java.lang.String r2 = "INITIALIZING"
                r3 = 1
                r1.<init>(r2, r3)
                p458wc.b.EnumC0873b.INITIALIZING = r1
                wc.b$b r2 = new wc.b$b
                java.lang.String r3 = "INITIALIZED"
                r4 = 2
                r2.<init>(r3, r4)
                p458wc.b.EnumC0873b.INITIALIZED = r2
                wc.b$b r3 = new wc.b$b
                java.lang.String r4 = "CONNECTING"
                r5 = 3
                r3.<init>(r4, r5)
                p458wc.b.EnumC0873b.CONNECTING = r3
                wc.b$b r4 = new wc.b$b
                java.lang.String r5 = "CONNECTED"
                r6 = 4
                r4.<init>(r5, r6)
                p458wc.b.EnumC0873b.CONNECTED = r4
                wc.b$b r5 = new wc.b$b
                java.lang.String r6 = "ERROR"
                r7 = 5
                r5.<init>(r6, r7)
                p458wc.b.EnumC0873b.ERROR = r5
                wc.b$b[] r0 = new p458wc.b.EnumC0873b[]{r0, r1, r2, r3, r4, r5}
                p458wc.b.EnumC0873b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                p458wc.b.EnumC0873b.$ENTRIES = r0
                return
        }

        public EnumC0873b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p458wc.b.EnumC0873b valueOf(java.lang.String r1) {
                java.lang.Class<wc.b$b> r0 = p458wc.b.EnumC0873b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                wc.b$b r1 = (p458wc.b.EnumC0873b) r1
                return r1
        }

        public static p458wc.b.EnumC0873b[] values() {
                wc.b$b[] r0 = p458wc.b.EnumC0873b.$VALUES
                java.lang.Object r0 = r0.clone()
                wc.b$b[] r0 = (p458wc.b.EnumC0873b[]) r0
                return r0
        }
    }

    void a(byte[] r1);

    void b(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4);

    void c();

    void d(wc.b.a r1);

    p458wc.b.EnumC0873b state();
}
