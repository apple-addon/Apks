package Re;

/* JADX INFO: renamed from: Re.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1894b2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f17727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.I1 f17728b;

    public RunnableC1894b2(Re.I1 r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f17727a = r2
            r0.f17728b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            Re.I1 r0 = r4.f17728b
            Re.x0 r1 = r0.d()
            Re.y0 r1 = r1.f18205x
            long r2 = r4.f17727a
            r1.b(r2)
            Re.m0 r4 = r0.j()
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            Re.o0 r4 = r4.f17997y
            java.lang.String r1 = "Session timeout duration set"
            r4.a(r0, r1)
            return
    }
}
