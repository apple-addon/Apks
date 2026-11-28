package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface k1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements k1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f27794a = new a();

        public final String toString() {
            return "SizeMode.Exact";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements k1 {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!b.class.equals(obj != null ? obj.getClass() : null)) {
                return false;
            }
            kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type androidx.glance.appwidget.SizeMode.Responsive");
            return true;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            return "SizeMode.Responsive(sizes=null)";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements k1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f27795a = new c();

        public final String toString() {
            return "SizeMode.Single";
        }
    }
}
