package p040bg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l<P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f36135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bg.l.a<P> f36136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Class<P> f36137c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<P> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final P f36138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f36139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p187ig.z f36140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p187ig.I f36141d;

        public a(java.lang.Object r1, byte[] r2, p187ig.z r3, p187ig.I r4) {
                r0 = this;
                r0.<init>()
                r0.f36138a = r1
                int r1 = r2.length
                byte[] r1 = java.util.Arrays.copyOf(r2, r1)
                r0.f36139b = r1
                r0.f36140c = r3
                r0.f36141d = r4
                return
        }

        public final byte[] a() {
                r1 = this;
                byte[] r1 = r1.f36139b
                if (r1 != 0) goto L6
                r1 = 0
                return r1
            L6:
                int r0 = r1.length
                byte[] r1 = java.util.Arrays.copyOf(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements java.lang.Comparable<bg.l.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f36142a;

        public b(byte[] r2) {
                r1 = this;
                r1.<init>()
                int r0 = r2.length
                byte[] r2 = java.util.Arrays.copyOf(r2, r0)
                r1.f36142a = r2
                return
        }

        @Override // java.lang.Comparable
        public final int compareTo(bg.l.b r5) {
                r4 = this;
                bg.l$b r5 = (bg.l.b) r5
                byte[] r4 = r4.f36142a
                int r0 = r4.length
                byte[] r1 = r5.f36142a
                int r2 = r1.length
                if (r0 == r2) goto Le
                int r4 = r4.length
                int r5 = r1.length
                int r4 = r4 - r5
                return r4
            Le:
                r0 = 0
                r1 = r0
            L10:
                int r2 = r4.length
                if (r1 >= r2) goto L20
                r2 = r4[r1]
                byte[] r3 = r5.f36142a
                r3 = r3[r1]
                if (r2 == r3) goto L1d
                int r2 = r2 - r3
                return r2
            L1d:
                int r1 = r1 + 1
                goto L10
            L20:
                return r0
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof bg.l.b
                if (r0 != 0) goto L6
                r1 = 0
                return r1
            L6:
                bg.l$b r2 = (bg.l.b) r2
                byte[] r1 = r1.f36142a
                byte[] r2 = r2.f36142a
                boolean r1 = java.util.Arrays.equals(r1, r2)
                return r1
        }

        public final int hashCode() {
                r0 = this;
                byte[] r0 = r0.f36142a
                int r0 = java.util.Arrays.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                byte[] r0 = r0.f36142a
                java.lang.String r0 = J2.a.f(r0)
                return r0
        }
    }

    public l(java.lang.Class<P> r2) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.f36135a = r0
            r1.f36137c = r2
            return
    }

    public final java.util.List<bg.l.a<P>> a(byte[] r2) {
            r1 = this;
            java.util.concurrent.ConcurrentHashMap r1 = r1.f36135a
            bg.l$b r0 = new bg.l$b
            r0.<init>(r2)
            java.lang.Object r1 = r1.get(r0)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L10
            return r1
        L10:
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            return r1
    }
}
