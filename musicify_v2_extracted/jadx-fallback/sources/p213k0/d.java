package p213k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k0.d.a f61742a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ k0.d.a f61743a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final k0.d.b f61744b = null;

        static {
                k0.d$a r0 = new k0.d$a
                r0.<init>()
                k0.d.a.f61743a = r0
                k0.d$b r0 = new k0.d$b
                r1 = 0
                r0.<init>(r1)
                k0.d.a.f61744b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p213k0.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61746c;

        public b() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public b(int r1) {
                r0 = this;
                r0.<init>()
                r1 = 1
                r0.f61745b = r1
                r1 = 2147483647(0x7fffffff, float:NaN)
                r0.f61746c = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L20
            L3:
                if (r3 != 0) goto L6
                goto L1e
            L6:
                java.lang.Class r0 = r3.getClass()
                java.lang.Class<k0.d$b> r1 = k0.d.b.class
                if (r1 == r0) goto Lf
                goto L1e
            Lf:
                k0.d$b r3 = (k0.d.b) r3
                int r0 = r2.f61745b
                int r1 = r3.f61745b
                if (r0 == r1) goto L18
                goto L1e
            L18:
                int r2 = r2.f61746c
                int r3 = r3.f61746c
                if (r2 == r3) goto L20
            L1e:
                r2 = 0
                return r2
            L20:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r1 = this;
                int r0 = r1.f61745b
                int r0 = r0 * 31
                int r1 = r1.f61746c
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MultiLine(minHeightInLines="
                r0.<init>(r1)
                int r1 = r2.f61745b
                r0.append(r1)
                java.lang.String r1 = ", maxHeightInLines="
                r0.append(r1)
                int r2 = r2.f61746c
                r1 = 41
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p213k0.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final k0.d.c f61747b = null;

        static {
                k0.d$c r0 = new k0.d$c
                r0.<init>()
                k0.d.c.f61747b = r0
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "TextFieldLineLimits.SingleLine"
                return r0
        }
    }

    static {
            k0.d$a r0 = k0.d.a.f61743a
            p213k0.d.f61742a = r0
            return
    }
}
