package Re;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1968q1 implements Callable<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V0 f18068a;

    public CallableC1968q1(V0 v9, G g10, String str) {
        this.f18068a = v9;
    }

    @Override // java.util.concurrent.Callable
    public final byte[] call() throws Exception {
        V0 v9 = this.f18068a;
        v9.f17654f.i0();
        A2 a10 = v9.f17654f.f17770h;
        c4.t(a10);
        a10.g();
        a10.f18141a.getClass();
        throw new IllegalStateException("Unexpected call on client side");
    }
}
