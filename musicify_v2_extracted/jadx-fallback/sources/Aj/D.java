package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class D implements Aj.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f501a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Aj.D {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f502b;

        public a(int r3) {
                r2 = this;
                java.lang.String r0 = "must have at least "
                java.lang.String r1 = " value parameter"
                java.lang.StringBuilder r0 = J3.C1334e.c(r3, r0, r1)
                r1 = 1
                if (r3 <= r1) goto Le
                java.lang.String r1 = "s"
                goto L10
            Le:
                java.lang.String r1 = ""
            L10:
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r2.<init>(r0)
                r2.f502b = r3
                return
        }

        @Override // Aj.f
        public final boolean b(Pi.e r1) {
                r0 = this;
                java.util.List r1 = r1.g()
                int r1 = r1.size()
                int r0 = r0.f502b
                if (r1 < r0) goto Le
                r0 = 1
                return r0
            Le:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Aj.D {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f503b;

        public b() {
                r1 = this;
                java.lang.String r0 = "must have exactly 2 value parameters"
                r1.<init>(r0)
                r0 = 2
                r1.f503b = r0
                return
        }

        @Override // Aj.f
        public final boolean b(Pi.e r1) {
                r0 = this;
                java.util.List r1 = r1.g()
                int r1 = r1.size()
                int r0 = r0.f503b
                if (r1 != r0) goto Le
                r0 = 1
                return r0
            Le:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Aj.D {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Aj.D.c f504b = null;

        static {
                Aj.D$c r0 = new Aj.D$c
                java.lang.String r1 = "must have no value parameters"
                r0.<init>(r1)
                Aj.D.c.f504b = r0
                return
        }

        @Override // Aj.f
        public final boolean b(Pi.e r1) {
                r0 = this;
                java.util.List r0 = r1.g()
                boolean r0 = r0.isEmpty()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends Aj.D {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Aj.D.d f505b = null;

        static {
                Aj.D$d r0 = new Aj.D$d
                java.lang.String r1 = "must have a single value parameter"
                r0.<init>(r1)
                Aj.D.d.f505b = r0
                return
        }

        @Override // Aj.f
        public final boolean b(Pi.e r1) {
                r0 = this;
                java.util.List r0 = r1.g()
                int r0 = r0.size()
                r1 = 1
                if (r0 != r1) goto Lc
                return r1
            Lc:
                r0 = 0
                return r0
        }
    }

    public D(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f501a = r1
            return
    }

    @Override // Aj.f
    public final java.lang.String a(Pi.e r1) {
            r0 = this;
            java.lang.String r0 = Aj.f.a.a(r0, r1)
            return r0
    }

    @Override // Aj.f
    public final java.lang.String getDescription() {
            r0 = this;
            java.lang.String r0 = r0.f501a
            return r0
    }
}
