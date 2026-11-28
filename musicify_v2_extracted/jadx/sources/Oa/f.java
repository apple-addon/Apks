package Oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g f14901a;

        public a(g type) {
            kotlin.jvm.internal.l.g(type, "type");
            this.f14901a = type;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f14901a == ((a) obj).f14901a;
        }

        public final int hashCode() {
            return this.f14901a.hashCode();
        }

        public final String toString() {
            return "Available(type=" + this.f14901a + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f14902a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return -1595902609;
        }

        public final String toString() {
            return "Unavailable";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f14903a = new c();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public final int hashCode() {
            return 208777449;
        }

        public final String toString() {
            return "Unknown";
        }
    }
}
