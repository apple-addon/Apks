package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements G5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F5.b f5023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G5.c.a f5024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G5.b.C0055b f5025c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G5.c.a f5026b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G5.c.a f5027c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f5028a;

        static {
                G5.c$a r0 = new G5.c$a
                java.lang.String r1 = "FOLD"
                r0.<init>(r1)
                G5.c.a.f5026b = r0
                G5.c$a r0 = new G5.c$a
                java.lang.String r1 = "HINGE"
                r0.<init>(r1)
                G5.c.a.f5027c = r0
                return
        }

        public a(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f5028a = r1
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.f5028a
                return r0
        }
    }

    public c(F5.b r1, G5.c.a r2, G5.b.C0055b r3) {
            r0 = this;
            r0.<init>()
            r0.f5023a = r1
            r0.f5024b = r2
            r0.f5025c = r3
            int r0 = r1.b()
            if (r0 != 0) goto L1e
            int r0 = r1.a()
            if (r0 == 0) goto L16
            goto L1e
        L16:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Bounds must be non zero"
            r0.<init>(r1)
            throw r0
        L1e:
            int r0 = r1.f3877a
            if (r0 == 0) goto L2f
            int r0 = r1.f3878b
            if (r0 != 0) goto L27
            goto L2f
        L27:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Bounding rectangle must start at the top or left window edge for folding features"
            r0.<init>(r1)
            throw r0
        L2f:
            return
    }

    @Override // G5.b
    public final G5.b.a a() {
            r1 = this;
            F5.b r1 = r1.f5023a
            int r0 = r1.b()
            int r1 = r1.a()
            if (r0 <= r1) goto Lf
            G5.b$a r1 = G5.b.a.f5018c
            return r1
        Lf:
            G5.b$a r1 = G5.b.a.f5017b
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            if (r5 == 0) goto Lb
            java.lang.Class r1 = r5.getClass()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            java.lang.Class<G5.c> r2 = G5.c.class
            boolean r1 = r2.equals(r1)
            r2 = 0
            if (r1 != 0) goto L16
            return r2
        L16:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature"
            kotlin.jvm.internal.l.e(r5, r1)
            G5.c r5 = (G5.c) r5
            F5.b r1 = r4.f5023a
            F5.b r3 = r5.f5023a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L28
            return r2
        L28:
            G5.c$a r1 = r4.f5024b
            G5.c$a r3 = r5.f5024b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L33
            return r2
        L33:
            G5.b$b r4 = r4.f5025c
            G5.b$b r5 = r5.f5025c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L3e
            return r2
        L3e:
            return r0
    }

    @Override // G5.b
    public final G5.b.C0055b getState() {
            r0 = this;
            G5.b$b r0 = r0.f5025c
            return r0
    }

    public final int hashCode() {
            r2 = this;
            F5.b r0 = r2.f5023a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            G5.c$a r1 = r2.f5024b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            G5.b$b r2 = r2.f5025c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<G5.c> r1 = G5.c.class
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = " { "
            r0.append(r1)
            F5.b r1 = r2.f5023a
            r0.append(r1)
            java.lang.String r1 = ", type="
            r0.append(r1)
            G5.c$a r1 = r2.f5024b
            r0.append(r1)
            java.lang.String r1 = ", state="
            r0.append(r1)
            G5.b$b r2 = r2.f5025c
            r0.append(r2)
            java.lang.String r2 = " }"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
