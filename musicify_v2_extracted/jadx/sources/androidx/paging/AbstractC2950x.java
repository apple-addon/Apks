package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2950x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32874a;

    /* JADX INFO: renamed from: androidx.paging.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2950x {
    }

    /* JADX INFO: renamed from: androidx.paging.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC2950x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f32875b = new b();

        public b() {
            super(false);
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f32874a == ((b) obj).f32874a;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f32874a);
        }

        public final String toString() {
            return I8.a.a(new StringBuilder("Loading(endOfPaginationReached="), this.f32874a, ')');
        }
    }

    /* JADX INFO: renamed from: androidx.paging.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC2950x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f32876b = new c(true);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f32877c = new c(false);

        public final boolean equals(Object obj) {
            if (obj instanceof c) {
                return this.f32874a == ((c) obj).f32874a;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f32874a);
        }

        public final String toString() {
            return I8.a.a(new StringBuilder("NotLoading(endOfPaginationReached="), this.f32874a, ')');
        }
    }

    public AbstractC2950x(boolean z10) {
        this.f32874a = z10;
    }
}
