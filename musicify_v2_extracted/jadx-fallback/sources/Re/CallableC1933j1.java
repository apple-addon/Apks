package Re;

/* JADX INFO: renamed from: Re.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1933j1 implements java.util.concurrent.Callable<java.util.List<Re.l4>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.V0 f17904d;

    public CallableC1933j1(Re.V0 r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f17901a = r2
            r0.f17902b = r3
            r0.f17903c = r4
            r0.f17904d = r1
            return
    }

    @Override // java.util.concurrent.Callable
    public final java.util.List<Re.l4> call() throws java.lang.Exception {
            r3 = this;
            Re.V0 r0 = r3.f17904d
            Re.c4 r1 = r0.f17654f
            r1.i0()
            Re.c4 r0 = r0.f17654f
            Re.o r0 = r0.f17760c
            Re.c4.t(r0)
            java.lang.String r1 = r3.f17903c
            java.lang.String r2 = r3.f17901a
            java.lang.String r3 = r3.f17902b
            java.util.List r3 = r0.a0(r2, r3, r1)
            return r3
    }
}
