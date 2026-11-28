package ne;

import android.os.Parcel;
import android.os.RemoteException;
import je.C19503A;
import je.C19505C;
import je.C19507E;
import p185Ie.C2382a;
import p185Ie.C2391j;
import ve.BinderC23744b;

/* JADX INFO: renamed from: ne.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20816J extends C2382a implements InterfaceC20818L {
    @Override // ne.InterfaceC20818L
    /* JADX INFO: renamed from: F0 */
    public final C19505C mo27390F0(C19503A c19503a) throws RemoteException {
        Parcel parcelM3750A = m3750A();
        int i10 = C2391j.f7709a;
        parcelM3750A.writeInt(1);
        c19503a.writeToParcel(parcelM3750A, 0);
        Parcel parcelM3751s = m3751s(parcelM3750A, 6);
        C19505C c19505c = (C19505C) C2391j.m3762a(parcelM3751s, C19505C.CREATOR);
        parcelM3751s.recycle();
        return c19505c;
    }

    @Override // ne.InterfaceC20818L
    /* JADX INFO: renamed from: h */
    public final boolean mo27391h() throws RemoteException {
        Parcel parcelM3751s = m3751s(m3750A(), 7);
        int i10 = C2391j.f7709a;
        boolean z10 = parcelM3751s.readInt() != 0;
        parcelM3751s.recycle();
        return z10;
    }

    @Override // ne.InterfaceC20818L
    /* JADX INFO: renamed from: h3 */
    public final boolean mo27392h3(C19507E c19507e, BinderC23744b binderC23744b) throws RemoteException {
        Parcel parcelM3750A = m3750A();
        int i10 = C2391j.f7709a;
        parcelM3750A.writeInt(1);
        c19507e.writeToParcel(parcelM3750A, 0);
        C2391j.m3763b(parcelM3750A, binderC23744b);
        Parcel parcelM3751s = m3751s(parcelM3750A, 5);
        boolean z10 = parcelM3751s.readInt() != 0;
        parcelM3751s.recycle();
        return z10;
    }
}
