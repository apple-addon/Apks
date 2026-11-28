package Y2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f26603a;

        public a(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f26603a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof Y2.c.a
                if (r0 == 0) goto L12
                Y2.c$a r2 = (Y2.c.a) r2
                java.lang.String r2 = r2.f26603a
                java.lang.String r1 = r1.f26603a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 == 0) goto L12
                r1 = 1
                return r1
            L12:
                r1 = 0
                return r1
        }

        public final int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.f26603a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.f26603a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> {
        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                boolean r0 = r1 instanceof Y2.c.b
                if (r0 == 0) goto Le
                Y2.c$b r1 = (Y2.c.b) r1
                r1.getClass()
                r1.getClass()
                r0 = 1
                return r0
            Le:
                r0 = 0
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public final java.lang.String toString() {
                r0 = this;
                r0 = 0
                throw r0
        }
    }

    public c() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract java.util.Map<Y2.c.a<? extends java.lang.Object>, java.lang.Object> a();
}
