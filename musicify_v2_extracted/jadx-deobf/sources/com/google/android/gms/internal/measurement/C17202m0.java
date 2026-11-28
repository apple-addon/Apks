package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.firebase.messaging.Constants;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17202m0 extends C17055S implements InterfaceC17188k0 {
    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void beginAdUnitExposure(String str, long j10) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeString(str);
        parcelM21268s.writeLong(j10);
        m21267j1(parcelM21268s, 23);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeString(str);
        parcelM21268s.writeString(str2);
        C17069U.m21330c(parcelM21268s, bundle);
        m21267j1(parcelM21268s, 9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void endAdUnitExposure(String str, long j10) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeString(str);
        parcelM21268s.writeLong(j10);
        m21267j1(parcelM21268s, 24);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void generateEventId(InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21329b(parcelM21268s, interfaceC17223p0);
        m21267j1(parcelM21268s, 22);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void getCachedAppInstanceId(InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21329b(parcelM21268s, interfaceC17223p0);
        m21267j1(parcelM21268s, 19);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void getConditionalUserProperties(String str, String str2, InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeString(str);
        parcelM21268s.writeString(str2);
        C17069U.m21329b(parcelM21268s, interfaceC17223p0);
        m21267j1(parcelM21268s, 10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void getCurrentScreenClass(InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21329b(parcelM21268s, interfaceC17223p0);
        m21267j1(parcelM21268s, 17);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void getCurrentScreenName(InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21329b(parcelM21268s, interfaceC17223p0);
        m21267j1(parcelM21268s, 16);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void getGmpAppId(InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21329b(parcelM21268s, interfaceC17223p0);
        m21267j1(parcelM21268s, 21);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void getMaxUserProperties(String str, InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeString(str);
        C17069U.m21329b(parcelM21268s, interfaceC17223p0);
        m21267j1(parcelM21268s, 6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void getUserProperties(String str, String str2, boolean z10, InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeString(str);
        parcelM21268s.writeString(str2);
        ClassLoader classLoader = C17069U.f55051a;
        parcelM21268s.writeInt(z10 ? 1 : 0);
        C17069U.m21329b(parcelM21268s, interfaceC17223p0);
        m21267j1(parcelM21268s, 5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void initialize(InterfaceC23743a interfaceC23743a, C17279x0 c17279x0, long j10) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21329b(parcelM21268s, interfaceC23743a);
        C17069U.m21330c(parcelM21268s, c17279x0);
        parcelM21268s.writeLong(j10);
        m21267j1(parcelM21268s, 1);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeString(str);
        parcelM21268s.writeString(str2);
        C17069U.m21330c(parcelM21268s, bundle);
        parcelM21268s.writeInt(1);
        parcelM21268s.writeInt(1);
        parcelM21268s.writeLong(j10);
        m21267j1(parcelM21268s, 2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void logHealthData(int i10, String str, InterfaceC23743a interfaceC23743a, InterfaceC23743a interfaceC23743a2, InterfaceC23743a interfaceC23743a3) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeInt(5);
        parcelM21268s.writeString("Error with data collection. Data lost.");
        C17069U.m21329b(parcelM21268s, interfaceC23743a);
        C17069U.m21329b(parcelM21268s, interfaceC23743a2);
        C17069U.m21329b(parcelM21268s, interfaceC23743a3);
        m21267j1(parcelM21268s, 33);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void onActivityCreatedByScionActivityInfo(C16931A0 c16931a0, Bundle bundle, long j10) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c16931a0);
        C17069U.m21330c(parcelM21268s, bundle);
        parcelM21268s.writeLong(j10);
        m21267j1(parcelM21268s, 53);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void onActivityDestroyedByScionActivityInfo(C16931A0 c16931a0, long j10) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c16931a0);
        parcelM21268s.writeLong(j10);
        m21267j1(parcelM21268s, 54);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void onActivityPausedByScionActivityInfo(C16931A0 c16931a0, long j10) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c16931a0);
        parcelM21268s.writeLong(j10);
        m21267j1(parcelM21268s, 55);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void onActivityResumedByScionActivityInfo(C16931A0 c16931a0, long j10) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c16931a0);
        parcelM21268s.writeLong(j10);
        m21267j1(parcelM21268s, 56);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void onActivitySaveInstanceStateByScionActivityInfo(C16931A0 c16931a0, InterfaceC17223p0 interfaceC17223p0, long j10) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c16931a0);
        C17069U.m21329b(parcelM21268s, interfaceC17223p0);
        parcelM21268s.writeLong(j10);
        m21267j1(parcelM21268s, 57);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void onActivityStartedByScionActivityInfo(C16931A0 c16931a0, long j10) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c16931a0);
        parcelM21268s.writeLong(j10);
        m21267j1(parcelM21268s, 51);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void onActivityStoppedByScionActivityInfo(C16931A0 c16931a0, long j10) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c16931a0);
        parcelM21268s.writeLong(j10);
        m21267j1(parcelM21268s, 52);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void registerOnMeasurementEventListener(InterfaceC17258u0 interfaceC17258u0) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21329b(parcelM21268s, interfaceC17258u0);
        m21267j1(parcelM21268s, 35);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void retrieveAndUploadBatches(InterfaceC17230q0 interfaceC17230q0) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21329b(parcelM21268s, interfaceC17230q0);
        m21267j1(parcelM21268s, 58);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void setConditionalUserProperty(Bundle bundle, long j10) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, bundle);
        parcelM21268s.writeLong(j10);
        m21267j1(parcelM21268s, 8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void setCurrentScreenByScionActivityInfo(C16931A0 c16931a0, String str, String str2, long j10) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c16931a0);
        parcelM21268s.writeString(str);
        parcelM21268s.writeString(str2);
        parcelM21268s.writeLong(j10);
        m21267j1(parcelM21268s, 50);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void setDataCollectionEnabled(boolean z10) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public final void setUserProperty(String str, String str2, InterfaceC23743a interfaceC23743a, boolean z10, long j10) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeString(Constants.ScionAnalytics.ORIGIN_FCM);
        parcelM21268s.writeString(Constants.ScionAnalytics.USER_PROPERTY_FIREBASE_LAST_NOTIFICATION);
        C17069U.m21329b(parcelM21268s, interfaceC23743a);
        parcelM21268s.writeInt(1);
        parcelM21268s.writeLong(j10);
        m21267j1(parcelM21268s, 4);
    }
}
