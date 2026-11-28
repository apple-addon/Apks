package Ci;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.c f2184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f2185b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Ci.f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ci.f.a f2186c = null;

        static {
                Ci.f$a r0 = new Ci.f$a
                dj.c r1 = Bi.s.l
                java.lang.String r2 = "Function"
                r0.<init>(r1, r2)
                Ci.f.a.f2186c = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Ci.f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ci.f.b f2187c = null;

        static {
                Ci.f$b r0 = new Ci.f$b
                dj.c r1 = Bi.s.f1485i
                java.lang.String r2 = "KFunction"
                r0.<init>(r1, r2)
                Ci.f.b.f2187c = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Ci.f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ci.f.c f2188c = null;

        static {
                Ci.f$c r0 = new Ci.f$c
                dj.c r1 = Bi.s.f1485i
                java.lang.String r2 = "KSuspendFunction"
                r0.<init>(r1, r2)
                Ci.f.c.f2188c = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends Ci.f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Ci.f.d f2189c = null;

        static {
                Ci.f$d r0 = new Ci.f$d
                dj.c r1 = Bi.s.f1482f
                java.lang.String r2 = "SuspendFunction"
                r0.<init>(r1, r2)
                Ci.f.d.f2189c = r0
                return
        }
    }

    public f(p087dj.c r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "packageFqName"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f2184a = r2
            r1.f2185b = r3
            return
    }

    public final p087dj.f a(int r2) {
            r1 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r1.f2185b
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = r0.toString()
            dj.f r1 = p087dj.f.o(r1)
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            dj.c r1 = r2.f2184a
            r0.append(r1)
            r1 = 46
            r0.append(r1)
            java.lang.String r2 = r2.f2185b
            r1 = 78
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }
}
