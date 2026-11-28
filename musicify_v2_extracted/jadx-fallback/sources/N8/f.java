package N8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f13260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f13261c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f13262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f13263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f13264c;

        public a() {
                r1 = this;
                r1.<init>()
                r0 = 1
                r1.f13263b = r0
                return
        }

        public final N8.f a() {
                r3 = this;
                N8.f r0 = new N8.f
                boolean r1 = r3.f13262a
                boolean r2 = r3.f13263b
                java.lang.String r3 = r3.f13264c
                r0.<init>(r3, r1, r2)
                return r0
        }
    }

    public f() {
            r3 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public f(java.lang.String r1, boolean r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f13259a = r2
            r0.f13260b = r3
            r0.f13261c = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L24
        L3:
            boolean r0 = r3 instanceof N8.f
            if (r0 != 0) goto L8
            goto L22
        L8:
            N8.f r3 = (N8.f) r3
            boolean r0 = r3.f13259a
            boolean r1 = r2.f13259a
            if (r1 == r0) goto L11
            goto L22
        L11:
            boolean r0 = r2.f13260b
            boolean r1 = r3.f13260b
            if (r0 == r1) goto L18
            goto L22
        L18:
            java.lang.String r2 = r2.f13261c
            java.lang.String r3 = r3.f13261c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L24
        L22:
            r2 = 0
            return r2
        L24:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f13259a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f13260b
            int r0 = F9.j.b(r0, r1, r2)
            java.lang.String r3 = r3.f13261c
            if (r3 != 0) goto L15
            r3 = 0
            goto L19
        L15:
            int r3 = r3.hashCode()
        L19:
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MetricPlayEntityCmd(isDeepLink="
            r0.<init>(r1)
            boolean r1 = r2.f13259a
            r0.append(r1)
            java.lang.String r1 = ", shouldLogPlayMetricEventInsidePlayerHelper="
            r0.append(r1)
            boolean r1 = r2.f13260b
            r0.append(r1)
            java.lang.String r1 = ", recommendationId="
            r0.append(r1)
            java.lang.String r2 = r2.f13261c
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
