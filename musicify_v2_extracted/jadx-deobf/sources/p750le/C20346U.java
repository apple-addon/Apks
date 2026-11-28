package p750le;

import ae.AbstractC8502l;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import ke.C19920a;
import p118F9.C1365k;

/* JADX INFO: renamed from: le.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20346U extends AbstractC20350Y {

    /* JADX INFO: renamed from: b */
    public final AbstractC8502l f66018b;

    public C20346U(AbstractC8502l abstractC8502l) {
        super(1);
        this.f66018b = abstractC8502l;
    }

    @Override // p750le.AbstractC20350Y
    /* JADX INFO: renamed from: a */
    public final void mo26809a(Status status) {
        try {
            this.f66018b.m20353m(status);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // p750le.AbstractC20350Y
    /* JADX INFO: renamed from: b */
    public final void mo26810b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.f66018b.m20353m(new Status(10, C1365k.m2299c(new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length()), simpleName, ": ", localizedMessage), null, null));
        } catch (IllegalStateException unused) {
        }
    }

    @Override // p750le.AbstractC20350Y
    /* JADX INFO: renamed from: c */
    public final void mo26813c(C20378r c20378r, boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        Map map = c20378r.f66095a;
        AbstractC8502l abstractC8502l = this.f66018b;
        map.put(abstractC8502l, boolValueOf);
        abstractC8502l.m20345b(new C20363f0(c20378r, abstractC8502l));
    }

    @Override // p750le.AbstractC20350Y
    /* JADX INFO: renamed from: d */
    public final void mo26811d(C20385y c20385y) throws DeadObjectException {
        try {
            AbstractC8502l abstractC8502l = this.f66018b;
            C19920a.f fVar = c20385y.f66104g;
            abstractC8502l.getClass();
            try {
                abstractC8502l.mo11019l(fVar);
            } catch (DeadObjectException e10) {
                abstractC8502l.m20353m(new Status(8, e10.getLocalizedMessage(), null, null));
                throw e10;
            } catch (RemoteException e11) {
                abstractC8502l.m20353m(new Status(8, e11.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e12) {
            mo26810b(e12);
        }
    }
}
