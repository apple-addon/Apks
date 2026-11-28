package com.google.android.gms.internal.cast;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.apple.android.music.playback.BR;
import java.util.HashMap;
import p060ce.AbstractBinderC3220u;
import p060ce.C3203c;
import p060ce.C3217q;
import p060ce.C3219t;
import p060ce.InterfaceC3218s;
import p060ce.InterfaceC3221v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends C4352a implements L {
    @Override // com.google.android.gms.internal.cast.L
    public final p104ee.g J0(p441ve.b bVar, p441ve.b bVar2, p104ee.c cVar, int i10, int i11) throws RemoteException {
        p104ee.g eVar;
        Parcel parcelS = s();
        C4369c0.c(parcelS, bVar);
        C4369c0.c(parcelS, bVar2);
        C4369c0.c(parcelS, cVar);
        parcelS.writeInt(i10);
        parcelS.writeInt(i11);
        parcelS.writeInt(0);
        parcelS.writeLong(2097152L);
        parcelS.writeInt(5);
        parcelS.writeInt(BR.pointerCenterX);
        parcelS.writeInt(10000);
        Parcel parcelA = A(parcelS, 7);
        IBinder strongBinder = parcelA.readStrongBinder();
        int i12 = p104ee.f.f57255f;
        if (strongBinder == null) {
            eVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            eVar = iInterfaceQueryLocalInterface instanceof p104ee.g ? (p104ee.g) iInterfaceQueryLocalInterface : new p104ee.e(strongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
        }
        parcelA.recycle();
        return eVar;
    }

    @Override // com.google.android.gms.internal.cast.L
    public final p060ce.D R(String str, String str2, p060ce.J j10) throws RemoteException {
        p060ce.D b10;
        Parcel parcelS = s();
        parcelS.writeString(str);
        parcelS.writeString(str2);
        C4369c0.c(parcelS, j10);
        Parcel parcelA = A(parcelS, 2);
        IBinder strongBinder = parcelA.readStrongBinder();
        int i10 = p060ce.C.f37202f;
        if (strongBinder == null) {
            b10 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            b10 = iInterfaceQueryLocalInterface instanceof p060ce.D ? (p060ce.D) iInterfaceQueryLocalInterface : new p060ce.B(strongBinder, "com.google.android.gms.cast.framework.ISession");
        }
        parcelA.recycle();
        return b10;
    }

    @Override // com.google.android.gms.internal.cast.L
    public final p104ee.g R2(p441ve.b bVar, p104ee.c cVar, int i10, int i11) throws RemoteException {
        p104ee.g eVar;
        Parcel parcelS = s();
        C4369c0.c(parcelS, bVar);
        C4369c0.c(parcelS, cVar);
        parcelS.writeInt(i10);
        parcelS.writeInt(i11);
        parcelS.writeInt(0);
        parcelS.writeLong(2097152L);
        parcelS.writeInt(5);
        parcelS.writeInt(BR.pointerCenterX);
        parcelS.writeInt(10000);
        Parcel parcelA = A(parcelS, 6);
        IBinder strongBinder = parcelA.readStrongBinder();
        int i12 = p104ee.f.f57255f;
        if (strongBinder == null) {
            eVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            eVar = iInterfaceQueryLocalInterface instanceof p104ee.g ? (p104ee.g) iInterfaceQueryLocalInterface : new p104ee.e(strongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
        }
        parcelA.recycle();
        return eVar;
    }

    @Override // com.google.android.gms.internal.cast.L
    public final InterfaceC3218s U1(p441ve.b bVar, C3203c c3203c, Z z10, HashMap map) throws RemoteException {
        InterfaceC3218s c3217q;
        Parcel parcelS = s();
        C4369c0.c(parcelS, bVar);
        C4369c0.b(parcelS, c3203c);
        C4369c0.c(parcelS, z10);
        parcelS.writeMap(map);
        Parcel parcelA = A(parcelS, 1);
        IBinder strongBinder = parcelA.readStrongBinder();
        int i10 = p060ce.r.f37279f;
        if (strongBinder == null) {
            c3217q = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            c3217q = iInterfaceQueryLocalInterface instanceof InterfaceC3218s ? (InterfaceC3218s) iInterfaceQueryLocalInterface : new C3217q(strongBinder, "com.google.android.gms.cast.framework.ICastContext");
        }
        parcelA.recycle();
        return c3217q;
    }

    @Override // com.google.android.gms.internal.cast.L
    public final InterfaceC3221v Z1(C3203c c3203c, p441ve.a aVar, p060ce.V v9) throws RemoteException {
        InterfaceC3221v c3219t;
        Parcel parcelS = s();
        C4369c0.b(parcelS, c3203c);
        C4369c0.c(parcelS, aVar);
        C4369c0.c(parcelS, v9);
        Parcel parcelA = A(parcelS, 3);
        IBinder strongBinder = parcelA.readStrongBinder();
        int i10 = AbstractBinderC3220u.f37280f;
        if (strongBinder == null) {
            c3219t = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            c3219t = iInterfaceQueryLocalInterface instanceof InterfaceC3221v ? (InterfaceC3221v) iInterfaceQueryLocalInterface : new C3219t(strongBinder, "com.google.android.gms.cast.framework.ICastSession");
        }
        parcelA.recycle();
        return c3219t;
    }

    @Override // com.google.android.gms.internal.cast.L
    public final int d() throws RemoteException {
        Parcel parcelA = A(s(), 8);
        int i10 = parcelA.readInt();
        parcelA.recycle();
        return i10;
    }

    @Override // com.google.android.gms.internal.cast.L
    public final p060ce.A h0(p441ve.b bVar, p441ve.a aVar, p441ve.a aVar2) throws RemoteException {
        p060ce.A yVar;
        Parcel parcelS = s();
        C4369c0.c(parcelS, bVar);
        C4369c0.c(parcelS, aVar);
        C4369c0.c(parcelS, aVar2);
        Parcel parcelA = A(parcelS, 5);
        IBinder strongBinder = parcelA.readStrongBinder();
        int i10 = p060ce.z.f37281f;
        if (strongBinder == null) {
            yVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            yVar = iInterfaceQueryLocalInterface instanceof p060ce.A ? (p060ce.A) iInterfaceQueryLocalInterface : new p060ce.y(strongBinder, "com.google.android.gms.cast.framework.IReconnectionService");
        }
        parcelA.recycle();
        return yVar;
    }
}
