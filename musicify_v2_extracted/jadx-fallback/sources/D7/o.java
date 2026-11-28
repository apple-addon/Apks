package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D7.o.b f2721a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements D7.o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final D7.i f2722b;

        public a(D7.i r2) {
                r1 = this;
                java.lang.String r0 = "download"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f2722b = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof D7.o.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                D7.o$a r4 = (D7.o.a) r4
                D7.i r3 = r3.f2722b
                D7.i r4 = r4.f2722b
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                D7.i r0 = r0.f2722b
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Added(download="
                r0.<init>(r1)
                D7.i r2 = r2.f2722b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ D7.o.b f2723a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final D7.o.a f2724b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final D7.o.a f2725c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final D7.o.a f2726d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final D7.o.a f2727e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final D7.o.a f2728f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final D7.o.a f2729g = null;

        static {
                D7.o$b r0 = new D7.o$b
                r0.<init>()
                D7.o.b.f2723a = r0
                D7.o$a r0 = new D7.o$a
                D7.i$c r1 = D7.i.c.f2699a
                r0.<init>(r1)
                D7.o.b.f2724b = r0
                D7.o$a r0 = new D7.o$a
                D7.i$f r1 = D7.i.f.f2702a
                r0.<init>(r1)
                D7.o.b.f2725c = r0
                D7.o$a r0 = new D7.o$a
                D7.i$b r1 = D7.i.b.f2698a
                r0.<init>(r1)
                D7.o.b.f2726d = r0
                D7.o$a r0 = new D7.o$a
                D7.i$e r1 = D7.i.e.f2701a
                r0.<init>(r1)
                D7.o.b.f2727e = r0
                D7.o$a r0 = new D7.o$a
                D7.i$a r1 = D7.i.a.f2697a
                r0.<init>(r1)
                D7.o.b.f2728f = r0
                D7.o$a r0 = new D7.o$a
                D7.i$d r1 = D7.i.d.f2700a
                r0.<init>(r1)
                D7.o.b.f2729g = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements D7.o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final D7.o.c f2730b = null;

        static {
                D7.o$c r0 = new D7.o$c
                r0.<init>()
                D7.o.c.f2730b = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof D7.o.c
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = -588222378(0xffffffffdcf07056, float:-5.4142007E17)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "NotInLibrary"
                return r0
        }
    }

    static {
            D7.o$b r0 = D7.o.b.f2723a
            D7.o.f2721a = r0
            return
    }
}
