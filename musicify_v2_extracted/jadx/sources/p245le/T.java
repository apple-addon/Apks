package p245le;

import Ve.l;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p227ke.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class T extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f64374b;

    public T(int i10, l lVar) {
        super(i10);
        this.f64374b = lVar;
    }

    @Override // p245le.Y
    public final void a(Status status) {
        this.f64374b.c(new b(status));
    }

    @Override // p245le.Y
    public final void b(RuntimeException runtimeException) {
        this.f64374b.c(runtimeException);
    }

    @Override // p245le.Y
    public final void d(C5419y c5419y) throws DeadObjectException {
        try {
            h(c5419y);
        } catch (DeadObjectException e10) {
            a(Y.e(e10));
            throw e10;
        } catch (RemoteException e11) {
            a(Y.e(e11));
        } catch (RuntimeException e12) {
            this.f64374b.c(e12);
        }
    }

    public abstract void h(C5419y c5419y) throws RemoteException;
}
