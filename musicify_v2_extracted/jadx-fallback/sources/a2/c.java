package a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends Z1.d {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Z1.f.c f28682n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f28683o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public p048c2.a f28684p0;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28685a = null;

        static {
                Z1.f$c[] r0 = Z1.f.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a2.c.a.f28685a = r0
                Z1.f$c r1 = Z1.f.c.LEFT     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = a2.c.a.f28685a     // Catch: java.lang.NoSuchFieldError -> L1d
                Z1.f$c r1 = Z1.f.c.START     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = a2.c.a.f28685a     // Catch: java.lang.NoSuchFieldError -> L28
                Z1.f$c r1 = Z1.f.c.RIGHT     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = a2.c.a.f28685a     // Catch: java.lang.NoSuchFieldError -> L33
                Z1.f$c r1 = Z1.f.c.END     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = a2.c.a.f28685a     // Catch: java.lang.NoSuchFieldError -> L3e
                Z1.f$c r1 = Z1.f.c.TOP     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = a2.c.a.f28685a     // Catch: java.lang.NoSuchFieldError -> L49
                Z1.f$c r1 = Z1.f.c.BOTTOM     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                return
        }
    }

    public c(Z1.f r2) {
            r1 = this;
            Z1.f$d r0 = Z1.f.d.BARRIER
            r1.<init>(r2, r0)
            return
    }

    @Override // Z1.d, Z1.a, Z1.e
    public final void apply() {
            r3 = this;
            r3.s()
            int[] r0 = a2.c.a.f28685a
            Z1.f$c r1 = r3.f28682n0
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 3
            if (r0 == r1) goto L1d
            r2 = 4
            if (r0 == r2) goto L1d
            r2 = 5
            if (r0 == r2) goto L1b
            r2 = 6
            if (r0 == r2) goto L1e
            r1 = 0
            goto L1e
        L1b:
            r1 = 2
            goto L1e
        L1d:
            r1 = 1
        L1e:
            c2.a r0 = r3.f28684p0
            r0.f36373x0 = r1
            int r3 = r3.f28683o0
            r0.f36375z0 = r3
            return
    }

    @Override // Z1.a
    public final Z1.a k(int r1) {
            r0 = this;
            r0.f28683o0 = r1
            return r0
    }

    @Override // Z1.a
    public final Z1.a l(java.lang.Float r2) {
            r1 = this;
            Z1.f r0 = r1.f27592k0
            int r2 = r0.c(r2)
            r1.f28683o0 = r2
            return r1
    }

    @Override // Z1.d
    public final p048c2.j s() {
            r1 = this;
            c2.a r0 = r1.f28684p0
            if (r0 != 0) goto Lb
            c2.a r0 = new c2.a
            r0.<init>()
            r1.f28684p0 = r0
        Lb:
            c2.a r1 = r1.f28684p0
            return r1
    }
}
