package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G5.b.a f5017b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G5.b.a f5018c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f5019a;

        static {
                G5.b$a r0 = new G5.b$a
                java.lang.String r1 = "VERTICAL"
                r0.<init>(r1)
                G5.b.a.f5017b = r0
                G5.b$a r0 = new G5.b$a
                java.lang.String r1 = "HORIZONTAL"
                r0.<init>(r1)
                G5.b.a.f5018c = r0
                return
        }

        public a(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f5019a = r1
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.f5019a
                return r0
        }
    }

    /* JADX INFO: renamed from: G5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0055b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G5.b.C0055b f5020b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G5.b.C0055b f5021c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f5022a;

        static {
                G5.b$b r0 = new G5.b$b
                java.lang.String r1 = "FLAT"
                r0.<init>(r1)
                G5.b.C0055b.f5020b = r0
                G5.b$b r0 = new G5.b$b
                java.lang.String r1 = "HALF_OPENED"
                r0.<init>(r1)
                G5.b.C0055b.f5021c = r0
                return
        }

        public C0055b(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f5022a = r1
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.f5022a
                return r0
        }
    }

    G5.b.a a();

    G5.b.C0055b getState();
}
