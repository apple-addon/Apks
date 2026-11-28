package Re;

import p283ne.C5538m;

/* JADX INFO: renamed from: Re.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1953n1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f18009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V0 f18010b;

    public RunnableC1953n1(V0 v9, k4 k4Var) {
        this.f18009a = k4Var;
        this.f18010b = v9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        V0 v9 = this.f18010b;
        v9.f17654f.i0();
        c4 c4Var = v9.f17654f;
        F9.k.f(c4Var);
        k4 k4Var = this.f18009a;
        C5538m.e(k4Var.f17942a);
        c4Var.c0(k4Var);
        c4Var.b0(k4Var);
    }
}
