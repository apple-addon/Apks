package Re;

import android.os.Bundle;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1992v1 implements Callable<List<O3>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f18159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f18160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ V0 f18161c;

    public CallableC1992v1(V0 v9, k4 k4Var, Bundle bundle) {
        this.f18159a = k4Var;
        this.f18160b = bundle;
        this.f18161c = v9;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<O3> call() throws Exception {
        V0 v9 = this.f18161c;
        v9.f17654f.i0();
        return v9.f17654f.o(this.f18159a, this.f18160b);
    }
}
