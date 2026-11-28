package p582ce;

import android.os.Parcel;
import android.os.RemoteException;
import be.C9984d;
import com.google.android.gms.internal.cast.C16698a;
import com.google.android.gms.internal.cast.C16717c0;
import je.C19512b;

/* JADX INFO: renamed from: ce.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10327t extends C16698a implements InterfaceC10329v {
    @Override // p582ce.InterfaceC10329v
    /* JADX INFO: renamed from: G1 */
    public final void mo14813G1(C19512b c19512b) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        C16717c0.m20495b(parcelM20487s, c19512b);
        m20486j1(parcelM20487s, 3);
    }

    @Override // p582ce.InterfaceC10329v
    /* JADX INFO: renamed from: h1 */
    public final void mo14814h1(C9984d c9984d, String str, String str2, boolean z10) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        C16717c0.m20495b(parcelM20487s, c9984d);
        parcelM20487s.writeString(str);
        parcelM20487s.writeString(str2);
        parcelM20487s.writeInt(z10 ? 1 : 0);
        m20486j1(parcelM20487s, 4);
    }

    @Override // p582ce.InterfaceC10329v
    /* JADX INFO: renamed from: m */
    public final void mo14815m(int i10) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        parcelM20487s.writeInt(i10);
        m20486j1(parcelM20487s, 2);
    }

    @Override // p582ce.InterfaceC10329v
    /* JADX INFO: renamed from: o3 */
    public final void mo14816o3() throws RemoteException {
        Parcel parcelM20487s = m20487s();
        int i10 = C16717c0.f54529a;
        parcelM20487s.writeInt(0);
        m20486j1(parcelM20487s, 1);
    }

    @Override // p582ce.InterfaceC10329v
    /* JADX INFO: renamed from: q */
    public final void mo14817q(int i10) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        parcelM20487s.writeInt(i10);
        m20486j1(parcelM20487s, 5);
    }

    @Override // p582ce.InterfaceC10329v
    /* JADX INFO: renamed from: s2 */
    public final void mo14818s2(boolean z10) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        int i10 = C16717c0.f54529a;
        parcelM20487s.writeInt(z10 ? 1 : 0);
        parcelM20487s.writeInt(0);
        m20486j1(parcelM20487s, 6);
    }
}
