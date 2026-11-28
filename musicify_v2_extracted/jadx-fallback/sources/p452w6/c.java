package p452w6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w6.c.a f80338a;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<w6.c.a> {
        private static final /* synthetic */ w6.c.a[] $VALUES = null;
        public static final w6.c.a ENTITY_CHANGE_EVENT = null;
        public static final w6.c.a FORCE_REFRESH = null;
        public static final w6.c.a REVISION_NUMBER_UPDATE = null;
        private static w6.c.a[] allValues;
        private final int eventType;

        static {
                w6.c$a r0 = new w6.c$a
                java.lang.String r1 = "REVISION_NUMBER_UPDATE"
                r2 = 0
                r0.<init>(r1, r2, r2)
                w6.c.a.REVISION_NUMBER_UPDATE = r0
                w6.c$a r1 = new w6.c$a
                java.lang.String r2 = "ENTITY_CHANGE_EVENT"
                r3 = 1
                r1.<init>(r2, r3, r3)
                w6.c.a.ENTITY_CHANGE_EVENT = r1
                w6.c$a r2 = new w6.c$a
                java.lang.String r3 = "FORCE_REFRESH"
                r4 = 2
                r2.<init>(r3, r4, r4)
                w6.c.a.FORCE_REFRESH = r2
                w6.c$a[] r0 = new w6.c.a[]{r0, r1, r2}
                w6.c.a.$VALUES = r0
                w6.c$a[] r0 = values()
                w6.c.a.allValues = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.eventType = r3
                return
        }

        public static w6.c.a a(int r1) {
                w6.c$a[] r0 = w6.c.a.allValues
                r1 = r0[r1]
                return r1
        }

        public static w6.c.a valueOf(java.lang.String r1) {
                java.lang.Class<w6.c$a> r0 = w6.c.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                w6.c$a r1 = (w6.c.a) r1
                return r1
        }

        public static w6.c.a[] values() {
                w6.c$a[] r0 = w6.c.a.$VALUES
                java.lang.Object r0 = r0.clone()
                w6.c$a[] r0 = (w6.c.a[]) r0
                return r0
        }
    }

    public c(w6.c.a r1) {
            r0 = this;
            r0.<init>()
            r0.f80338a = r1
            return
    }
}
