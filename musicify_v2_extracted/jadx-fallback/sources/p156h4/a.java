package p156h4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z3.InterfaceC2806n f59036a;

    public a(int r4) {
            r3 = this;
            r3.<init>()
            r4 = r4 & 1
            if (r4 == 0) goto L15
            Z3.H r4 = new Z3.H
            java.lang.String r0 = "image/jpeg"
            r1 = 65496(0xffd8, float:9.178E-41)
            r2 = 2
            r4.<init>(r1, r2, r0)
            r3.f59036a = r4
            return
        L15:
            h4.b r4 = new h4.b
            r4.<init>()
            r3.f59036a = r4
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r1) {
            r0 = this;
            Z3.n r0 = r0.f59036a
            r0.a(r1)
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r1) throws java.io.IOException {
            r0 = this;
            Z3.n r0 = r0.f59036a
            boolean r0 = r0.b(r1)
            return r0
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r1, Z3.E r2) throws java.io.IOException {
            r0 = this;
            Z3.n r0 = r0.f59036a
            int r0 = r0.c(r1, r2)
            return r0
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            Z3.n r0 = r0.f59036a
            r0.release()
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r1, long r3) {
            r0 = this;
            Z3.n r0 = r0.f59036a
            r0.seek(r1, r3)
            return
    }
}
