package Dj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2990a = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public final String toString() {
            return "NULL_VALUE";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f2991a;

        public b(Throwable th2) {
            this.f2991a = th2;
        }

        public final String toString() {
            return this.f2991a.toString();
        }
    }

    public static void a(Object obj) throws Throwable {
        if (obj instanceof b) {
            throw ((b) obj).f2991a;
        }
    }
}
