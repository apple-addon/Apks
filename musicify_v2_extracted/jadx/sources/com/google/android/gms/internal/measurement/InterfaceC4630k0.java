package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC4630k0 extends IInterface {
    void beginAdUnitExposure(String str, long j10) throws RemoteException;

    void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException;

    void clearMeasurementEnabled(long j10) throws RemoteException;

    void endAdUnitExposure(String str, long j10) throws RemoteException;

    void generateEventId(InterfaceC4665p0 interfaceC4665p0) throws RemoteException;

    void getAppInstanceId(InterfaceC4665p0 interfaceC4665p0) throws RemoteException;

    void getCachedAppInstanceId(InterfaceC4665p0 interfaceC4665p0) throws RemoteException;

    void getConditionalUserProperties(String str, String str2, InterfaceC4665p0 interfaceC4665p0) throws RemoteException;

    void getCurrentScreenClass(InterfaceC4665p0 interfaceC4665p0) throws RemoteException;

    void getCurrentScreenName(InterfaceC4665p0 interfaceC4665p0) throws RemoteException;

    void getGmpAppId(InterfaceC4665p0 interfaceC4665p0) throws RemoteException;

    void getMaxUserProperties(String str, InterfaceC4665p0 interfaceC4665p0) throws RemoteException;

    void getSessionId(InterfaceC4665p0 interfaceC4665p0) throws RemoteException;

    void getTestFlag(InterfaceC4665p0 interfaceC4665p0, int i10) throws RemoteException;

    void getUserProperties(String str, String str2, boolean z10, InterfaceC4665p0 interfaceC4665p0) throws RemoteException;

    void initForTests(Map map) throws RemoteException;

    void initialize(p441ve.a aVar, C4720x0 c4720x0, long j10) throws RemoteException;

    void isDataCollectionEnabled(InterfaceC4665p0 interfaceC4665p0) throws RemoteException;

    void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) throws RemoteException;

    void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC4665p0 interfaceC4665p0, long j10) throws RemoteException;

    void logHealthData(int i10, String str, p441ve.a aVar, p441ve.a aVar2, p441ve.a aVar3) throws RemoteException;

    void onActivityCreated(p441ve.a aVar, Bundle bundle, long j10) throws RemoteException;

    void onActivityCreatedByScionActivityInfo(A0 a10, Bundle bundle, long j10) throws RemoteException;

    void onActivityDestroyed(p441ve.a aVar, long j10) throws RemoteException;

    void onActivityDestroyedByScionActivityInfo(A0 a10, long j10) throws RemoteException;

    void onActivityPaused(p441ve.a aVar, long j10) throws RemoteException;

    void onActivityPausedByScionActivityInfo(A0 a10, long j10) throws RemoteException;

    void onActivityResumed(p441ve.a aVar, long j10) throws RemoteException;

    void onActivityResumedByScionActivityInfo(A0 a10, long j10) throws RemoteException;

    void onActivitySaveInstanceState(p441ve.a aVar, InterfaceC4665p0 interfaceC4665p0, long j10) throws RemoteException;

    void onActivitySaveInstanceStateByScionActivityInfo(A0 a10, InterfaceC4665p0 interfaceC4665p0, long j10) throws RemoteException;

    void onActivityStarted(p441ve.a aVar, long j10) throws RemoteException;

    void onActivityStartedByScionActivityInfo(A0 a10, long j10) throws RemoteException;

    void onActivityStopped(p441ve.a aVar, long j10) throws RemoteException;

    void onActivityStoppedByScionActivityInfo(A0 a10, long j10) throws RemoteException;

    void performAction(Bundle bundle, InterfaceC4665p0 interfaceC4665p0, long j10) throws RemoteException;

    void registerOnMeasurementEventListener(InterfaceC4699u0 interfaceC4699u0) throws RemoteException;

    void resetAnalyticsData(long j10) throws RemoteException;

    void retrieveAndUploadBatches(InterfaceC4672q0 interfaceC4672q0) throws RemoteException;

    void setConditionalUserProperty(Bundle bundle, long j10) throws RemoteException;

    void setConsent(Bundle bundle, long j10) throws RemoteException;

    void setConsentThirdParty(Bundle bundle, long j10) throws RemoteException;

    void setCurrentScreen(p441ve.a aVar, String str, String str2, long j10) throws RemoteException;

    void setCurrentScreenByScionActivityInfo(A0 a10, String str, String str2, long j10) throws RemoteException;

    void setDataCollectionEnabled(boolean z10) throws RemoteException;

    void setDefaultEventParameters(Bundle bundle) throws RemoteException;

    void setEventInterceptor(InterfaceC4699u0 interfaceC4699u0) throws RemoteException;

    void setInstanceIdProvider(InterfaceC4706v0 interfaceC4706v0) throws RemoteException;

    void setMeasurementEnabled(boolean z10, long j10) throws RemoteException;

    void setMinimumSessionDuration(long j10) throws RemoteException;

    void setSessionTimeoutDuration(long j10) throws RemoteException;

    void setSgtmDebugInfo(Intent intent) throws RemoteException;

    void setUserId(String str, long j10) throws RemoteException;

    void setUserProperty(String str, String str2, p441ve.a aVar, boolean z10, long j10) throws RemoteException;

    void unregisterOnMeasurementEventListener(InterfaceC4699u0 interfaceC4699u0) throws RemoteException;
}
