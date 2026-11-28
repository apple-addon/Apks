package p934we;

import android.os.Parcel;
import android.os.RemoteException;
import p185Ie.C2382a;
import p185Ie.C2391j;
import ve.BinderC23744b;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: we.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24694e extends C2382a {
    /* JADX INFO: renamed from: M3 */
    public final InterfaceC23743a m30696M3(BinderC23744b binderC23744b, String str, int i10) throws RemoteException {
        Parcel parcelM3750A = m3750A();
        C2391j.m3763b(parcelM3750A, binderC23744b);
        parcelM3750A.writeString(str);
        parcelM3750A.writeInt(i10);
        Parcel parcelM3751s = m3751s(parcelM3750A, 4);
        InterfaceC23743a interfaceC23743aM30097A = InterfaceC23743a.a.m30097A(parcelM3751s.readStrongBinder());
        parcelM3751s.recycle();
        return interfaceC23743aM30097A;
    }

    /* JADX INFO: renamed from: N3 */
    public final InterfaceC23743a m30697N3(BinderC23744b binderC23744b, String str, boolean z10, long j10) throws RemoteException {
        Parcel parcelM3750A = m3750A();
        C2391j.m3763b(parcelM3750A, binderC23744b);
        parcelM3750A.writeString(str);
        parcelM3750A.writeInt(z10 ? 1 : 0);
        parcelM3750A.writeLong(j10);
        Parcel parcelM3751s = m3751s(parcelM3750A, 7);
        InterfaceC23743a interfaceC23743aM30097A = InterfaceC23743a.a.m30097A(parcelM3751s.readStrongBinder());
        parcelM3751s.recycle();
        return interfaceC23743aM30097A;
    }

    /* JADX INFO: renamed from: O3 */
    public final InterfaceC23743a m30698O3(BinderC23744b binderC23744b, String str, int i10, BinderC23744b binderC23744b2) throws RemoteException {
        Parcel parcelM3750A = m3750A();
        C2391j.m3763b(parcelM3750A, binderC23744b);
        parcelM3750A.writeString(str);
        parcelM3750A.writeInt(i10);
        C2391j.m3763b(parcelM3750A, binderC23744b2);
        Parcel parcelM3751s = m3751s(parcelM3750A, 8);
        InterfaceC23743a interfaceC23743aM30097A = InterfaceC23743a.a.m30097A(parcelM3751s.readStrongBinder());
        parcelM3751s.recycle();
        return interfaceC23743aM30097A;
    }

    /* JADX INFO: renamed from: j1 */
    public final InterfaceC23743a m30699j1(BinderC23744b binderC23744b, String str, int i10) throws RemoteException {
        Parcel parcelM3750A = m3750A();
        C2391j.m3763b(parcelM3750A, binderC23744b);
        parcelM3750A.writeString(str);
        parcelM3750A.writeInt(i10);
        Parcel parcelM3751s = m3751s(parcelM3750A, 2);
        InterfaceC23743a interfaceC23743aM30097A = InterfaceC23743a.a.m30097A(parcelM3751s.readStrongBinder());
        parcelM3751s.recycle();
        return interfaceC23743aM30097A;
    }
}
