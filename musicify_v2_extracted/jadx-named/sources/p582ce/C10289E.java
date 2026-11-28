package p582ce;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C16698a;
import com.google.android.gms.internal.cast.C16717c0;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: ce.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10289E extends C16698a implements InterfaceC10290F {
    @Override // p582ce.InterfaceC10290F
    /* JADX INFO: renamed from: T0 */
    public final void mo14771T0(BinderC10295K binderC10295K) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        C16717c0.m20496c(parcelM20487s, binderC10295K);
        m20486j1(parcelM20487s, 2);
    }

    @Override // p582ce.InterfaceC10290F
    /* JADX INFO: renamed from: d */
    public final InterfaceC23743a mo14772d() throws RemoteException {
        Parcel parcelM20484A = m20484A(m20487s(), 1);
        InterfaceC23743a interfaceC23743aM30097A = InterfaceC23743a.a.m30097A(parcelM20484A.readStrongBinder());
        parcelM20484A.recycle();
        return interfaceC23743aM30097A;
    }

    @Override // p582ce.InterfaceC10290F
    /* JADX INFO: renamed from: g1 */
    public final void mo14773g1(BinderC10295K binderC10295K) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        C16717c0.m20496c(parcelM20487s, binderC10295K);
        m20486j1(parcelM20487s, 3);
    }

    @Override // p582ce.InterfaceC10290F
    /* JADX INFO: renamed from: n */
    public final InterfaceC23743a mo14774n() throws RemoteException {
        Parcel parcelM20484A = m20484A(m20487s(), 7);
        InterfaceC23743a interfaceC23743aM30097A = InterfaceC23743a.a.m30097A(parcelM20484A.readStrongBinder());
        parcelM20484A.recycle();
        return interfaceC23743aM30097A;
    }

    @Override // p582ce.InterfaceC10290F
    /* JADX INFO: renamed from: u3 */
    public final void mo14775u3(boolean z10) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        int i10 = C16717c0.f54529a;
        parcelM20487s.writeInt(1);
        parcelM20487s.writeInt(z10 ? 1 : 0);
        m20486j1(parcelM20487s, 6);
    }
}
