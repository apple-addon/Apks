package K3;

/* JADX INFO: renamed from: K3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1604g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final K3.C1604g f10342d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10345c;

    /* JADX INFO: renamed from: K3.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f10347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f10348c;

        public final K3.C1604g a() {
                r1 = this;
                boolean r0 = r1.f10346a
                if (r0 != 0) goto L15
                boolean r0 = r1.f10347b
                if (r0 != 0) goto Ld
                boolean r0 = r1.f10348c
                if (r0 != 0) goto Ld
                goto L15
            Ld:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "Secondary offload attribute fields are true but primary isFormatSupported is false"
                r1.<init>(r0)
                throw r1
            L15:
                K3.g r0 = new K3.g
                r0.<init>(r1)
                return r0
        }
    }

    static {
            K3.g$a r0 = new K3.g$a
            r0.<init>()
            K3.g r0 = r0.a()
            K3.C1604g.f10342d = r0
            return
    }

    public C1604g(K3.C1604g.a r2) {
            r1 = this;
            r1.<init>()
            boolean r0 = r2.f10346a
            r1.f10343a = r0
            boolean r0 = r2.f10347b
            r1.f10344b = r0
            boolean r2 = r2.f10348c
            r1.f10345c = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L22
        L3:
            if (r3 == 0) goto L24
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<K3.g> r1 = K3.C1604g.class
            if (r1 == r0) goto Le
            goto L24
        Le:
            K3.g r3 = (K3.C1604g) r3
            boolean r0 = r2.f10343a
            boolean r1 = r3.f10343a
            if (r0 != r1) goto L24
            boolean r0 = r2.f10344b
            boolean r1 = r3.f10344b
            if (r0 != r1) goto L24
            boolean r2 = r2.f10345c
            boolean r3 = r3.f10345c
            if (r2 != r3) goto L24
        L22:
            r2 = 1
            return r2
        L24:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            boolean r0 = r2.f10343a
            int r0 = r0 << 2
            boolean r1 = r2.f10344b
            int r1 = r1 << 1
            int r0 = r0 + r1
            boolean r2 = r2.f10345c
            int r0 = r0 + r2
            return r0
    }
}
