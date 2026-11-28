package p082de;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4352a;
import p441ve.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends C4352a implements J {
    @Override // p082de.J
    public final a e() throws RemoteException {
        Parcel parcelA = A(s(), 2);
        a aVarA = a.AbstractBinderC0855a.A(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarA;
    }
}
