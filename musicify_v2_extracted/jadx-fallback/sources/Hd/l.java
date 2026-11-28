package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends Hd.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f6273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f6274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ed.e f6275c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Hd.u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f6276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f6277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ed.e f6278c;

        public final Hd.l a() {
                r3 = this;
                java.lang.String r0 = r3.f6276a
                if (r0 != 0) goto L7
                java.lang.String r0 = " backendName"
                goto L9
            L7:
                java.lang.String r0 = ""
            L9:
                Ed.e r1 = r3.f6278c
                if (r1 != 0) goto L13
                java.lang.String r1 = " priority"
                java.lang.String r0 = r0.concat(r1)
            L13:
                boolean r1 = r0.isEmpty()
                if (r1 == 0) goto L25
                Hd.l r0 = new Hd.l
                java.lang.String r1 = r3.f6276a
                byte[] r2 = r3.f6277b
                Ed.e r3 = r3.f6278c
                r0.<init>(r1, r2, r3)
                return r0
            L25:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r1 = "Missing required properties:"
                java.lang.String r0 = r1.concat(r0)
                r3.<init>(r0)
                throw r3
        }

        public final Hd.l.a b(java.lang.String r1) {
                r0 = this;
                if (r1 == 0) goto L5
                r0.f6276a = r1
                return r0
            L5:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "Null backendName"
                r0.<init>(r1)
                throw r0
        }
    }

    public l(java.lang.String r1, byte[] r2, Ed.e r3) {
            r0 = this;
            r0.<init>()
            r0.f6273a = r1
            r0.f6274b = r2
            r0.f6275c = r3
            return
    }

    @Override // Hd.u
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f6273a
            return r0
    }

    @Override // Hd.u
    public final byte[] c() {
            r0 = this;
            byte[] r0 = r0.f6274b
            return r0
    }

    @Override // Hd.u
    public final Ed.e d() {
            r0 = this;
            Ed.e r0 = r0.f6275c
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L37
        L3:
            boolean r0 = r3 instanceof Hd.u
            if (r0 == 0) goto L39
            Hd.u r3 = (Hd.u) r3
            java.lang.String r0 = r3.b()
            java.lang.String r1 = r2.f6273a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L39
            boolean r0 = r3 instanceof Hd.l
            if (r0 == 0) goto L1f
            r0 = r3
            Hd.l r0 = (Hd.l) r0
            byte[] r0 = r0.f6274b
            goto L23
        L1f:
            byte[] r0 = r3.c()
        L23:
            byte[] r1 = r2.f6274b
            boolean r0 = java.util.Arrays.equals(r1, r0)
            if (r0 == 0) goto L39
            Ed.e r2 = r2.f6275c
            Ed.e r3 = r3.d()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L39
        L37:
            r2 = 1
            return r2
        L39:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f6273a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            byte[] r2 = r3.f6274b
            int r2 = java.util.Arrays.hashCode(r2)
            r0 = r0 ^ r2
            int r0 = r0 * r1
            Ed.e r3 = r3.f6275c
            int r3 = r3.hashCode()
            r3 = r3 ^ r0
            return r3
    }
}
