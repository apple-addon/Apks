package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0.D.a f67497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p0.D.a f67498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f67499c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K1.g f67500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f67501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f67502c;

        public a(K1.g r1, int r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.f67500a = r1
                r0.f67501b = r2
                r0.f67502c = r3
                return
        }

        public final boolean equals(java.lang.Object r6) {
                r5 = this;
                r0 = 1
                if (r5 != r6) goto L4
                return r0
            L4:
                boolean r1 = r6 instanceof p0.D.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                p0.D$a r6 = (p0.D.a) r6
                K1.g r1 = r6.f67500a
                K1.g r3 = r5.f67500a
                if (r3 == r1) goto L13
                return r2
            L13:
                int r1 = r5.f67501b
                int r3 = r6.f67501b
                if (r1 == r3) goto L1a
                return r2
            L1a:
                long r3 = r5.f67502c
                long r5 = r6.f67502c
                int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r5 == 0) goto L23
                return r2
            L23:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                K1.g r0 = r3.f67500a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.f67501b
                int r0 = I.W.a(r2, r0, r1)
                long r1 = r3.f67502c
                int r3 = java.lang.Long.hashCode(r1)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AnchorInfo(direction="
                r0.<init>(r1)
                K1.g r1 = r3.f67500a
                r0.append(r1)
                java.lang.String r1 = ", offset="
                r0.append(r1)
                int r1 = r3.f67501b
                r0.append(r1)
                java.lang.String r1 = ", selectableId="
                r0.append(r1)
                long r1 = r3.f67502c
                r0.append(r1)
                r3 = 41
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    public D(p0.D.a r1, p0.D.a r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f67497a = r1
            r0.f67498b = r2
            r0.f67499c = r3
            return
    }

    public static p311p0.D a(p311p0.D r1, p0.D.a r2, p0.D.a r3, boolean r4, int r5) {
            r0 = r5 & 1
            if (r0 == 0) goto L6
            p0.D$a r2 = r1.f67497a
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lc
            p0.D$a r3 = r1.f67498b
        Lc:
            r1.getClass()
            p0.D r1 = new p0.D
            r1.<init>(r2, r3, r4)
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p311p0.D
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            p0.D r5 = (p311p0.D) r5
            p0.D$a r1 = r5.f67497a
            p0.D$a r3 = r4.f67497a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            p0.D$a r1 = r4.f67498b
            p0.D$a r3 = r5.f67498b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r4 = r4.f67499c
            boolean r5 = r5.f67499c
            if (r4 == r5) goto L29
            return r2
        L29:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            p0.D$a r0 = r2.f67497a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            p0.D$a r1 = r2.f67498b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            boolean r2 = r2.f67499c
            int r2 = java.lang.Boolean.hashCode(r2)
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Selection(start="
            r0.<init>(r1)
            p0.D$a r1 = r2.f67497a
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            p0.D$a r1 = r2.f67498b
            r0.append(r1)
            java.lang.String r1 = ", handlesCrossed="
            r0.append(r1)
            boolean r2 = r2.f67499c
            r1 = 41
            java.lang.String r2 = I8.a.a(r0, r2, r1)
            return r2
    }
}
