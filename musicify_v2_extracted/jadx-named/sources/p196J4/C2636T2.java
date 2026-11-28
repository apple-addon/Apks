package p196J4;

import android.os.RemoteException;
import androidx.car.app.FailureResponse;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.RemoteUtils;
import p000A.C0000a;
import p000A.C0005f;

/* JADX INFO: renamed from: J4.T2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2636T2 implements C2672a3.g, RemoteUtils.InterfaceC8798b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8371a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8372b;

    public /* synthetic */ C2636T2(C2672a3 c2672a3, C2698f c2698f) {
        this.f8371a = c2672a3;
        this.f8372b = c2698f;
    }

    @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8798b
    public Object call() throws RemoteException {
        try {
            ((IOnDoneCallback) this.f8371a).onFailure(new C0000a(new FailureResponse((Exception) this.f8372b)));
            return null;
        } catch (C0005f unused) {
            return null;
        }
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        ((C2698f) this.f8372b).m4370h(((C2672a3) this.f8371a).f8482f.f8187t);
    }

    public /* synthetic */ C2636T2(IOnDoneCallback iOnDoneCallback, Exception exc, String str) {
        this.f8371a = iOnDoneCallback;
        this.f8372b = exc;
    }
}
