package ne;

import android.os.Parcel;
import android.os.RemoteException;
import p185Ie.C2382a;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: ne.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20851j0 extends C2382a implements InterfaceC20853k0 {
    @Override // ne.InterfaceC20853k0
    /* JADX INFO: renamed from: d */
    public final int mo25900d() throws RemoteException {
        Parcel parcelM3751s = m3751s(m3750A(), 2);
        int i10 = parcelM3751s.readInt();
        parcelM3751s.recycle();
        return i10;
    }

    @Override // ne.InterfaceC20853k0
    /* JADX INFO: renamed from: f */
    public final InterfaceC23743a mo25901f() throws RemoteException {
        Parcel parcelM3751s = m3751s(m3750A(), 1);
        InterfaceC23743a interfaceC23743aM30097A = InterfaceC23743a.a.m30097A(parcelM3751s.readStrongBinder());
        parcelM3751s.recycle();
        return interfaceC23743aM30097A;
    }
}
