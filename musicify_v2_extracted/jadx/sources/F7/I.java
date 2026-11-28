package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface I {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3983a = new a();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public final int hashCode() {
            return 1008806257;
        }

        public final String toString() {
            return "Container";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3984a;

        public b(String id2) {
            kotlin.jvm.internal.l.g(id2, "id");
            this.f3984a = id2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && kotlin.jvm.internal.l.c(this.f3984a, ((b) obj).f3984a);
        }

        public final int hashCode() {
            return this.f3984a.hashCode();
        }

        public final String toString() {
            return J3.B.a(new StringBuilder("Track(id="), this.f3984a, ")");
        }
    }
}
