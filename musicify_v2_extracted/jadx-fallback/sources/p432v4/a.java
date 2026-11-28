package p432v4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z3.H f77233a;

    public a() {
            r4 = this;
            r4.<init>()
            Z3.H r0 = new Z3.H
            r1 = 2
            java.lang.String r2 = "image/png"
            r3 = 35152(0x8950, float:4.9258E-41)
            r0.<init>(r3, r1, r2)
            r4.f77233a = r0
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r1) {
            r0 = this;
            Z3.H r0 = r0.f77233a
            r0.a(r1)
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r1) throws java.io.IOException {
            r0 = this;
            Z3.H r0 = r0.f77233a
            boolean r0 = r0.b(r1)
            return r0
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r1, Z3.E r2) throws java.io.IOException {
            r0 = this;
            Z3.H r0 = r0.f77233a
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
            Z3.H r0 = r0.f77233a
            r0.seek(r1, r3)
            return
    }
}
