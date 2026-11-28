package p582ce;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C16698a;
import com.google.android.gms.internal.cast.C16717c0;

/* JADX INFO: renamed from: ce.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10332y extends C16698a implements InterfaceC10285A {
    @Override // p582ce.InterfaceC10285A
    /* JADX INFO: renamed from: S1 */
    public final int mo14759S1(int i10, int i11, Intent intent) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        C16717c0.m20495b(parcelM20487s, intent);
        parcelM20487s.writeInt(i10);
        parcelM20487s.writeInt(i11);
        Parcel parcelM20484A = m20484A(parcelM20487s, 2);
        int i12 = parcelM20484A.readInt();
        parcelM20484A.recycle();
        return i12;
    }

    @Override // p582ce.InterfaceC10285A
    /* JADX INFO: renamed from: g */
    public final void mo14760g() throws RemoteException {
        m20486j1(m20487s(), 4);
    }

    @Override // p582ce.InterfaceC10285A
    /* JADX INFO: renamed from: n0 */
    public final IBinder mo14761n0(Intent intent) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        C16717c0.m20495b(parcelM20487s, intent);
        Parcel parcelM20484A = m20484A(parcelM20487s, 3);
        IBinder strongBinder = parcelM20484A.readStrongBinder();
        parcelM20484A.recycle();
        return strongBinder;
    }

    @Override // p582ce.InterfaceC10285A
    /* JADX INFO: renamed from: y3 */
    public final void mo14762y3() throws RemoteException {
        m20486j1(m20487s(), 1);
    }
}
