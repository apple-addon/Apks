package p371Re;

import android.os.Bundle;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.s1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC5352s1 implements Callable<List<C5187O3>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5307k4 f18336a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bundle f18337b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC5218V0 f18338c;

    public CallableC5352s1(BinderC5218V0 binderC5218V0, C5307k4 c5307k4, Bundle bundle) {
        this.f18336a = c5307k4;
        this.f18337b = bundle;
        this.f18338c = binderC5218V0;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<C5187O3> call() throws Exception {
        BinderC5218V0 binderC5218V0 = this.f18338c;
        binderC5218V0.f17883f.m7696i0();
        return binderC5218V0.f17883f.m7702o(this.f18336a, this.f18337b);
    }
}
