package p019ah;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface c {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<ah.c.a> {
        private static final /* synthetic */ ah.c.a[] $VALUES = null;
        public static final ah.c.a CRASHLYTICS = null;
        public static final ah.c.a MATT_SAYS_HI = null;
        public static final ah.c.a PERFORMANCE = null;

        static {
                ah.c$a r0 = new ah.c$a
                java.lang.String r1 = "CRASHLYTICS"
                r2 = 0
                r0.<init>(r1, r2)
                ah.c.a.CRASHLYTICS = r0
                ah.c$a r1 = new ah.c$a
                java.lang.String r2 = "PERFORMANCE"
                r3 = 1
                r1.<init>(r2, r3)
                ah.c.a.PERFORMANCE = r1
                ah.c$a r2 = new ah.c$a
                java.lang.String r3 = "MATT_SAYS_HI"
                r4 = 2
                r2.<init>(r3, r4)
                ah.c.a.MATT_SAYS_HI = r2
                ah.c$a[] r0 = new ah.c.a[]{r0, r1, r2}
                ah.c.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static ah.c.a valueOf(java.lang.String r1) {
                java.lang.Class<ah.c$a> r0 = ah.c.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                ah.c$a r1 = (ah.c.a) r1
                return r1
        }

        public static ah.c.a[] values() {
                ah.c$a[] r0 = ah.c.a.$VALUES
                java.lang.Object r0 = r0.clone()
                ah.c$a[] r0 = (ah.c.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f29088a;

        public b(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f29088a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof ah.c.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                ah.c$b r4 = (ah.c.b) r4
                java.lang.String r3 = r3.f29088a
                java.lang.String r4 = r4.f29088a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.f29088a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "SessionDetails(sessionId="
                r0.<init>(r1)
                java.lang.String r2 = r2.f29088a
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    boolean a();

    ah.c.a b();

    void c(ah.c.b r1);
}
