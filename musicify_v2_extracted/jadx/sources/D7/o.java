package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f2721a = b.f2723a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final i f2722b;

        public a(i download) {
            kotlin.jvm.internal.l.g(download, "download");
            this.f2722b = download;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.l.c(this.f2722b, ((a) obj).f2722b);
        }

        public final int hashCode() {
            return this.f2722b.hashCode();
        }

        public final String toString() {
            return "Added(download=" + this.f2722b + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ b f2723a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f2724b = new a(i.c.f2699a);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f2725c = new a(i.f.f2702a);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f2726d = new a(i.b.f2698a);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f2727e = new a(i.e.f2701a);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f2728f = new a(i.a.f2697a);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f2729g = new a(i.d.f2700a);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f2730b = new c();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public final int hashCode() {
            return -588222378;
        }

        public final String toString() {
            return "NotInLibrary";
        }
    }
}
