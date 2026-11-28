package p268mh;

/* JADX INFO: renamed from: mh.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC5519p {

    /* JADX INFO: renamed from: mh.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC5519p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f65593a = new a();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public final int hashCode() {
            return 861328510;
        }

        public final String toString() {
            return "Auto";
        }
    }

    /* JADX INFO: renamed from: mh.p$b */
    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class b implements InterfaceC5519p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f65594a;

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return Float.compare(this.f65594a, ((b) obj).f65594a) == 0;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.f65594a);
        }

        public final String toString() {
            return "Fixed(scale=" + this.f65594a + ")";
        }
    }

    /* JADX INFO: renamed from: mh.p$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC5519p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f65595a = new c();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public final int hashCode() {
            return 861709831;
        }

        public final String toString() {
            return "None";
        }
    }
}
