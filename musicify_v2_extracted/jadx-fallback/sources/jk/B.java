package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends jk.C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jk.w f61289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f61290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f61291c;

    public B(int r1, jk.w r2, byte[] r3) {
            r0 = this;
            r0.f61289a = r2
            r0.f61290b = r1
            r0.f61291c = r3
            r0.<init>()
            return
    }

    @Override // jk.C
    public final long a() {
            r2 = this;
            int r2 = r2.f61290b
            long r0 = (long) r2
            return r0
    }

    @Override // jk.C
    public final jk.w b() {
            r0 = this;
            jk.w r0 = r0.f61289a
            return r0
    }

    @Override // jk.C
    public final void c(wk.InterfaceC6717g r2) {
            r1 = this;
            int r0 = r1.f61290b
            byte[] r1 = r1.f61291c
            r2.t0(r0, r1)
            return
    }
}
