package Re;

import p283ne.C5538m;

/* JADX INFO: renamed from: Re.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1918g1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1926i f17841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V0 f17842b;

    public RunnableC1918g1(V0 v9, C1926i c1926i) {
        this.f17841a = c1926i;
        this.f17842b = v9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        V0 v9 = this.f17842b;
        v9.f17654f.i0();
        C1926i c1926i = this.f17841a;
        Object objA = c1926i.f17868c.a();
        c4 c4Var = v9.f17654f;
        if (objA == null) {
            c4Var.getClass();
            String str = c1926i.f17866a;
            C5538m.h(str);
            k4 k4VarT = c4Var.T(str);
            if (k4VarT != null) {
                c4Var.p(c1926i, k4VarT);
                return;
            }
            return;
        }
        c4Var.getClass();
        String str2 = c1926i.f17866a;
        C5538m.h(str2);
        k4 k4VarT2 = c4Var.T(str2);
        if (k4VarT2 != null) {
            c4Var.N(c1926i, k4VarT2);
        }
    }
}
