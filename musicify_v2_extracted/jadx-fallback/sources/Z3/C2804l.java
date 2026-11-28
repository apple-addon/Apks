package Z3;

/* JADX INFO: renamed from: Z3.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2804l implements Z3.M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28107a;

    public C2804l() {
            r1 = this;
            r1.<init>()
            r0 = 4096(0x1000, float:5.74E-42)
            byte[] r0 = new byte[r0]
            r1.f28107a = r0
            return
    }

    @Override // Z3.M
    public final int c(p509z3.InterfaceC7050m r2, int r3, boolean r4) throws java.io.IOException {
            r1 = this;
            byte[] r1 = r1.f28107a
            int r0 = r1.length
            int r3 = java.lang.Math.min(r0, r3)
            r0 = 0
            int r1 = r2.read(r1, r0, r3)
            r2 = -1
            if (r1 != r2) goto L18
            if (r4 == 0) goto L12
            return r2
        L12:
            java.io.EOFException r1 = new java.io.EOFException
            r1.<init>()
            throw r1
        L18:
            return r1
    }

    @Override // Z3.M
    public final void d(C3.K r1, int r2, int r3) {
            r0 = this;
            r1.O(r2)
            return
    }

    @Override // Z3.M
    public final void e(long r1, int r3, int r4, int r5, Z3.M.a r6) {
            r0 = this;
            return
    }

    @Override // Z3.M
    public final void f(p509z3.r r1) {
            r0 = this;
            return
    }
}
