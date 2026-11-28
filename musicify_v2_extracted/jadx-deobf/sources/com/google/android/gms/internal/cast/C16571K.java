package com.google.android.gms.internal.cast;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.apple.android.music.playback.C13449BR;
import ee.AbstractBinderC18285f;
import ee.BinderC18282c;
import ee.C18284e;
import ee.InterfaceC18286g;
import java.util.HashMap;
import p582ce.AbstractBinderC10287C;
import p582ce.AbstractBinderC10325r;
import p582ce.AbstractBinderC10328u;
import p582ce.AbstractBinderC10333z;
import p582ce.BinderC10294J;
import p582ce.BinderC10305V;
import p582ce.C10286B;
import p582ce.C10310c;
import p582ce.C10324q;
import p582ce.C10327t;
import p582ce.C10332y;
import p582ce.InterfaceC10285A;
import p582ce.InterfaceC10288D;
import p582ce.InterfaceC10326s;
import p582ce.InterfaceC10329v;
import ve.BinderC23744b;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16571K extends C16698a implements InterfaceC16579L {
    @Override // com.google.android.gms.internal.cast.InterfaceC16579L
    /* JADX INFO: renamed from: J0 */
    public final InterfaceC18286g mo20399J0(BinderC23744b binderC23744b, BinderC23744b binderC23744b2, BinderC18282c binderC18282c, int i10, int i11) throws RemoteException {
        InterfaceC18286g c18284e;
        Parcel parcelM20487s = m20487s();
        C16717c0.m20496c(parcelM20487s, binderC23744b);
        C16717c0.m20496c(parcelM20487s, binderC23744b2);
        C16717c0.m20496c(parcelM20487s, binderC18282c);
        parcelM20487s.writeInt(i10);
        parcelM20487s.writeInt(i11);
        parcelM20487s.writeInt(0);
        parcelM20487s.writeLong(2097152L);
        parcelM20487s.writeInt(5);
        parcelM20487s.writeInt(C13449BR.pointerCenterX);
        parcelM20487s.writeInt(10000);
        Parcel parcelM20484A = m20484A(parcelM20487s, 7);
        IBinder strongBinder = parcelM20484A.readStrongBinder();
        int i12 = AbstractBinderC18285f.f58772f;
        if (strongBinder == null) {
            c18284e = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            c18284e = iInterfaceQueryLocalInterface instanceof InterfaceC18286g ? (InterfaceC18286g) iInterfaceQueryLocalInterface : new C18284e(strongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
        }
        parcelM20484A.recycle();
        return c18284e;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16579L
    /* JADX INFO: renamed from: R */
    public final InterfaceC10288D mo20400R(String str, String str2, BinderC10294J binderC10294J) throws RemoteException {
        InterfaceC10288D c10286b;
        Parcel parcelM20487s = m20487s();
        parcelM20487s.writeString(str);
        parcelM20487s.writeString(str2);
        C16717c0.m20496c(parcelM20487s, binderC10294J);
        Parcel parcelM20484A = m20484A(parcelM20487s, 2);
        IBinder strongBinder = parcelM20484A.readStrongBinder();
        int i10 = AbstractBinderC10287C.f37781f;
        if (strongBinder == null) {
            c10286b = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            c10286b = iInterfaceQueryLocalInterface instanceof InterfaceC10288D ? (InterfaceC10288D) iInterfaceQueryLocalInterface : new C10286B(strongBinder, "com.google.android.gms.cast.framework.ISession");
        }
        parcelM20484A.recycle();
        return c10286b;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16579L
    /* JADX INFO: renamed from: R2 */
    public final InterfaceC18286g mo20401R2(BinderC23744b binderC23744b, BinderC18282c binderC18282c, int i10, int i11) throws RemoteException {
        InterfaceC18286g c18284e;
        Parcel parcelM20487s = m20487s();
        C16717c0.m20496c(parcelM20487s, binderC23744b);
        C16717c0.m20496c(parcelM20487s, binderC18282c);
        parcelM20487s.writeInt(i10);
        parcelM20487s.writeInt(i11);
        parcelM20487s.writeInt(0);
        parcelM20487s.writeLong(2097152L);
        parcelM20487s.writeInt(5);
        parcelM20487s.writeInt(C13449BR.pointerCenterX);
        parcelM20487s.writeInt(10000);
        Parcel parcelM20484A = m20484A(parcelM20487s, 6);
        IBinder strongBinder = parcelM20484A.readStrongBinder();
        int i12 = AbstractBinderC18285f.f58772f;
        if (strongBinder == null) {
            c18284e = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            c18284e = iInterfaceQueryLocalInterface instanceof InterfaceC18286g ? (InterfaceC18286g) iInterfaceQueryLocalInterface : new C18284e(strongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
        }
        parcelM20484A.recycle();
        return c18284e;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16579L
    /* JADX INFO: renamed from: U1 */
    public final InterfaceC10326s mo20402U1(BinderC23744b binderC23744b, C10310c c10310c, BinderC16690Z binderC16690Z, HashMap map) throws RemoteException {
        InterfaceC10326s c10324q;
        Parcel parcelM20487s = m20487s();
        C16717c0.m20496c(parcelM20487s, binderC23744b);
        C16717c0.m20495b(parcelM20487s, c10310c);
        C16717c0.m20496c(parcelM20487s, binderC16690Z);
        parcelM20487s.writeMap(map);
        Parcel parcelM20484A = m20484A(parcelM20487s, 1);
        IBinder strongBinder = parcelM20484A.readStrongBinder();
        int i10 = AbstractBinderC10325r.f37861f;
        if (strongBinder == null) {
            c10324q = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            c10324q = iInterfaceQueryLocalInterface instanceof InterfaceC10326s ? (InterfaceC10326s) iInterfaceQueryLocalInterface : new C10324q(strongBinder, "com.google.android.gms.cast.framework.ICastContext");
        }
        parcelM20484A.recycle();
        return c10324q;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16579L
    /* JADX INFO: renamed from: Z1 */
    public final InterfaceC10329v mo20403Z1(C10310c c10310c, InterfaceC23743a interfaceC23743a, BinderC10305V binderC10305V) throws RemoteException {
        InterfaceC10329v c10327t;
        Parcel parcelM20487s = m20487s();
        C16717c0.m20495b(parcelM20487s, c10310c);
        C16717c0.m20496c(parcelM20487s, interfaceC23743a);
        C16717c0.m20496c(parcelM20487s, binderC10305V);
        Parcel parcelM20484A = m20484A(parcelM20487s, 3);
        IBinder strongBinder = parcelM20484A.readStrongBinder();
        int i10 = AbstractBinderC10328u.f37862f;
        if (strongBinder == null) {
            c10327t = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            c10327t = iInterfaceQueryLocalInterface instanceof InterfaceC10329v ? (InterfaceC10329v) iInterfaceQueryLocalInterface : new C10327t(strongBinder, "com.google.android.gms.cast.framework.ICastSession");
        }
        parcelM20484A.recycle();
        return c10327t;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16579L
    /* JADX INFO: renamed from: d */
    public final int mo20404d() throws RemoteException {
        Parcel parcelM20484A = m20484A(m20487s(), 8);
        int i10 = parcelM20484A.readInt();
        parcelM20484A.recycle();
        return i10;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16579L
    /* JADX INFO: renamed from: h0 */
    public final InterfaceC10285A mo20405h0(BinderC23744b binderC23744b, InterfaceC23743a interfaceC23743a, InterfaceC23743a interfaceC23743a2) throws RemoteException {
        InterfaceC10285A c10332y;
        Parcel parcelM20487s = m20487s();
        C16717c0.m20496c(parcelM20487s, binderC23744b);
        C16717c0.m20496c(parcelM20487s, interfaceC23743a);
        C16717c0.m20496c(parcelM20487s, interfaceC23743a2);
        Parcel parcelM20484A = m20484A(parcelM20487s, 5);
        IBinder strongBinder = parcelM20484A.readStrongBinder();
        int i10 = AbstractBinderC10333z.f37863f;
        if (strongBinder == null) {
            c10332y = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            c10332y = iInterfaceQueryLocalInterface instanceof InterfaceC10285A ? (InterfaceC10285A) iInterfaceQueryLocalInterface : new C10332y(strongBinder, "com.google.android.gms.cast.framework.IReconnectionService");
        }
        parcelM20484A.recycle();
        return c10332y;
    }
}
