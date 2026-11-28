package O0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements O0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f14356b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements O0.c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f14357a;

        public a(float r1) {
                r0 = this;
                r0.<init>()
                r0.f14357a = r1
                return
        }

        @Override // O0.c.b
        public final int a(int r1, int r2, O1.n r3) {
                r0 = this;
                int r2 = r2 - r1
                float r1 = (float) r2
                r2 = 1073741824(0x40000000, float:2.0)
                float r1 = r1 / r2
                O1.n r2 = O1.n.Ltr
                float r0 = r0.f14357a
                if (r3 != r2) goto Lc
                goto Lf
            Lc:
                r2 = -1
                float r2 = (float) r2
                float r0 = r0 * r2
            Lf:
                r2 = 1
                float r2 = (float) r2
                float r2 = r2 + r0
                float r2 = r2 * r1
                int r0 = java.lang.Math.round(r2)
                return r0
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof O0.e.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                O0.e$a r4 = (O0.e.a) r4
                float r3 = r3.f14357a
                float r4 = r4.f14357a
                int r3 = java.lang.Float.compare(r3, r4)
                if (r3 == 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                float r0 = r0.f14357a
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Horizontal(bias="
                r0.<init>(r1)
                float r2 = r2.f14357a
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements O0.c.InterfaceC0144c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f14358a;

        public b(float r1) {
                r0 = this;
                r0.<init>()
                r0.f14358a = r1
                return
        }

        @Override // O0.c.InterfaceC0144c
        public final int a(int r1, int r2) {
                r0 = this;
                int r2 = r2 - r1
                float r1 = (float) r2
                r2 = 1073741824(0x40000000, float:2.0)
                float r1 = r1 / r2
                r2 = 1
                float r2 = (float) r2
                float r0 = r0.f14358a
                float r2 = r2 + r0
                float r2 = r2 * r1
                int r0 = java.lang.Math.round(r2)
                return r0
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof O0.e.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                O0.e$b r4 = (O0.e.b) r4
                float r3 = r3.f14358a
                float r4 = r4.f14358a
                int r3 = java.lang.Float.compare(r3, r4)
                if (r3 == 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                float r0 = r0.f14358a
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Vertical(bias="
                r0.<init>(r1)
                float r2 = r2.f14358a
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    public e(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f14355a = r1
            r0.f14356b = r2
            return
    }

    @Override // O0.c
    public final long a(long r6, long r8, O1.n r10) {
            r5 = this;
            r0 = 32
            long r1 = r8 >> r0
            int r1 = (int) r1
            long r2 = r6 >> r0
            int r2 = (int) r2
            int r1 = r1 - r2
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r3
            int r8 = (int) r8
            long r6 = r6 & r3
            int r6 = (int) r6
            int r8 = r8 - r6
            float r6 = (float) r8
            float r6 = r6 / r2
            O1.n r7 = O1.n.Ltr
            float r8 = r5.f14355a
            if (r10 != r7) goto L20
            goto L23
        L20:
            r7 = -1
            float r7 = (float) r7
            float r8 = r8 * r7
        L23:
            r7 = 1
            float r7 = (float) r7
            float r8 = r8 + r7
            float r8 = r8 * r1
            float r5 = r5.f14356b
            float r7 = r7 + r5
            float r7 = r7 * r6
            int r5 = java.lang.Math.round(r8)
            int r6 = java.lang.Math.round(r7)
            long r7 = (long) r5
            long r7 = r7 << r0
            long r5 = (long) r6
            long r5 = r5 & r3
            long r5 = r5 | r7
            return r5
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof O0.e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            O0.e r5 = (O0.e) r5
            float r1 = r5.f14355a
            float r3 = r4.f14355a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r4 = r4.f14356b
            float r5 = r5.f14356b
            int r4 = java.lang.Float.compare(r4, r5)
            if (r4 == 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f14355a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r1.f14356b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BiasAlignment(horizontalBias="
            r0.<init>(r1)
            float r1 = r2.f14355a
            r0.append(r1)
            java.lang.String r1 = ", verticalBias="
            r0.append(r1)
            float r2 = r2.f14356b
            r1 = 41
            java.lang.String r2 = H.C1151a.e(r0, r2, r1)
            return r2
    }
}
