package Re;

import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f17686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V0 f17687b;

    public Z0(V0 v9, k4 k4Var) {
        this.f17686a = k4Var;
        this.f17687b = v9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        V0 v9 = this.f17687b;
        v9.f17654f.i0();
        c4 c4Var = v9.f17654f;
        F9.k.f(c4Var);
        k4 k4Var = this.f17686a;
        C5538m.e(k4Var.f17942a);
        c4Var.e(k4Var);
    }
}
