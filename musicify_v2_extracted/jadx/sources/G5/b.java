package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f5017b = new a("VERTICAL");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f5018c = new a("HORIZONTAL");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5019a;

        public a(String str) {
            this.f5019a = str;
        }

        public final String toString() {
            return this.f5019a;
        }
    }

    /* JADX INFO: renamed from: G5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0055b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0055b f5020b = new C0055b("FLAT");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0055b f5021c = new C0055b("HALF_OPENED");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5022a;

        public C0055b(String str) {
            this.f5022a = str;
        }

        public final String toString() {
            return this.f5022a;
        }
    }

    a a();

    C0055b getState();
}
