package J4;

import C3.C1005x;
import android.os.RemoteException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1391e1 f8205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Zf.q f8206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8207c;

    public /* synthetic */ O(C1391e1 c1391e1, Zf.q qVar, int i10) {
        this.f8205a = c1391e1;
        this.f8206b = qVar;
        this.f8207c = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        v4 v4Var;
        Zf.q qVar = this.f8206b;
        int i10 = this.f8207c;
        C1391e1 c1391e1 = this.f8205a;
        c1391e1.getClass();
        try {
            v4Var = (v4) qVar.get();
            F3.m.u(v4Var, "SessionResult must not be null");
        } catch (InterruptedException | ExecutionException e10) {
            C1005x.h("Session operation failed", e10);
            v4Var = new v4(-1);
        } catch (CancellationException e11) {
            C1005x.h("Session operation cancelled", e11);
            v4Var = new v4(1);
        }
        r rVar = c1391e1.f8491D;
        if (rVar == null) {
            return;
        }
        try {
            rVar.z2(c1391e1.f8499c, i10, v4Var.b());
        } catch (RemoteException unused) {
            C1005x.g("Error in sending");
        }
    }
}
