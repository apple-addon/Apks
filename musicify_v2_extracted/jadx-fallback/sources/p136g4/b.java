package p136g4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z3.InterfaceC2806n f58607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f58608b;

    public b(int r3) {
            r2 = this;
            r2.<init>()
            r0 = 1
            r3 = r3 & r0
            if (r3 == 0) goto L8
            goto L9
        L8:
            r0 = 0
        L9:
            r2.f58608b = r0
            if (r0 == 0) goto L18
            Z3.H r3 = new Z3.H
            java.lang.String r0 = "image/heif"
            r1 = -1
            r3.<init>(r1, r1, r0)
            r2.f58607a = r3
            return
        L18:
            g4.a r3 = new g4.a
            r3.<init>()
            r2.f58607a = r3
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r1) {
            r0 = this;
            Z3.n r0 = r0.f58607a
            r0.a(r1)
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r2) throws java.io.IOException {
            r1 = this;
            boolean r0 = r1.f58608b
            if (r0 == 0) goto Lc
            r1 = 0
            Z3.j r2 = (Z3.C2802j) r2
            boolean r1 = p136g4.c.a(r2, r1)
            return r1
        Lc:
            Z3.n r1 = r1.f58607a
            boolean r1 = r1.b(r2)
            return r1
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r1, Z3.E r2) throws java.io.IOException {
            r0 = this;
            Z3.n r0 = r0.f58607a
            int r0 = r0.c(r1, r2)
            return r0
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            Z3.n r0 = r0.f58607a
            r0.release()
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r1, long r3) {
            r0 = this;
            Z3.n r0 = r0.f58607a
            r0.seek(r1, r3)
            return
    }
}
