package ne;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p185Ie.BinderC2390i;
import p185Ie.C2391j;

/* JADX INFO: renamed from: ne.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC20855l0 extends BinderC2390i {
    @Override // p185Ie.BinderC2390i
    /* JADX INFO: renamed from: s */
    public final boolean mo3761s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 == 1) {
            int i11 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) C2391j.m3762a(parcel, Bundle.CREATOR);
            C2391j.m3764c(parcel);
            BinderC20825T binderC20825T = (BinderC20825T) this;
            C20856m.m27428i(binderC20825T.f67580f, "onPostInitComplete can be called only once per call to getRemoteService");
            binderC20825T.f67580f.mo24845E(i11, strongBinder, bundle, binderC20825T.f67581g);
            binderC20825T.f67580f = null;
        } else if (i10 == 2) {
            parcel.readInt();
            C2391j.m3764c(parcel);
            new Exception();
        } else {
            if (i10 != 3) {
                return false;
            }
            int i12 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            C20830Y c20830y = (C20830Y) C2391j.m3762a(parcel, C20830Y.CREATOR);
            C2391j.m3764c(parcel);
            BinderC20825T binderC20825T2 = (BinderC20825T) this;
            AbstractC20834b abstractC20834b = binderC20825T2.f67580f;
            C20856m.m27428i(abstractC20834b, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            C20856m.m27427h(c20830y);
            abstractC20834b.f67603Z = c20830y;
            if (abstractC20834b.mo1502F()) {
                C20840e c20840e = c20830y.f67590d;
                C20857n c20857nM27430a = C20857n.m27430a();
                C20858o c20858o = c20840e == null ? null : c20840e.f67643a;
                synchronized (c20857nM27430a) {
                    try {
                        if (c20858o == null) {
                            c20858o = C20857n.f67693c;
                        } else {
                            C20858o c20858o2 = c20857nM27430a.f67694a;
                            if (c20858o2 == null || c20858o2.f67695a < c20858o.f67695a) {
                            }
                        }
                        c20857nM27430a.f67694a = c20858o;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            Bundle bundle2 = c20830y.f67587a;
            C20856m.m27428i(binderC20825T2.f67580f, "onPostInitComplete can be called only once per call to getRemoteService");
            binderC20825T2.f67580f.mo24845E(i12, strongBinder2, bundle2, binderC20825T2.f67581g);
            binderC20825T2.f67580f = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
