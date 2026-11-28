package p294o4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements z3.z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f66840a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f66841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f66842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f66843c;

        public a(int r2, long r3, long r5) {
                r1 = this;
                r1.<init>()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L9
                r0 = 1
                goto La
            L9:
                r0 = 0
            La:
                F3.m.n(r0)
                r1.f66841a = r3
                r1.f66842b = r5
                r1.f66843c = r2
                return
        }

        public final boolean equals(java.lang.Object r7) {
                r6 = this;
                r0 = 1
                if (r6 != r7) goto L4
                return r0
            L4:
                r1 = 0
                if (r7 == 0) goto L29
                java.lang.Class r2 = r7.getClass()
                java.lang.Class<o4.b$a> r3 = o4.b.a.class
                if (r3 == r2) goto L10
                goto L29
            L10:
                o4.b$a r7 = (o4.b.a) r7
                long r2 = r6.f66841a
                long r4 = r7.f66841a
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L29
                long r2 = r6.f66842b
                long r4 = r7.f66842b
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L29
                int r6 = r6.f66843c
                int r7 = r7.f66843c
                if (r6 != r7) goto L29
                return r0
            L29:
                return r1
        }

        public final int hashCode() {
                r3 = this;
                long r0 = r3.f66841a
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                long r1 = r3.f66842b
                java.lang.Long r1 = java.lang.Long.valueOf(r1)
                int r3 = r3.f66843c
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r3}
                int r3 = java.util.Objects.hash(r3)
                return r3
        }

        public final java.lang.String toString() {
                r3 = this;
                int r0 = C3.d0.f1720a
                java.util.Locale r0 = java.util.Locale.US
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Segment: startTimeMs="
                r0.<init>(r1)
                long r1 = r3.f66841a
                r0.append(r1)
                java.lang.String r1 = ", endTimeMs="
                r0.append(r1)
                long r1 = r3.f66842b
                r0.append(r1)
                java.lang.String r1 = ", speedDivisor="
                r0.append(r1)
                int r3 = r3.f66843c
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    public b(java.util.ArrayList r7) {
            r6 = this;
            r6.<init>()
            r6.f66840a = r7
            boolean r6 = r7.isEmpty()
            r0 = 1
            r1 = 0
            if (r6 == 0) goto Le
            goto L36
        Le:
            java.lang.Object r6 = r7.get(r1)
            o4.b$a r6 = (o4.b.a) r6
            long r2 = r6.f66842b
            r6 = r0
        L17:
            int r4 = r7.size()
            if (r6 >= r4) goto L36
            java.lang.Object r4 = r7.get(r6)
            o4.b$a r4 = (o4.b.a) r4
            long r4 = r4.f66841a
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L2b
            r1 = r0
            goto L36
        L2b:
            java.lang.Object r2 = r7.get(r6)
            o4.b$a r2 = (o4.b.a) r2
            long r2 = r2.f66842b
            int r6 = r6 + 1
            goto L17
        L36:
            r6 = r1 ^ 1
            F3.m.n(r6)
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 == 0) goto L1a
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<o4.b> r1 = p294o4.b.class
            if (r1 == r0) goto Lf
            goto L1a
        Lf:
            o4.b r3 = (p294o4.b) r3
            java.util.ArrayList r2 = r2.f66840a
            java.util.ArrayList r3 = r3.f66840a
            boolean r2 = r2.equals(r3)
            return r2
        L1a:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.util.ArrayList r0 = r0.f66840a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SlowMotion: segments="
            r0.<init>(r1)
            java.util.ArrayList r2 = r2.f66840a
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
