package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.firebase.messaging.Constants;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4644m0 extends S implements InterfaceC4630k0 {
    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void beginAdUnitExposure(String str, long j10) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        parcelS.writeLong(j10);
        j1(parcelS, 23);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        parcelS.writeString(str2);
        U.c(parcelS, bundle);
        j1(parcelS, 9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void endAdUnitExposure(String str, long j10) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        parcelS.writeLong(j10);
        j1(parcelS, 24);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void generateEventId(InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        Parcel parcelS = s();
        U.b(parcelS, interfaceC4665p0);
        j1(parcelS, 22);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void getCachedAppInstanceId(InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        Parcel parcelS = s();
        U.b(parcelS, interfaceC4665p0);
        j1(parcelS, 19);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void getConditionalUserProperties(String str, String str2, InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        parcelS.writeString(str2);
        U.b(parcelS, interfaceC4665p0);
        j1(parcelS, 10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void getCurrentScreenClass(InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        Parcel parcelS = s();
        U.b(parcelS, interfaceC4665p0);
        j1(parcelS, 17);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void getCurrentScreenName(InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        Parcel parcelS = s();
        U.b(parcelS, interfaceC4665p0);
        j1(parcelS, 16);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void getGmpAppId(InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        Parcel parcelS = s();
        U.b(parcelS, interfaceC4665p0);
        j1(parcelS, 21);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void getMaxUserProperties(String str, InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        U.b(parcelS, interfaceC4665p0);
        j1(parcelS, 6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void getUserProperties(String str, String str2, boolean z10, InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        parcelS.writeString(str2);
        ClassLoader classLoader = U.f53608a;
        parcelS.writeInt(z10 ? 1 : 0);
        U.b(parcelS, interfaceC4665p0);
        j1(parcelS, 5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void initialize(p441ve.a aVar, C4720x0 c4720x0, long j10) throws RemoteException {
        Parcel parcelS = s();
        U.b(parcelS, aVar);
        U.c(parcelS, c4720x0);
        parcelS.writeLong(j10);
        j1(parcelS, 1);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        parcelS.writeString(str2);
        U.c(parcelS, bundle);
        parcelS.writeInt(1);
        parcelS.writeInt(1);
        parcelS.writeLong(j10);
        j1(parcelS, 2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void logHealthData(int i10, String str, p441ve.a aVar, p441ve.a aVar2, p441ve.a aVar3) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(5);
        parcelS.writeString("Error with data collection. Data lost.");
        U.b(parcelS, aVar);
        U.b(parcelS, aVar2);
        U.b(parcelS, aVar3);
        j1(parcelS, 33);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void onActivityCreatedByScionActivityInfo(A0 a10, Bundle bundle, long j10) throws RemoteException {
        Parcel parcelS = s();
        U.c(parcelS, a10);
        U.c(parcelS, bundle);
        parcelS.writeLong(j10);
        j1(parcelS, 53);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void onActivityDestroyedByScionActivityInfo(A0 a10, long j10) throws RemoteException {
        Parcel parcelS = s();
        U.c(parcelS, a10);
        parcelS.writeLong(j10);
        j1(parcelS, 54);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void onActivityPausedByScionActivityInfo(A0 a10, long j10) throws RemoteException {
        Parcel parcelS = s();
        U.c(parcelS, a10);
        parcelS.writeLong(j10);
        j1(parcelS, 55);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void onActivityResumedByScionActivityInfo(A0 a10, long j10) throws RemoteException {
        Parcel parcelS = s();
        U.c(parcelS, a10);
        parcelS.writeLong(j10);
        j1(parcelS, 56);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void onActivitySaveInstanceStateByScionActivityInfo(A0 a10, InterfaceC4665p0 interfaceC4665p0, long j10) throws RemoteException {
        Parcel parcelS = s();
        U.c(parcelS, a10);
        U.b(parcelS, interfaceC4665p0);
        parcelS.writeLong(j10);
        j1(parcelS, 57);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void onActivityStartedByScionActivityInfo(A0 a10, long j10) throws RemoteException {
        Parcel parcelS = s();
        U.c(parcelS, a10);
        parcelS.writeLong(j10);
        j1(parcelS, 51);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void onActivityStoppedByScionActivityInfo(A0 a10, long j10) throws RemoteException {
        Parcel parcelS = s();
        U.c(parcelS, a10);
        parcelS.writeLong(j10);
        j1(parcelS, 52);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void registerOnMeasurementEventListener(InterfaceC4699u0 interfaceC4699u0) throws RemoteException {
        Parcel parcelS = s();
        U.b(parcelS, interfaceC4699u0);
        j1(parcelS, 35);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void retrieveAndUploadBatches(InterfaceC4672q0 interfaceC4672q0) throws RemoteException {
        Parcel parcelS = s();
        U.b(parcelS, interfaceC4672q0);
        j1(parcelS, 58);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void setConditionalUserProperty(Bundle bundle, long j10) throws RemoteException {
        Parcel parcelS = s();
        U.c(parcelS, bundle);
        parcelS.writeLong(j10);
        j1(parcelS, 8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void setCurrentScreenByScionActivityInfo(A0 a10, String str, String str2, long j10) throws RemoteException {
        Parcel parcelS = s();
        U.c(parcelS, a10);
        parcelS.writeString(str);
        parcelS.writeString(str2);
        parcelS.writeLong(j10);
        j1(parcelS, 50);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void setDataCollectionEnabled(boolean z10) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void setUserProperty(String str, String str2, p441ve.a aVar, boolean z10, long j10) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(Constants.ScionAnalytics.ORIGIN_FCM);
        parcelS.writeString(Constants.ScionAnalytics.USER_PROPERTY_FIREBASE_LAST_NOTIFICATION);
        U.b(parcelS, aVar);
        parcelS.writeInt(1);
        parcelS.writeLong(j10);
        j1(parcelS, 4);
    }
}
