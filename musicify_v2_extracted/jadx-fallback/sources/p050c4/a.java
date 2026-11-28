package p050c4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f36561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z3.H f36562b;

    public a() {
            r3 = this;
            r3.<init>()
            C3.K r0 = new C3.K
            r1 = 4
            r0.<init>(r1)
            r3.f36561a = r0
            Z3.H r0 = new Z3.H
            r1 = -1
            java.lang.String r2 = "image/avif"
            r0.<init>(r1, r1, r2)
            r3.f36562b = r0
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r1) {
            r0 = this;
            Z3.H r0 = r0.f36562b
            r0.a(r1)
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r7) throws java.io.IOException {
            r6 = this;
            Z3.j r7 = (Z3.C2802j) r7
            r0 = 4
            r1 = 0
            r7.c(r0, r1)
            C3.K r6 = r6.f36561a
            r6.K(r0)
            byte[] r2 = r6.f1638a
            r7.peekFully(r2, r1, r0, r1)
            long r2 = r6.C()
            r4 = 1718909296(0x66747970, float:2.8862439E23)
            long r4 = (long) r4
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L33
            r6.K(r0)
            byte[] r2 = r6.f1638a
            r7.peekFully(r2, r1, r0, r1)
            long r6 = r6.C()
            r0 = 1635150182(0x61766966, float:2.8409336E20)
            long r2 = (long) r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 != 0) goto L33
            r6 = 1
            return r6
        L33:
            return r1
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r1, Z3.E r2) throws java.io.IOException {
            r0 = this;
            Z3.H r0 = r0.f36562b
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
            Z3.H r0 = r0.f36562b
            r0.seek(r1, r3)
            return
    }
}
