package Le;

import android.location.Location;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends C1638a implements h {
    @Override // Le.h
    public final void A1(s sVar) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f11694g);
        int i10 = u.f11720a;
        parcelObtain.writeInt(1);
        sVar.writeToParcel(parcelObtain, 0);
        A(parcelObtain, 59);
    }

    @Override // Le.h
    public final void U0(z zVar) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f11694g);
        int i10 = u.f11720a;
        parcelObtain.writeInt(1);
        zVar.writeToParcel(parcelObtain, 0);
        A(parcelObtain, 75);
    }

    @Override // Le.h
    public final Location l() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f11694g);
        Parcel parcelS = s(parcelObtain, 7);
        Location location = (Location) u.a(parcelS, Location.CREATOR);
        parcelS.recycle();
        return location;
    }

    @Override // Le.h
    public final Location w0(String str) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f11694g);
        parcelObtain.writeString(str);
        Parcel parcelS = s(parcelObtain, 80);
        Location location = (Location) u.a(parcelS, Location.CREATOR);
        parcelS.recycle();
        return location;
    }
}
