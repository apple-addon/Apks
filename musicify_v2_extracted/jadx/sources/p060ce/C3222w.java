package p060ce;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4352a;
import p441ve.a;

/* JADX INFO: renamed from: ce.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3222w extends C4352a implements InterfaceC3223x {
    @Override // p060ce.InterfaceC3223x
    public final a d() throws RemoteException {
        Parcel parcelA = A(s(), 5);
        a aVarA = a.AbstractBinderC0855a.A(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarA;
    }
}
