package p245le;

/* JADX INFO: renamed from: le.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5403h<L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p403te.a f64423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile java.lang.Object f64424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile p245le.C5403h.a f64425c;

    /* JADX INFO: renamed from: le.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f64426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f64427b;

        public a(L r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f64426a = r1
                r0.f64427b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof p245le.C5403h.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                le.h$a r5 = (p245le.C5403h.a) r5
                java.lang.Object r1 = r5.f64426a
                java.lang.Object r3 = r4.f64426a
                if (r3 != r1) goto L1d
                java.lang.String r4 = r4.f64427b
                java.lang.String r5 = r5.f64427b
                boolean r4 = r4.equals(r5)
                if (r4 == 0) goto L1d
                return r0
            L1d:
                return r2
        }

        public final int hashCode() {
                r1 = this;
                java.lang.Object r0 = r1.f64426a
                int r0 = java.lang.System.identityHashCode(r0)
                int r0 = r0 * 31
                java.lang.String r1 = r1.f64427b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }
    }

    /* JADX INFO: renamed from: le.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<L> {
        void a(L r1);
    }

    public C5403h(android.os.Looper r2, L r3, java.lang.String r4) {
            r1 = this;
            r1.<init>()
            te.a r0 = new te.a
            r0.<init>(r2)
            r1.f64423a = r0
            java.lang.String r2 = "Listener must not be null"
            p283ne.C5538m.i(r3, r2)
            r1.f64424b = r3
            le.h$a r2 = new le.h$a
            p283ne.C5538m.e(r4)
            r2.<init>(r3, r4)
            r1.f64425c = r2
            return
    }
}
