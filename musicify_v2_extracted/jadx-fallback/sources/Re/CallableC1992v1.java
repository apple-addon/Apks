package Re;

/* JADX INFO: renamed from: Re.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1992v1 implements java.util.concurrent.Callable<java.util.List<Re.O3>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f18159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f18160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.V0 f18161c;

    public CallableC1992v1(Re.V0 r1, Re.k4 r2, android.os.Bundle r3) {
            r0 = this;
            r0.<init>()
            r0.f18159a = r2
            r0.f18160b = r3
            r0.f18161c = r1
            return
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ java.util.List<Re.O3> call() throws java.lang.Exception {
            r2 = this;
            Re.V0 r0 = r2.f18161c
            Re.c4 r1 = r0.f17654f
            r1.i0()
            Re.c4 r0 = r0.f17654f
            Re.k4 r1 = r2.f18159a
            android.os.Bundle r2 = r2.f18160b
            java.util.List r2 = r0.o(r1, r2)
            return r2
    }
}
