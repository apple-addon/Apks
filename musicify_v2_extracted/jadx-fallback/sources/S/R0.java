package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S.R0.b f18659a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements S.R0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f18660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f18661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f18662d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f18663e;

        public a() {
                r6 = this;
                r0 = 0
                float r1 = (float) r0
                float r2 = (float) r0
                float r3 = (float) r0
                float r4 = (float) r0
                r6.<init>()
                r6.f18660b = r1
                r6.f18661c = r2
                r6.f18662d = r3
                r6.f18663e = r4
                r6 = 0
                int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                r5 = 1
                if (r1 < 0) goto L18
                r1 = r5
                goto L19
            L18:
                r1 = r0
            L19:
                int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r2 < 0) goto L1f
                r2 = r5
                goto L20
            L1f:
                r2 = r0
            L20:
                r1 = r1 & r2
                int r2 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                if (r2 < 0) goto L27
                r2 = r5
                goto L28
            L27:
                r2 = r0
            L28:
                r1 = r1 & r2
                int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r6 < 0) goto L2e
                r0 = r5
            L2e:
                r6 = r1 & r0
                if (r6 != 0) goto L37
                java.lang.String r6 = "Padding must be non-negative"
                T.a.a(r6)
            L37:
                return
        }

        @Override // S.R0
        public final float a() {
                r0 = this;
                float r0 = r0.f18663e
                return r0
        }

        @Override // S.R0
        public final float b(O1.n r1) {
                r0 = this;
                float r0 = r0.f18662d
                return r0
        }

        @Override // S.R0
        public final float c(O1.n r1) {
                r0 = this;
                float r0 = r0.f18660b
                return r0
        }

        @Override // S.R0
        public final float d() {
                r0 = this;
                float r0 = r0.f18661c
                return r0
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof S.R0.a
                if (r0 != 0) goto L5
                goto L31
            L5:
                S.R0$a r3 = (S.R0.a) r3
                float r0 = r3.f18660b
                float r1 = r2.f18660b
                boolean r0 = O1.f.e(r1, r0)
                if (r0 == 0) goto L31
                float r0 = r2.f18661c
                float r1 = r3.f18661c
                boolean r0 = O1.f.e(r0, r1)
                if (r0 == 0) goto L31
                float r0 = r2.f18662d
                float r1 = r3.f18662d
                boolean r0 = O1.f.e(r0, r1)
                if (r0 == 0) goto L31
                float r2 = r2.f18663e
                float r3 = r3.f18663e
                boolean r2 = O1.f.e(r2, r3)
                if (r2 == 0) goto L31
                r2 = 1
                return r2
            L31:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f18660b
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                float r2 = r3.f18661c
                int r0 = F9.g.b(r2, r0, r1)
                float r2 = r3.f18662d
                int r0 = F9.g.b(r2, r0, r1)
                float r3 = r3.f18663e
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PaddingValues.Absolute(left="
                r0.<init>(r1)
                float r1 = r3.f18660b
                java.lang.String r2 = ", top="
                J3.C1358q.e(r1, r2, r0)
                float r1 = r3.f18661c
                java.lang.String r2 = ", right="
                J3.C1358q.e(r1, r2, r0)
                float r1 = r3.f18662d
                java.lang.String r2 = ", bottom="
                J3.C1358q.e(r1, r2, r0)
                float r3 = r3.f18663e
                java.lang.String r3 = O1.f.g(r3)
                r0.append(r3)
                r3 = 41
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ S.R0.b f18664a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final S.R0.a f18665b = null;

        static {
                S.R0$b r0 = new S.R0$b
                r0.<init>()
                S.R0.b.f18664a = r0
                S.R0$a r0 = new S.R0$a
                r0.<init>()
                S.R0.b.f18665b = r0
                return
        }
    }

    static {
            S.R0$b r0 = S.R0.b.f18664a
            S.R0.f18659a = r0
            return
    }

    float a();

    float b(O1.n r1);

    float c(O1.n r1);

    float d();
}
