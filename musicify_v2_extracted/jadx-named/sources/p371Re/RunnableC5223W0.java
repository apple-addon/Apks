package p371Re;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: renamed from: Re.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5223W0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ BinderC5218V0 f17888a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ C5307k4 f17889b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Bundle f17890c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC5217V f17891d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ String f17892e;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC5217V interfaceC5217V = this.f17891d;
        BinderC5218V0 binderC5218V0 = this.f17888a;
        binderC5218V0.f17883f.m7696i0();
        C5307k4 c5307k4 = this.f17889b;
        Bundle bundle = this.f17890c;
        C5259c4 c5259c4 = binderC5218V0.f17883f;
        try {
            interfaceC5217V.mo7631H2(c5259c4.m7702o(c5307k4, bundle));
        } catch (RemoteException e10) {
            c5259c4.mo7589j().f18224f.m7869c("Failed to return trigger URIs for app", this.f17892e, e10);
        }
    }
}
