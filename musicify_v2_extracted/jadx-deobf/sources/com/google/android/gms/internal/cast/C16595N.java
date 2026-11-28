package com.google.android.gms.internal.cast;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16595N extends C16698a implements InterfaceC16603O {
    @Override // com.google.android.gms.internal.cast.InterfaceC16603O
    /* JADX INFO: renamed from: D0 */
    public final void mo20437D0(String str, Bundle bundle) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        parcelM20487s.writeString(str);
        C16717c0.m20495b(parcelM20487s, bundle);
        m20486j1(parcelM20487s, 1);
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16603O
    /* JADX INFO: renamed from: I */
    public final void mo20438I(String str, Bundle bundle) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        parcelM20487s.writeString(str);
        C16717c0.m20495b(parcelM20487s, bundle);
        m20486j1(parcelM20487s, 4);
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16603O
    /* JADX INFO: renamed from: L2 */
    public final void mo20439L2(int i10, Bundle bundle, String str, String str2) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        parcelM20487s.writeString(str);
        parcelM20487s.writeString(str2);
        C16717c0.m20495b(parcelM20487s, bundle);
        parcelM20487s.writeInt(i10);
        m20486j1(parcelM20487s, 10);
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16603O
    /* JADX INFO: renamed from: V1 */
    public final void mo20440V1(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        parcelM20487s.writeString(str);
        parcelM20487s.writeString(str2);
        C16717c0.m20495b(parcelM20487s, bundle);
        m20486j1(parcelM20487s, 9);
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16603O
    /* JADX INFO: renamed from: d */
    public final int mo20441d() throws RemoteException {
        Parcel parcelM20484A = m20484A(m20487s(), 7);
        int i10 = parcelM20484A.readInt();
        parcelM20484A.recycle();
        return i10;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16603O
    /* JADX INFO: renamed from: g0 */
    public final void mo20442g0(String str, Bundle bundle) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        parcelM20487s.writeString(str);
        C16717c0.m20495b(parcelM20487s, bundle);
        m20486j1(parcelM20487s, 3);
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16603O
    /* JADX INFO: renamed from: i2 */
    public final void mo20443i2(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        parcelM20487s.writeString(str);
        parcelM20487s.writeString(str2);
        C16717c0.m20495b(parcelM20487s, bundle);
        m20486j1(parcelM20487s, 8);
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16603O
    /* JADX INFO: renamed from: s0 */
    public final void mo20444s0(String str, Bundle bundle) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        parcelM20487s.writeString(str);
        C16717c0.m20495b(parcelM20487s, bundle);
        m20486j1(parcelM20487s, 2);
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16603O
    /* JADX INFO: renamed from: s1 */
    public final void mo20445s1(String str, int i10, Bundle bundle) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        parcelM20487s.writeString(str);
        C16717c0.m20495b(parcelM20487s, bundle);
        parcelM20487s.writeInt(i10);
        m20486j1(parcelM20487s, 6);
    }
}
