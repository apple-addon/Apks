package p371Re;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.p1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC5334p1 implements Callable<C5314m> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5307k4 f18285a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BinderC5218V0 f18286b;

    public CallableC5334p1(BinderC5218V0 binderC5218V0, C5307k4 c5307k4) {
        this.f18285a = c5307k4;
        this.f18286b = binderC5218V0;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ C5314m call() throws Exception {
        BinderC5218V0 binderC5218V0 = this.f18286b;
        binderC5218V0.f17883f.m7696i0();
        return new C5314m(binderC5218V0.f17883f.m7695i(this.f18285a.f18174a));
    }
}
