package p245le;

import F9.k;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import p016ae.l;
import p227ke.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends Y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f64375b;

    public U(l lVar) {
        super(1);
        this.f64375b = lVar;
    }

    @Override // p245le.Y
    public final void a(Status status) {
        try {
            this.f64375b.m(status);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // p245le.Y
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.f64375b.m(new Status(10, k.c(new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length()), simpleName, ": ", localizedMessage), null, null));
        } catch (IllegalStateException unused) {
        }
    }

    @Override // p245le.Y
    public final void c(r rVar, boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        Map map = rVar.f64451a;
        l lVar = this.f64375b;
        map.put(lVar, boolValueOf);
        lVar.b(new f0(rVar, lVar));
    }

    @Override // p245le.Y
    public final void d(C5419y c5419y) throws DeadObjectException {
        try {
            l lVar = this.f64375b;
            a.f fVar = c5419y.f64460g;
            lVar.getClass();
            try {
                lVar.l(fVar);
            } catch (DeadObjectException e10) {
                lVar.m(new Status(8, e10.getLocalizedMessage(), null, null));
                throw e10;
            } catch (RemoteException e11) {
                lVar.m(new Status(8, e11.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e12) {
            b(e12);
        }
    }
}
