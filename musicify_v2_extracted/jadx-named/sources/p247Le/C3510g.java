package p247Le;

import android.location.Location;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: Le.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3510g extends C3504a implements InterfaceC3511h {
    @Override // p247Le.InterfaceC3511h
    /* JADX INFO: renamed from: A1 */
    public final void mo5447A1(C3522s c3522s) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f11829g);
        int i10 = C3524u.f11856a;
        parcelObtain.writeInt(1);
        c3522s.writeToParcel(parcelObtain, 0);
        m5441A(parcelObtain, 59);
    }

    @Override // p247Le.InterfaceC3511h
    /* JADX INFO: renamed from: U0 */
    public final void mo5448U0(C3529z c3529z) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f11829g);
        int i10 = C3524u.f11856a;
        parcelObtain.writeInt(1);
        c3529z.writeToParcel(parcelObtain, 0);
        m5441A(parcelObtain, 75);
    }

    @Override // p247Le.InterfaceC3511h
    /* JADX INFO: renamed from: l */
    public final Location mo5449l() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f11829g);
        Parcel parcelM5442s = m5442s(parcelObtain, 7);
        Location location = (Location) C3524u.m5456a(parcelM5442s, Location.CREATOR);
        parcelM5442s.recycle();
        return location;
    }

    @Override // p247Le.InterfaceC3511h
    /* JADX INFO: renamed from: w0 */
    public final Location mo5450w0(String str) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f11829g);
        parcelObtain.writeString(str);
        Parcel parcelM5442s = m5442s(parcelObtain, 80);
        Location location = (Location) C3524u.m5456a(parcelM5442s, Location.CREATOR);
        parcelM5442s.recycle();
        return location;
    }
}
