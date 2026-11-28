package p582ce;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C16698a;
import com.google.android.gms.internal.cast.C16717c0;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: ce.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10286B extends C16698a implements InterfaceC10288D {
    @Override // p582ce.InterfaceC10288D
    /* JADX INFO: renamed from: E */
    public final void mo14763E() throws RemoteException {
        Parcel parcelM20487s = m20487s();
        parcelM20487s.writeInt(2153);
        m20486j1(parcelM20487s, 15);
    }

    @Override // p582ce.InterfaceC10288D
    /* JADX INFO: renamed from: d */
    public final int mo14764d() throws RemoteException {
        Parcel parcelM20484A = m20484A(m20487s(), 17);
        int i10 = parcelM20484A.readInt();
        parcelM20484A.recycle();
        return i10;
    }

    @Override // p582ce.InterfaceC10288D
    /* JADX INFO: renamed from: e */
    public final InterfaceC23743a mo14765e() throws RemoteException {
        Parcel parcelM20484A = m20484A(m20487s(), 1);
        InterfaceC23743a interfaceC23743aM30097A = InterfaceC23743a.a.m30097A(parcelM20484A.readStrongBinder());
        parcelM20484A.recycle();
        return interfaceC23743aM30097A;
    }

    @Override // p582ce.InterfaceC10288D
    /* JADX INFO: renamed from: i */
    public final boolean mo14766i() throws RemoteException {
        Parcel parcelM20484A = m20484A(m20487s(), 5);
        int i10 = C16717c0.f54529a;
        boolean z10 = parcelM20484A.readInt() != 0;
        parcelM20484A.recycle();
        return z10;
    }

    @Override // p582ce.InterfaceC10288D
    /* JADX INFO: renamed from: i3 */
    public final void mo14767i3(int i10) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        parcelM20487s.writeInt(i10);
        m20486j1(parcelM20487s, 13);
    }

    @Override // p582ce.InterfaceC10288D
    /* JADX INFO: renamed from: l */
    public final boolean mo14768l() throws RemoteException {
        Parcel parcelM20484A = m20484A(m20487s(), 9);
        int i10 = C16717c0.f54529a;
        boolean z10 = parcelM20484A.readInt() != 0;
        parcelM20484A.recycle();
        return z10;
    }

    @Override // p582ce.InterfaceC10288D
    /* JADX INFO: renamed from: x */
    public final void mo14769x() throws RemoteException {
        Parcel parcelM20487s = m20487s();
        parcelM20487s.writeInt(2151);
        m20486j1(parcelM20487s, 12);
    }

    @Override // p582ce.InterfaceC10288D
    /* JADX INFO: renamed from: z */
    public final int mo14770z() throws RemoteException {
        Parcel parcelM20484A = m20484A(m20487s(), 18);
        int i10 = parcelM20484A.readInt();
        parcelM20484A.recycle();
        return i10;
    }
}
