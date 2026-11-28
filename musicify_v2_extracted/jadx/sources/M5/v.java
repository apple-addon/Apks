package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a.c f12284a = new a.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a.b f12285b = new a.b();

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: M5.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0114a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Throwable f12286a;

            public C0114a(Throwable th2) {
                this.f12286a = th2;
            }

            public final String toString() {
                return "FAILURE (" + this.f12286a.getMessage() + ")";
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends a {
            public final String toString() {
                return "IN_PROGRESS";
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends a {
            public final String toString() {
                return "SUCCESS";
            }
        }
    }

    Zf.q<a.c> getResult();
}
