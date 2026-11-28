package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface t {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements t {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            ((a) obj).getClass();
            return true;
        }

        public final int hashCode() {
            return 0;
        }

        public final String toString() {
            return "Artwork(url=null)";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements t {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            ((b) obj).getClass();
            return true;
        }

        public final int hashCode() {
            return Integer.hashCode(0);
        }

        public final String toString() {
            return "ChartPosition(value=0)";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Integer f2745a;

        public c(Integer num) {
            this.f2745a = num;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && kotlin.jvm.internal.l.c(this.f2745a, ((c) obj).f2745a);
        }

        public final int hashCode() {
            Integer num = this.f2745a;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public final String toString() {
            return "TrackNumber(value=" + this.f2745a + ")";
        }
    }
}
