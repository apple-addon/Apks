package C3;

import J4.A2;
import J4.v4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Zf.v f1711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A2 f1712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v4 f1713c;

    public /* synthetic */ b0(Zf.v vVar, A2 a10, v4 v4Var) {
        this.f1711a = vVar;
        this.f1712b = a10;
        this.f1713c = v4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Zf.v vVar = this.f1711a;
        A2 a10 = this.f1712b;
        v4 v4Var = this.f1713c;
        try {
            if (vVar.f28391a instanceof Zf.b.C0323b) {
                return;
            }
            a10.run();
            vVar.l(v4Var);
        } catch (Throwable th2) {
            vVar.m(th2);
        }
    }
}
