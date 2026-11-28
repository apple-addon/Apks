package Re;

/* JADX INFO: renamed from: Re.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1963p1 implements java.util.concurrent.Callable<Re.C1946m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f18050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.V0 f18051b;

    public CallableC1963p1(Re.V0 r1, Re.k4 r2) {
            r0 = this;
            r0.<init>()
            r0.f18050a = r2
            r0.f18051b = r1
            return
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Re.C1946m call() throws java.lang.Exception {
            r2 = this;
            Re.V0 r0 = r2.f18051b
            Re.c4 r1 = r0.f17654f
            r1.i0()
            Re.m r1 = new Re.m
            Re.c4 r0 = r0.f17654f
            Re.k4 r2 = r2.f18050a
            java.lang.String r2 = r2.f17942a
            android.os.Bundle r2 = r0.i(r2)
            r1.<init>(r2)
            return r1
    }
}
