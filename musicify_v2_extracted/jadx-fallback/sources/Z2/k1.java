package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface k1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Z2.k1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Z2.k1.a f27794a = null;

        static {
                Z2.k1$a r0 = new Z2.k1$a
                r0.<init>()
                Z2.k1.a.f27794a = r0
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "SizeMode.Exact"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Z2.k1 {
        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                r0 = 1
                if (r2 != r3) goto L4
                return r0
            L4:
                if (r3 == 0) goto Lb
                java.lang.Class r2 = r3.getClass()
                goto Lc
            Lb:
                r2 = 0
            Lc:
                java.lang.Class<Z2.k1$b> r1 = Z2.k1.b.class
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L16
                r2 = 0
                return r2
            L16:
                java.lang.String r2 = "null cannot be cast to non-null type androidx.glance.appwidget.SizeMode.Responsive"
                kotlin.jvm.internal.l.e(r3, r2)
                Z2.k1$b r3 = (Z2.k1.b) r3
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "SizeMode.Responsive(sizes=null)"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Z2.k1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Z2.k1.c f27795a = null;

        static {
                Z2.k1$c r0 = new Z2.k1$c
                r0.<init>()
                Z2.k1.c.f27795a = r0
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "SizeMode.Single"
                return r0
        }
    }
}
