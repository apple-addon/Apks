package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final K1.n f9887c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final K1.n f9888d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9890b;

    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9891a;

        public /* synthetic */ a(int r1) {
                r0 = this;
                r0.<init>()
                r0.f9891a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof K1.n.a
                if (r0 != 0) goto L5
                goto Ld
            L5:
                K1.n$a r2 = (K1.n.a) r2
                int r2 = r2.f9891a
                int r1 = r1.f9891a
                if (r1 == r2) goto Lf
            Ld:
                r1 = 0
                return r1
            Lf:
                r1 = 1
                return r1
        }

        public final int hashCode() {
                r0 = this;
                int r0 = r0.f9891a
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r1 = this;
                r0 = 1
                int r1 = r1.f9891a
                if (r1 != r0) goto L8
                java.lang.String r1 = "Linearity.Linear"
                return r1
            L8:
                r0 = 2
                if (r1 != r0) goto Le
                java.lang.String r1 = "Linearity.FontHinting"
                return r1
            Le:
                r0 = 3
                if (r1 != r0) goto L14
                java.lang.String r1 = "Linearity.None"
                return r1
            L14:
                java.lang.String r1 = "Invalid"
                return r1
        }
    }

    static {
            K1.n r0 = new K1.n
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            K1.n.f9887c = r0
            K1.n r0 = new K1.n
            r1 = 1
            r0.<init>(r1, r1)
            K1.n.f9888d = r0
            return
    }

    public n(int r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f9889a = r1
            r0.f9890b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof K1.n
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K1.n r5 = (K1.n) r5
            int r1 = r5.f9889a
            int r3 = r4.f9889a
            if (r3 != r1) goto L1a
            boolean r4 = r4.f9890b
            boolean r5 = r5.f9890b
            if (r4 == r5) goto L19
            return r2
        L19:
            return r0
        L1a:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f9889a
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            boolean r1 = r1.f9890b
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r1 = this;
            K1.n r0 = K1.n.f9887c
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "TextMotion.Static"
            return r1
        Lb:
            K1.n r0 = K1.n.f9888d
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L16
            java.lang.String r1 = "TextMotion.Animated"
            return r1
        L16:
            java.lang.String r1 = "Invalid"
            return r1
    }
}
