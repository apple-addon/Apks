package I4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f7193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z3.H f7194b;

    public a() {
            r3 = this;
            r3.<init>()
            C3.K r0 = new C3.K
            r1 = 4
            r0.<init>(r1)
            r3.f7193a = r0
            Z3.H r0 = new Z3.H
            r1 = -1
            java.lang.String r2 = "image/webp"
            r0.<init>(r1, r1, r2)
            r3.f7194b = r0
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r1) {
            r0 = this;
            Z3.H r0 = r0.f7194b
            r0.a(r1)
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r8) throws java.io.IOException {
            r7 = this;
            C3.K r7 = r7.f7193a
            r0 = 4
            r7.K(r0)
            byte[] r1 = r7.f1638a
            Z3.j r8 = (Z3.C2802j) r8
            r2 = 0
            r8.peekFully(r1, r2, r0, r2)
            long r3 = r7.C()
            r5 = 1380533830(0x52494646, double:6.820743383E-315)
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L1a
            goto L32
        L1a:
            r8.c(r0, r2)
            r7.K(r0)
            byte[] r1 = r7.f1638a
            r8.peekFully(r1, r2, r0, r2)
            long r7 = r7.C()
            r0 = 1464156752(0x57454250, double:7.233895513E-315)
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 != 0) goto L32
            r7 = 1
            return r7
        L32:
            return r2
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r1, Z3.E r2) throws java.io.IOException {
            r0 = this;
            Z3.H r0 = r0.f7194b
            int r0 = r0.c(r1, r2)
            return r0
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r1, long r3) {
            r0 = this;
            Z3.H r0 = r0.f7194b
            r0.seek(r1, r3)
            return
    }
}
