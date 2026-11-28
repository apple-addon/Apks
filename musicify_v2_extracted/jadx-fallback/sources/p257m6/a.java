package p257m6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p257m6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p257m6.d f65105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p178i6.h f65106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65107c;

    /* JADX INFO: renamed from: m6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0771a implements m6.c.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f65108b;

        public C0771a() {
                r2 = this;
                r0 = 3
                r1 = 0
                r2.<init>(r1, r0)
                return
        }

        public C0771a(int r1, int r2) {
                r0 = this;
                r2 = r2 & 1
                if (r2 == 0) goto L6
                r1 = 100
            L6:
                r0.<init>()
                r0.f65108b = r1
                if (r1 <= 0) goto Le
                return
            Le:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "durationMillis must be > 0."
                r0.<init>(r1)
                throw r0
        }

        @Override // m6.c.a
        public final p257m6.c a(p257m6.d r3, p178i6.h r4) {
                r2 = this;
                boolean r0 = r4 instanceof p178i6.o
                if (r0 != 0) goto La
                m6.b r2 = new m6.b
                r2.<init>(r3, r4)
                return r2
            La:
                r0 = r4
                i6.o r0 = (p178i6.o) r0
                Z5.f r0 = r0.f59659c
                Z5.f r1 = Z5.f.MEMORY_CACHE
                if (r0 != r1) goto L19
                m6.b r2 = new m6.b
                r2.<init>(r3, r4)
                return r2
            L19:
                m6.a r0 = new m6.a
                int r2 = r2.f65108b
                r0.<init>(r3, r4, r2)
                return r0
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                r0 = 1
                if (r2 != r3) goto L4
                return r0
            L4:
                boolean r1 = r3 instanceof p257m6.a.C0771a
                if (r1 == 0) goto L11
                m6.a$a r3 = (p257m6.a.C0771a) r3
                int r3 = r3.f65108b
                int r2 = r2.f65108b
                if (r2 != r3) goto L11
                return r0
            L11:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r1 = this;
                int r1 = r1.f65108b
                int r1 = r1 * 31
                r0 = 0
                int r0 = java.lang.Boolean.hashCode(r0)
                int r0 = r0 + r1
                return r0
        }
    }

    public a(p257m6.d r1, p178i6.h r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f65105a = r1
            r0.f65106b = r2
            r0.f65107c = r3
            if (r3 <= 0) goto Lc
            return
        Lc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "durationMillis must be > 0."
            r0.<init>(r1)
            throw r0
    }

    @Override // p257m6.c
    public final void a() {
            r9 = this;
            b6.a r0 = new b6.a
            m6.d r6 = r9.f65105a
            r6.getClass()
            i6.h r7 = r9.f65106b
            android.graphics.drawable.Drawable r2 = r7.a()
            i6.g r1 = r7.b()
            j6.f r3 = r1.f59611x
            boolean r8 = r7 instanceof p178i6.o
            if (r8 == 0) goto L22
            r1 = r7
            i6.o r1 = (p178i6.o) r1
            boolean r1 = r1.f59663g
            if (r1 != 0) goto L1f
            goto L22
        L1f:
            r1 = 0
        L20:
            r5 = r1
            goto L24
        L22:
            r1 = 1
            goto L20
        L24:
            int r4 = r9.f65107c
            r1 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            if (r8 == 0) goto L30
            r6.a(r0)
            return
        L30:
            boolean r9 = r7 instanceof p178i6.e
            return
    }
}
