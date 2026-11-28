package J4;

import android.os.RemoteException;
import androidx.car.app.FailureResponse;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.RemoteUtils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T2 implements C1373a3.g, RemoteUtils.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8279b;

    public /* synthetic */ T2(C1373a3 c1373a3, C1394f c1394f) {
        this.f8278a = c1373a3;
        this.f8279b = c1394f;
    }

    @Override // androidx.car.app.utils.RemoteUtils.b
    public Object call() throws RemoteException {
        try {
            ((IOnDoneCallback) this.f8278a).onFailure(new A.a(new FailureResponse((Exception) this.f8279b)));
            return null;
        } catch (A.f unused) {
            return null;
        }
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        ((C1394f) this.f8279b).h(((C1373a3) this.f8278a).f8389f.f8095t);
    }

    public /* synthetic */ T2(IOnDoneCallback iOnDoneCallback, Exception exc, String str) {
        this.f8278a = iOnDoneCallback;
        this.f8279b = exc;
    }
}
