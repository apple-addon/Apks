package p371Re;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC5340q1 implements Callable<byte[]> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BinderC5218V0 f18303a;

    public CallableC5340q1(BinderC5218V0 binderC5218V0, C5143G c5143g, String str) {
        this.f18303a = binderC5218V0;
    }

    @Override // java.util.concurrent.Callable
    public final byte[] call() throws Exception {
        BinderC5218V0 binderC5218V0 = this.f18303a;
        binderC5218V0.f17883f.m7696i0();
        C5116A2 c5116a2 = binderC5218V0.f17883f.f18000h;
        C5259c4.m7656t(c5116a2);
        c5116a2.mo7517g();
        c5116a2.f18376a.getClass();
        throw new IllegalStateException("Unexpected call on client side");
    }
}
