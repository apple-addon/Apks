package Dj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Dj.f.a f2990a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "NULL_VALUE"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Throwable f2991a;

        public b(java.lang.Throwable r1) {
                r0 = this;
                r0.<init>()
                r0.f2991a = r1
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.Throwable r0 = r0.f2991a
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            Dj.f$a r0 = new Dj.f$a
            r0.<init>()
            Dj.f.f2990a = r0
            return
    }

    public static void a(java.lang.Object r1) {
            boolean r0 = r1 instanceof Dj.f.b
            if (r0 != 0) goto L5
            return
        L5:
            Dj.f$b r1 = (Dj.f.b) r1
            java.lang.Throwable r1 = r1.f2991a
            throw r1
    }
}
