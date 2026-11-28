package p331q0;

/* JADX INFO: renamed from: q0.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5781r0 implements K.I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f69260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f69261b;

    /* JADX INFO: renamed from: q0.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements V0.C {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p331q0.C5781r0 f69262a;

        public a(p331q0.C5781r0 r1) {
                r0 = this;
                r0.<init>()
                r0.f69262a = r1
                return
        }

        @Override // V0.C
        public final long a() {
                r2 = this;
                q0.r0 r2 = r2.f69262a
                long r0 = r2.f69261b
                return r0
        }
    }

    public C5781r0(long r1, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f69260a = r3
            r0.f69261b = r1
            return
    }

    @Override // K.I0
    public final p291o1.InterfaceC5569j a(Q.k r3) {
            r2 = this;
            q0.r0$a r0 = new q0.r0$a
            r0.<init>(r2)
            q0.I r1 = new q0.I
            boolean r2 = r2.f69260a
            r1.<init>(r3, r2, r0)
            return r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r3 instanceof p331q0.C5781r0
            if (r0 != 0) goto L9
            goto L1a
        L9:
            q0.r0 r3 = (p331q0.C5781r0) r3
            boolean r0 = r3.f69260a
            boolean r1 = r2.f69260a
            if (r1 == r0) goto L12
            goto L1a
        L12:
            r0 = 2143289344(0x7fc00000, float:NaN)
            boolean r0 = O1.f.e(r0, r0)
            if (r0 != 0) goto L1c
        L1a:
            r2 = 0
            return r2
        L1c:
            long r0 = r2.f69261b
            long r2 = r3.f69261b
            boolean r2 = V0.C2558y.c(r0, r2)
            return r2
    }

    @Override // K.I0
    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f69260a
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            r1 = 2143289344(0x7fc00000, float:NaN)
            r2 = 961(0x3c1, float:1.347E-42)
            int r0 = F9.g.b(r1, r0, r2)
            int r1 = V0.C2558y.f23312j
            long r1 = r3.f69261b
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }
}
