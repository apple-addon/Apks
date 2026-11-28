package Nj;

/* JADX INFO: renamed from: Nj.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1690b0 implements Nj.InterfaceC1703i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nj.InterfaceC1688a0 f13601a;

    public C1690b0(Nj.InterfaceC1688a0 r1) {
            r0 = this;
            r0.<init>()
            r0.f13601a = r1
            return
    }

    @Override // Nj.InterfaceC1703i
    public final void a(java.lang.Throwable r1) {
            r0 = this;
            Nj.a0 r0 = r0.f13601a
            r0.dispose()
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DisposeOnCancel["
            r0.<init>(r1)
            Nj.a0 r2 = r2.f13601a
            r0.append(r2)
            r2 = 93
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
