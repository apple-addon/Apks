package Re;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class W0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ V0 f17659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ k4 f17660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Bundle f17661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ V f17662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ String f17663e;

    @Override // java.lang.Runnable
    public final void run() {
        V v9 = this.f17662d;
        V0 v10 = this.f17659a;
        v10.f17654f.i0();
        k4 k4Var = this.f17660b;
        Bundle bundle = this.f17661c;
        c4 c4Var = v10.f17654f;
        try {
            v9.H2(c4Var.o(k4Var, bundle));
        } catch (RemoteException e10) {
            c4Var.j().f17991f.c("Failed to return trigger URIs for app", this.f17663e, e10);
        }
    }
}
