package Lg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f11749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f11750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lg.g f11751c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Jg.b<Lg.h.a> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Lg.g f11752d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.HashMap f11753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.HashMap f11754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Lg.g f11755c;

        static {
                Lg.g r0 = new Lg.g
                r0.<init>()
                Lg.h.a.f11752d = r0
                return
        }

        public a() {
                r1 = this;
                r1.<init>()
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r1.f11753a = r0
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r1.f11754b = r0
                Lg.g r0 = Lg.h.a.f11752d
                r1.f11755c = r0
                return
        }

        @Override // Jg.b
        public final Jg.b a(java.lang.Class r2, Ig.d r3) {
                r1 = this;
                java.util.HashMap r0 = r1.f11753a
                r0.put(r2, r3)
                java.util.HashMap r3 = r1.f11754b
                r3.remove(r2)
                return r1
        }
    }

    public h(java.util.HashMap r1, java.util.HashMap r2, Lg.g r3) {
            r0 = this;
            r0.<init>()
            r0.f11749a = r1
            r0.f11750b = r2
            r0.f11751c = r3
            return
    }

    public final void a(java.lang.Object r4, java.io.OutputStream r5) throws java.io.IOException {
            r3 = this;
            Lg.f r0 = new Lg.f
            java.util.HashMap r1 = r3.f11750b
            java.util.HashMap r2 = r3.f11749a
            Lg.g r3 = r3.f11751c
            r0.<init>(r5, r2, r1, r3)
            if (r4 != 0) goto Le
            return
        Le:
            java.lang.Class r3 = r4.getClass()
            java.lang.Object r3 = r2.get(r3)
            Ig.d r3 = (Ig.d) r3
            if (r3 == 0) goto L1e
            r3.encode(r4, r0)
            return
        L1e:
            Ig.b r3 = new Ig.b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "No encoder for "
            r5.<init>(r0)
            java.lang.Class r4 = r4.getClass()
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.<init>(r4)
            throw r3
    }
}
