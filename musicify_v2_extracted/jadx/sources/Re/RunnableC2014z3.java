package Re;

import java.util.ArrayList;

/* JADX INFO: renamed from: Re.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC2014z3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c4 f18245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f18246b;

    public RunnableC2014z3(c4 c4Var, Runnable runnable) {
        this.f18245a = c4Var;
        this.f18246b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c4 c4Var = this.f18245a;
        c4Var.i0();
        c4Var.k().g();
        if (c4Var.f17747M == null) {
            c4Var.f17747M = new ArrayList();
        }
        c4Var.f17747M.add(this.f18246b);
        c4Var.k0();
    }
}
