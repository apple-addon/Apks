package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface F {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final G f27975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final G f27976b;

        public a(G g10, G g11) {
            this.f27975a = g10;
            this.f27976b = g11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f27975a.equals(aVar.f27975a) && this.f27976b.equals(aVar.f27976b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f27976b.hashCode() + (this.f27975a.hashCode() * 31);
        }

        public final String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder("[");
            G g10 = this.f27975a;
            sb2.append(g10);
            G g11 = this.f27976b;
            if (g10.equals(g11)) {
                str = "";
            } else {
                str = ", " + g11;
            }
            return J3.B.a(sb2, str, "]");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f27977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f27978b;

        public b(long j10) {
            this(j10, 0L);
        }

        @Override // Z3.F
        public final long getDurationUs() {
            return this.f27977a;
        }

        @Override // Z3.F
        public final a getSeekPoints(long j10) {
            return this.f27978b;
        }

        @Override // Z3.F
        public final boolean isSeekable() {
            return false;
        }

        public b(long j10, long j11) {
            this.f27977a = j10;
            G g10 = j11 == 0 ? G.f27979c : new G(0L, j11);
            this.f27978b = new a(g10, g10);
        }
    }

    default boolean a() {
        return false;
    }

    long getDurationUs();

    a getSeekPoints(long j10);

    boolean isSeekable();
}
