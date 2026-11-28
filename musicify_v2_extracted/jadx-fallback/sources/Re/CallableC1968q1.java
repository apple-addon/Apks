package Re;

/* JADX INFO: renamed from: Re.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1968q1 implements java.util.concurrent.Callable<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.V0 f18068a;

    public CallableC1968q1(Re.V0 r1, Re.G r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f18068a = r1
            return
    }

    @Override // java.util.concurrent.Callable
    public final byte[] call() throws java.lang.Exception {
            r1 = this;
            Re.V0 r1 = r1.f18068a
            Re.c4 r0 = r1.f17654f
            r0.i0()
            Re.c4 r1 = r1.f17654f
            Re.A2 r1 = r1.f17770h
            Re.c4.t(r1)
            r1.g()
            Re.R0 r1 = r1.f18141a
            r1.getClass()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unexpected call on client side"
            r1.<init>(r0)
            throw r1
    }
}
