package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC6718h f82367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6716f f82368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public D f82369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f82370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f82371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f82372f;

    public A(InterfaceC6718h interfaceC6718h) {
        this.f82367a = interfaceC6718h;
        C6716f c6716fG = interfaceC6718h.g();
        this.f82368b = c6716fG;
        D d10 = c6716fG.f82413a;
        this.f82369c = d10;
        this.f82370d = d10 != null ? d10.f82381b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f82371e = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r5.f82381b) goto L15;
     */
    @Override // wk.I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m0(wk.C6716f r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L6b
            boolean r3 = r8.f82371e
            if (r3 != 0) goto L63
            wk.D r3 = r8.f82369c
            wk.f r4 = r8.f82368b
            if (r3 == 0) goto L2b
            wk.D r5 = r4.f82413a
            if (r3 != r5) goto L23
            int r3 = r8.f82370d
            kotlin.jvm.internal.l.d(r5)
            int r5 = r5.f82381b
            if (r3 != r5) goto L23
            goto L2b
        L23:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Peek source is invalid because upstream source was used"
            r8.<init>(r9)
            throw r8
        L2b:
            if (r2 != 0) goto L2e
            return r0
        L2e:
            long r0 = r8.f82372f
            r2 = 1
            long r0 = r0 + r2
            wk.h r2 = r8.f82367a
            boolean r0 = r2.s(r0)
            if (r0 != 0) goto L3e
            r8 = -1
            return r8
        L3e:
            wk.D r0 = r8.f82369c
            if (r0 != 0) goto L4c
            wk.D r0 = r4.f82413a
            if (r0 == 0) goto L4c
            r8.f82369c = r0
            int r0 = r0.f82381b
            r8.f82370d = r0
        L4c:
            long r0 = r4.f82414b
            long r2 = r8.f82372f
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            wk.f r2 = r8.f82368b
            long r4 = r8.f82372f
            r3 = r9
            r2.c(r3, r4, r6)
            long r9 = r8.f82372f
            long r9 = r9 + r6
            r8.f82372f = r9
            return r6
        L63:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "closed"
            r8.<init>(r9)
            throw r8
        L6b:
            java.lang.String r8 = "byteCount < 0: "
            java.lang.String r8 = C3.J.b(r10, r8)
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: wk.A.m0(wk.f, long):long");
    }

    @Override // wk.I
    public final J q() {
        return this.f82367a.q();
    }
}
