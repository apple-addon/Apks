package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2950x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32874a;

    /* JADX INFO: renamed from: androidx.paging.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.paging.AbstractC2950x {
    }

    /* JADX INFO: renamed from: androidx.paging.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends androidx.paging.AbstractC2950x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final androidx.paging.AbstractC2950x.b f32875b = null;

        static {
                androidx.paging.x$b r0 = new androidx.paging.x$b
                r0.<init>()
                androidx.paging.AbstractC2950x.b.f32875b = r0
                return
        }

        public b() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.paging.AbstractC2950x.b
                if (r0 == 0) goto Le
                androidx.paging.x$b r2 = (androidx.paging.AbstractC2950x.b) r2
                boolean r2 = r2.f32874a
                boolean r1 = r1.f32874a
                if (r1 != r2) goto Le
                r1 = 1
                return r1
            Le:
                r1 = 0
                return r1
        }

        public final int hashCode() {
                r0 = this;
                boolean r0 = r0.f32874a
                int r0 = java.lang.Boolean.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Loading(endOfPaginationReached="
                r0.<init>(r1)
                boolean r2 = r2.f32874a
                r1 = 41
                java.lang.String r2 = I8.a.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: androidx.paging.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends androidx.paging.AbstractC2950x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final androidx.paging.AbstractC2950x.c f32876b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final androidx.paging.AbstractC2950x.c f32877c = null;

        static {
                androidx.paging.x$c r0 = new androidx.paging.x$c
                r1 = 1
                r0.<init>(r1)
                androidx.paging.AbstractC2950x.c.f32876b = r0
                androidx.paging.x$c r0 = new androidx.paging.x$c
                r1 = 0
                r0.<init>(r1)
                androidx.paging.AbstractC2950x.c.f32877c = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.paging.AbstractC2950x.c
                if (r0 == 0) goto Le
                androidx.paging.x$c r2 = (androidx.paging.AbstractC2950x.c) r2
                boolean r2 = r2.f32874a
                boolean r1 = r1.f32874a
                if (r1 != r2) goto Le
                r1 = 1
                return r1
            Le:
                r1 = 0
                return r1
        }

        public final int hashCode() {
                r0 = this;
                boolean r0 = r0.f32874a
                int r0 = java.lang.Boolean.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "NotLoading(endOfPaginationReached="
                r0.<init>(r1)
                boolean r2 = r2.f32874a
                r1 = 41
                java.lang.String r2 = I8.a.a(r0, r2, r1)
                return r2
        }
    }

    public AbstractC2950x(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f32874a = r1
            return
    }
}
