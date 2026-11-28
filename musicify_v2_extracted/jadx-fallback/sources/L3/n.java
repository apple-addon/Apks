package L3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements z3.z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f11543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f11544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<L3.n.a> f11545c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11547b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f11548c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f11549d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f11550e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f11551f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final java.lang.String f11552g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.lang.String f11553h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final java.lang.String f11554i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f11555j;

        public a(int r1, int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10) {
                r0 = this;
                r0.<init>()
                r0.f11546a = r1
                r0.f11547b = r2
                r0.f11548c = r3
                r0.f11549d = r4
                r0.f11550e = r5
                r0.f11551f = r6
                r0.f11552g = r7
                r0.f11553h = r8
                r0.f11554i = r9
                r0.f11555j = r10
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L6b
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<L3.n$a> r3 = L3.n.a.class
                if (r3 == r2) goto L10
                goto L6b
            L10:
                L3.n$a r5 = (L3.n.a) r5
                int r2 = r4.f11546a
                int r3 = r5.f11546a
                if (r2 != r3) goto L6b
                int r2 = r4.f11547b
                int r3 = r5.f11547b
                if (r2 != r3) goto L6b
                java.lang.String r2 = r4.f11548c
                java.lang.String r3 = r5.f11548c
                boolean r2 = android.text.TextUtils.equals(r2, r3)
                if (r2 == 0) goto L6b
                java.lang.String r2 = r4.f11549d
                java.lang.String r3 = r5.f11549d
                boolean r2 = android.text.TextUtils.equals(r2, r3)
                if (r2 == 0) goto L6b
                java.lang.String r2 = r4.f11550e
                java.lang.String r3 = r5.f11550e
                boolean r2 = android.text.TextUtils.equals(r2, r3)
                if (r2 == 0) goto L6b
                java.lang.String r2 = r4.f11551f
                java.lang.String r3 = r5.f11551f
                boolean r2 = android.text.TextUtils.equals(r2, r3)
                if (r2 == 0) goto L6b
                java.lang.String r2 = r4.f11552g
                java.lang.String r3 = r5.f11552g
                boolean r2 = android.text.TextUtils.equals(r2, r3)
                if (r2 == 0) goto L6b
                java.lang.String r2 = r4.f11553h
                java.lang.String r3 = r5.f11553h
                boolean r2 = android.text.TextUtils.equals(r2, r3)
                if (r2 == 0) goto L6b
                java.lang.String r2 = r4.f11554i
                java.lang.String r3 = r5.f11554i
                boolean r2 = android.text.TextUtils.equals(r2, r3)
                if (r2 == 0) goto L6b
                int r4 = r4.f11555j
                int r5 = r5.f11555j
                if (r4 != r5) goto L6b
                return r0
            L6b:
                return r1
        }

        public final int hashCode() {
                r3 = this;
                int r0 = r3.f11546a
                int r0 = r0 * 31
                int r1 = r3.f11547b
                int r0 = r0 + r1
                int r0 = r0 * 31
                r1 = 0
                java.lang.String r2 = r3.f11548c
                if (r2 == 0) goto L13
                int r2 = r2.hashCode()
                goto L14
            L13:
                r2 = r1
            L14:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.String r2 = r3.f11549d
                if (r2 == 0) goto L20
                int r2 = r2.hashCode()
                goto L21
            L20:
                r2 = r1
            L21:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.String r2 = r3.f11550e
                if (r2 == 0) goto L2d
                int r2 = r2.hashCode()
                goto L2e
            L2d:
                r2 = r1
            L2e:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.String r2 = r3.f11551f
                if (r2 == 0) goto L3a
                int r2 = r2.hashCode()
                goto L3b
            L3a:
                r2 = r1
            L3b:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.String r2 = r3.f11552g
                if (r2 == 0) goto L47
                int r2 = r2.hashCode()
                goto L48
            L47:
                r2 = r1
            L48:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.String r2 = r3.f11553h
                if (r2 == 0) goto L54
                int r2 = r2.hashCode()
                goto L55
            L54:
                r2 = r1
            L55:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.String r2 = r3.f11554i
                if (r2 == 0) goto L60
                int r1 = r2.hashCode()
            L60:
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r3 = r3.f11555j
                int r0 = r0 + r3
                return r0
        }
    }

    public n(java.lang.String r1, java.lang.String r2, java.util.List<L3.n.a> r3) {
            r0 = this;
            r0.<init>()
            r0.f11543a = r1
            r0.f11544b = r2
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r3)
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            r0.f11545c = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L31
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<L3.n> r3 = L3.n.class
            if (r3 == r2) goto L10
            goto L31
        L10:
            L3.n r5 = (L3.n) r5
            java.lang.String r2 = r4.f11543a
            java.lang.String r3 = r5.f11543a
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L31
            java.lang.String r2 = r4.f11544b
            java.lang.String r3 = r5.f11544b
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L31
            java.util.List<L3.n$a> r4 = r4.f11545c
            java.util.List<L3.n$a> r5 = r5.f11545c
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L31
            return r0
        L31:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.String r1 = r3.f11543a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            java.lang.String r2 = r3.f11544b
            if (r2 == 0) goto L15
            int r0 = r2.hashCode()
        L15:
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.util.List<L3.n$a> r3 = r3.f11545c
            int r3 = r3.hashCode()
            int r3 = r3 + r1
            return r3
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HlsTrackMetadataEntry"
            r0.<init>(r1)
            java.lang.String r1 = r4.f11543a
            if (r1 == 0) goto L1c
            java.lang.String r2 = " ["
            java.lang.String r3 = ", "
            java.lang.StringBuilder r1 = H.C1151a.h(r2, r1, r3)
            java.lang.String r4 = r4.f11544b
            java.lang.String r2 = "]"
            java.lang.String r4 = J3.B.a(r1, r4, r2)
            goto L1e
        L1c:
            java.lang.String r4 = ""
        L1e:
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
