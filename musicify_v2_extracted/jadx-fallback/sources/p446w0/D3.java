package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D3 implements K.I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f78052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f78053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f78054c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements V0.C {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p446w0.D3 f78055a;

        public a(p446w0.D3 r1) {
                r0 = this;
                r0.<init>()
                r0.f78055a = r1
                return
        }

        @Override // V0.C
        public final long a() {
                r2 = this;
                w0.D3 r2 = r2.f78055a
                long r0 = r2.f78054c
                return r0
        }
    }

    public D3(long r1, float r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f78052a = r4
            r0.f78053b = r3
            r0.f78054c = r1
            return
    }

    @Override // K.I0
    public final p291o1.InterfaceC5569j a(Q.k r4) {
            r3 = this;
            w0.D3$a r0 = new w0.D3$a
            r0.<init>(r3)
            w0.x1 r1 = new w0.x1
            float r2 = r3.f78053b
            boolean r3 = r3.f78052a
            r1.<init>(r4, r3, r2, r0)
            return r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r3 instanceof p446w0.D3
            if (r0 != 0) goto L9
            goto L1c
        L9:
            w0.D3 r3 = (p446w0.D3) r3
            boolean r0 = r3.f78052a
            boolean r1 = r2.f78052a
            if (r1 == r0) goto L12
            goto L1c
        L12:
            float r0 = r2.f78053b
            float r1 = r3.f78053b
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L1e
        L1c:
            r2 = 0
            return r2
        L1e:
            long r0 = r2.f78054c
            long r2 = r3.f78054c
            boolean r2 = V0.C2558y.c(r0, r2)
            return r2
    }

    @Override // K.I0
    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f78052a
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r3.f78053b
            r2 = 961(0x3c1, float:1.347E-42)
            int r0 = F9.g.b(r1, r0, r2)
            int r1 = V0.C2558y.f23312j
            long r1 = r3.f78054c
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }
}
