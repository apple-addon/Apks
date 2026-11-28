package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M5.v.a.c f12284a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final M5.v.a.b f12285b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: M5.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0114a extends M5.v.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.Throwable f12286a;

            public C0114a(java.lang.Throwable r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f12286a = r1
                    return
            }

            public final java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "FAILURE ("
                    r0.<init>(r1)
                    java.lang.Throwable r2 = r2.f12286a
                    java.lang.String r2 = r2.getMessage()
                    r0.append(r2)
                    java.lang.String r2 = ")"
                    r0.append(r2)
                    java.lang.String r2 = r0.toString()
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends M5.v.a {
            public final java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "IN_PROGRESS"
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends M5.v.a {
            public final java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "SUCCESS"
                    return r0
            }
        }
    }

    static {
            M5.v$a$c r0 = new M5.v$a$c
            r0.<init>()
            M5.v.f12284a = r0
            M5.v$a$b r0 = new M5.v$a$b
            r0.<init>()
            M5.v.f12285b = r0
            return
    }

    Zf.q<M5.v.a.c> getResult();
}
