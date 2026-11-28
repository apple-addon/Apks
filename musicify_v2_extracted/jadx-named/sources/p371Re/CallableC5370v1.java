package p371Re;

import android.os.Bundle;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.v1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC5370v1 implements Callable<List<C5187O3>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5307k4 f18394a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bundle f18395b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC5218V0 f18396c;

    public CallableC5370v1(BinderC5218V0 binderC5218V0, C5307k4 c5307k4, Bundle bundle) {
        this.f18394a = c5307k4;
        this.f18395b = bundle;
        this.f18396c = binderC5218V0;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<C5187O3> call() throws Exception {
        BinderC5218V0 binderC5218V0 = this.f18396c;
        binderC5218V0.f17883f.m7696i0();
        return binderC5218V0.f17883f.m7702o(this.f18394a, this.f18395b);
    }
}
