package J4;

import C3.C1005x;
import K3.C1614q;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8033c;

    public /* synthetic */ D1(Object obj, int i10, Object obj2) {
        this.f8031a = i10;
        this.f8032b = obj;
        this.f8033c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f8033c;
        Object obj2 = this.f8032b;
        switch (this.f8031a) {
            case 0:
                K4.j jVar = (K4.j) obj;
                try {
                    v4 v4Var = (v4) ((Zf.q) obj2).get();
                    F3.m.u(v4Var, "SessionResult must not be null");
                    jVar.f(v4Var.f9079b);
                } catch (InterruptedException | CancellationException | ExecutionException e10) {
                    C1005x.h("Custom action failed", e10);
                    jVar.e();
                    return;
                }
                break;
            case 1:
                C1373a3 c1373a3 = (C1373a3) obj2;
                c1373a3.l.b(c1373a3.E((n4) obj));
                break;
            default:
                C1614q c1614q = (C1614q) obj2;
                c1614q.getClass();
                int i10 = C3.d0.f1720a;
                androidx.media3.exoplayer.c.this.f31743s.B((Exception) obj);
                break;
        }
    }
}
