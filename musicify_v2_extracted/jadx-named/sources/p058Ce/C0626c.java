package p058Ce;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: Ce.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0626c extends C0624a implements InterfaceC0628e {
    @Override // p058Ce.InterfaceC0628e
    /* JADX INFO: renamed from: c */
    public final String mo1188c() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        Parcel parcelM1187s = m1187s(parcelObtain, 1);
        String string = parcelM1187s.readString();
        parcelM1187s.recycle();
        return string;
    }

    @Override // p058Ce.InterfaceC0628e
    /* JADX INFO: renamed from: d */
    public final boolean mo1189d() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        int i10 = C0625b.f2129a;
        parcelObtain.writeInt(1);
        Parcel parcelM1187s = m1187s(parcelObtain, 2);
        boolean z10 = parcelM1187s.readInt() != 0;
        parcelM1187s.recycle();
        return z10;
    }
}
