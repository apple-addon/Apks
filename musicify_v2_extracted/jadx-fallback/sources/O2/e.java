package O2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f14422a;

        public a(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f14422a = r2
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof O2.e.a
                if (r0 == 0) goto Lf
                O2.e$a r2 = (O2.e.a) r2
                java.lang.String r2 = r2.f14422a
                java.lang.String r1 = r1.f14422a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                return r1
            Lf:
                r1 = 0
                return r1
        }

        public final int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.f14422a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.f14422a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> {
    }

    public e() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract java.util.Map<O2.e.a<?>, java.lang.Object> a();

    public abstract <T> boolean b(O2.e.a<T> r1);

    public abstract <T> T c(O2.e.a<T> r1);

    public final O2.a d() {
            r2 = this;
            O2.a r0 = new O2.a
            java.util.Map r2 = r2.a()
            java.util.LinkedHashMap r2 = p042bi.H.B(r2)
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    public final O2.a e() {
            r2 = this;
            O2.a r0 = new O2.a
            java.util.Map r2 = r2.a()
            java.util.LinkedHashMap r2 = p042bi.H.B(r2)
            r1 = 1
            r0.<init>(r2, r1)
            return r0
    }
}
