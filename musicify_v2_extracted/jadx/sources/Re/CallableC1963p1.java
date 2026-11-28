package Re;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1963p1 implements Callable<C1946m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f18050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V0 f18051b;

    public CallableC1963p1(V0 v9, k4 k4Var) {
        this.f18050a = k4Var;
        this.f18051b = v9;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ C1946m call() throws Exception {
        V0 v9 = this.f18051b;
        v9.f17654f.i0();
        return new C1946m(v9.f17654f.i(this.f18050a.f17942a));
    }
}
