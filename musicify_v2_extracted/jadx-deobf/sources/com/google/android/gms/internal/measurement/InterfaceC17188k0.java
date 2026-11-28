package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Map;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC17188k0 extends IInterface {
    void beginAdUnitExposure(String str, long j10) throws RemoteException;

    void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException;

    void clearMeasurementEnabled(long j10) throws RemoteException;

    void endAdUnitExposure(String str, long j10) throws RemoteException;

    void generateEventId(InterfaceC17223p0 interfaceC17223p0) throws RemoteException;

    void getAppInstanceId(InterfaceC17223p0 interfaceC17223p0) throws RemoteException;

    void getCachedAppInstanceId(InterfaceC17223p0 interfaceC17223p0) throws RemoteException;

    void getConditionalUserProperties(String str, String str2, InterfaceC17223p0 interfaceC17223p0) throws RemoteException;

    void getCurrentScreenClass(InterfaceC17223p0 interfaceC17223p0) throws RemoteException;

    void getCurrentScreenName(InterfaceC17223p0 interfaceC17223p0) throws RemoteException;

    void getGmpAppId(InterfaceC17223p0 interfaceC17223p0) throws RemoteException;

    void getMaxUserProperties(String str, InterfaceC17223p0 interfaceC17223p0) throws RemoteException;

    void getSessionId(InterfaceC17223p0 interfaceC17223p0) throws RemoteException;

    void getTestFlag(InterfaceC17223p0 interfaceC17223p0, int i10) throws RemoteException;

    void getUserProperties(String str, String str2, boolean z10, InterfaceC17223p0 interfaceC17223p0) throws RemoteException;

    void initForTests(Map map) throws RemoteException;

    void initialize(InterfaceC23743a interfaceC23743a, C17279x0 c17279x0, long j10) throws RemoteException;

    void isDataCollectionEnabled(InterfaceC17223p0 interfaceC17223p0) throws RemoteException;

    void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) throws RemoteException;

    void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC17223p0 interfaceC17223p0, long j10) throws RemoteException;

    void logHealthData(int i10, String str, InterfaceC23743a interfaceC23743a, InterfaceC23743a interfaceC23743a2, InterfaceC23743a interfaceC23743a3) throws RemoteException;

    void onActivityCreated(InterfaceC23743a interfaceC23743a, Bundle bundle, long j10) throws RemoteException;

    void onActivityCreatedByScionActivityInfo(C16931A0 c16931a0, Bundle bundle, long j10) throws RemoteException;

    void onActivityDestroyed(InterfaceC23743a interfaceC23743a, long j10) throws RemoteException;

    void onActivityDestroyedByScionActivityInfo(C16931A0 c16931a0, long j10) throws RemoteException;

    void onActivityPaused(InterfaceC23743a interfaceC23743a, long j10) throws RemoteException;

    void onActivityPausedByScionActivityInfo(C16931A0 c16931a0, long j10) throws RemoteException;

    void onActivityResumed(InterfaceC23743a interfaceC23743a, long j10) throws RemoteException;

    void onActivityResumedByScionActivityInfo(C16931A0 c16931a0, long j10) throws RemoteException;

    void onActivitySaveInstanceState(InterfaceC23743a interfaceC23743a, InterfaceC17223p0 interfaceC17223p0, long j10) throws RemoteException;

    void onActivitySaveInstanceStateByScionActivityInfo(C16931A0 c16931a0, InterfaceC17223p0 interfaceC17223p0, long j10) throws RemoteException;

    void onActivityStarted(InterfaceC23743a interfaceC23743a, long j10) throws RemoteException;

    void onActivityStartedByScionActivityInfo(C16931A0 c16931a0, long j10) throws RemoteException;

    void onActivityStopped(InterfaceC23743a interfaceC23743a, long j10) throws RemoteException;

    void onActivityStoppedByScionActivityInfo(C16931A0 c16931a0, long j10) throws RemoteException;

    void performAction(Bundle bundle, InterfaceC17223p0 interfaceC17223p0, long j10) throws RemoteException;

    void registerOnMeasurementEventListener(InterfaceC17258u0 interfaceC17258u0) throws RemoteException;

    void resetAnalyticsData(long j10) throws RemoteException;

    void retrieveAndUploadBatches(InterfaceC17230q0 interfaceC17230q0) throws RemoteException;

    void setConditionalUserProperty(Bundle bundle, long j10) throws RemoteException;

    void setConsent(Bundle bundle, long j10) throws RemoteException;

    void setConsentThirdParty(Bundle bundle, long j10) throws RemoteException;

    void setCurrentScreen(InterfaceC23743a interfaceC23743a, String str, String str2, long j10) throws RemoteException;

    void setCurrentScreenByScionActivityInfo(C16931A0 c16931a0, String str, String str2, long j10) throws RemoteException;

    void setDataCollectionEnabled(boolean z10) throws RemoteException;

    void setDefaultEventParameters(Bundle bundle) throws RemoteException;

    void setEventInterceptor(InterfaceC17258u0 interfaceC17258u0) throws RemoteException;

    void setInstanceIdProvider(InterfaceC17265v0 interfaceC17265v0) throws RemoteException;

    void setMeasurementEnabled(boolean z10, long j10) throws RemoteException;

    void setMinimumSessionDuration(long j10) throws RemoteException;

    void setSessionTimeoutDuration(long j10) throws RemoteException;

    void setSgtmDebugInfo(Intent intent) throws RemoteException;

    void setUserId(String str, long j10) throws RemoteException;

    void setUserProperty(String str, String str2, InterfaceC23743a interfaceC23743a, boolean z10, long j10) throws RemoteException;

    void unregisterOnMeasurementEventListener(InterfaceC17258u0 interfaceC17258u0) throws RemoteException;
}
