package p750le;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import ke.C19921b;
import p452Ve.C7202l;

/* JADX INFO: renamed from: le.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC20345T extends AbstractC20334H {

    /* JADX INFO: renamed from: b */
    public final C7202l f66017b;

    public AbstractC20345T(int i10, C7202l c7202l) {
        super(i10);
        this.f66017b = c7202l;
    }

    @Override // p750le.AbstractC20350Y
    /* JADX INFO: renamed from: a */
    public final void mo26809a(Status status) {
        this.f66017b.m9687c(new C19921b(status));
    }

    @Override // p750le.AbstractC20350Y
    /* JADX INFO: renamed from: b */
    public final void mo26810b(RuntimeException runtimeException) {
        this.f66017b.m9687c(runtimeException);
    }

    @Override // p750le.AbstractC20350Y
    /* JADX INFO: renamed from: d */
    public final void mo26811d(C20385y c20385y) throws DeadObjectException {
        try {
            mo26812h(c20385y);
        } catch (DeadObjectException e10) {
            mo26809a(AbstractC20350Y.m26814e(e10));
            throw e10;
        } catch (RemoteException e11) {
            mo26809a(AbstractC20350Y.m26814e(e11));
        } catch (RuntimeException e12) {
            this.f66017b.m9687c(e12);
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo26812h(C20385y c20385y) throws RemoteException;
}
