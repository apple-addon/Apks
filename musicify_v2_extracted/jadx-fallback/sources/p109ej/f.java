package p109ej;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f57370b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map<ej.f.a, ej.h.f<?, ?>> f57371a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p109ej.p f57372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57373b;

        public a(int r1, p109ej.p r2) {
                r0 = this;
                r0.<init>()
                r0.f57372a = r2
                r0.f57373b = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof ej.f.a
                if (r0 != 0) goto L5
                goto L15
            L5:
                ej.f$a r3 = (ej.f.a) r3
                ej.p r0 = r3.f57372a
                ej.p r1 = r2.f57372a
                if (r1 != r0) goto L15
                int r2 = r2.f57373b
                int r3 = r3.f57373b
                if (r2 != r3) goto L15
                r2 = 1
                return r2
            L15:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r2 = this;
                ej.p r0 = r2.f57372a
                int r0 = java.lang.System.identityHashCode(r0)
                r1 = 65535(0xffff, float:9.1834E-41)
                int r0 = r0 * r1
                int r2 = r2.f57373b
                int r0 = r0 + r2
                return r0
        }
    }

    static {
            ej.f r0 = new ej.f
            r1 = 0
            r0.<init>(r1)
            return
    }

    public f() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f57371a = r0
            return
    }

    public f(int r1) {
            r0 = this;
            r0.<init>()
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.f57371a = r1
            return
    }

    public final void a(ej.h.f<?, ?> r4) {
            r3 = this;
            ej.f$a r0 = new ej.f$a
            ej.h$d r1 = r4.f57390a
            ej.h$e r2 = r4.f57393d
            int r2 = r2.f57387a
            r0.<init>(r2, r1)
            java.util.Map<ej.f$a, ej.h$f<?, ?>> r3 = r3.f57371a
            r3.put(r0, r4)
            return
    }
}
