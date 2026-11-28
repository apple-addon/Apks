package Re;

/* JADX INFO: renamed from: Re.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1898c1 implements java.util.concurrent.Callable<java.util.List<Re.l4>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.V0 f17734b;

    public CallableC1898c1(Re.V0 r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f17733a = r2
            r0.f17734b = r1
            return
    }

    @Override // java.util.concurrent.Callable
    public final java.util.List<Re.l4> call() throws java.lang.Exception {
            r1 = this;
            Re.V0 r0 = r1.f17734b
            Re.c4 r0 = r0.f17654f
            r0.i0()
            Re.o r0 = r0.f17760c
            Re.c4.t(r0)
            java.lang.String r1 = r1.f17733a
            java.util.List r1 = r0.s0(r1)
            return r1
    }
}
