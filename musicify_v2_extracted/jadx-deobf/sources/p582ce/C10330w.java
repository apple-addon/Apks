package p582ce;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C16698a;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: ce.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10330w extends C16698a implements InterfaceC10331x {
    @Override // p582ce.InterfaceC10331x
    /* JADX INFO: renamed from: d */
    public final InterfaceC23743a mo14819d() throws RemoteException {
        Parcel parcelM20484A = m20484A(m20487s(), 5);
        InterfaceC23743a interfaceC23743aM30097A = InterfaceC23743a.a.m30097A(parcelM20484A.readStrongBinder());
        parcelM20484A.recycle();
        return interfaceC23743aM30097A;
    }
}
