package de;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C16698a;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: de.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18097A extends C16698a implements InterfaceC18106J {
    @Override // de.InterfaceC18106J
    /* JADX INFO: renamed from: e */
    public final InterfaceC23743a mo24082e() throws RemoteException {
        Parcel parcelM20484A = m20484A(m20487s(), 2);
        InterfaceC23743a interfaceC23743aM30097A = InterfaceC23743a.a.m30097A(parcelM20484A.readStrongBinder());
        parcelM20484A.recycle();
        return interfaceC23743aM30097A;
    }
}
