package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC17209n0 extends BinderC17076V implements InterfaceC17188k0 {
    public AbstractBinderC17209n0() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static InterfaceC17188k0 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC17188k0 ? (InterfaceC17188k0) iInterfaceQueryLocalInterface : new C17202m0(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.BinderC17076V
    /* JADX INFO: renamed from: s */
    public final boolean mo7603s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        boolean z10;
        InterfaceC17223p0 c17237r0 = null;
        InterfaceC17230q0 c17244s0 = null;
        InterfaceC17223p0 c17237r1 = null;
        InterfaceC17223p0 c17237r2 = null;
        InterfaceC17223p0 c17237r3 = null;
        InterfaceC17223p0 c17237r4 = null;
        InterfaceC17258u0 c17272w0 = null;
        InterfaceC17258u0 c17272w1 = null;
        InterfaceC17258u0 c17272w2 = null;
        InterfaceC17223p0 c17237r5 = null;
        InterfaceC17223p0 c17237r6 = null;
        InterfaceC17223p0 c17237r7 = null;
        InterfaceC17223p0 c17237r8 = null;
        InterfaceC17223p0 c17237r9 = null;
        InterfaceC17223p0 c17237r10 = null;
        InterfaceC17265v0 c17293z0 = null;
        InterfaceC17223p0 c17237r11 = null;
        InterfaceC17223p0 c17237r12 = null;
        InterfaceC17223p0 c17237r13 = null;
        InterfaceC17223p0 c17237r14 = null;
        InterfaceC17223p0 c17237r15 = null;
        switch (i10) {
            case 1:
                InterfaceC23743a interfaceC23743aM30097A = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                C17279x0 c17279x0 = (C17279x0) C17069U.m21328a(parcel, C17279x0.CREATOR);
                long j10 = parcel.readLong();
                C17069U.m21331d(parcel);
                initialize(interfaceC23743aM30097A, c17279x0, j10);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) C17069U.m21328a(parcel, Bundle.CREATOR);
                boolean z11 = parcel.readInt() != 0;
                boolean z12 = parcel.readInt() != 0;
                long j11 = parcel.readLong();
                C17069U.m21331d(parcel);
                logEvent(string, string2, bundle, z11, z12, j11);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) C17069U.m21328a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r0 = iInterfaceQueryLocalInterface instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface : new C17237r0(strongBinder);
                }
                InterfaceC17223p0 interfaceC17223p0 = c17237r0;
                long j12 = parcel.readLong();
                C17069U.m21331d(parcel);
                logEventAndBundle(string3, string4, bundle2, interfaceC17223p0, j12);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                InterfaceC23743a interfaceC23743aM30097A2 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                ClassLoader classLoader = C17069U.f55051a;
                z10 = parcel.readInt() != 0;
                long j13 = parcel.readLong();
                C17069U.m21331d(parcel);
                setUserProperty(string5, string6, interfaceC23743aM30097A2, z10, j13);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                ClassLoader classLoader2 = C17069U.f55051a;
                z10 = parcel.readInt() != 0;
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r15 = iInterfaceQueryLocalInterface2 instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface2 : new C17237r0(strongBinder2);
                }
                C17069U.m21331d(parcel);
                getUserProperties(string7, string8, z10, c17237r15);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r14 = iInterfaceQueryLocalInterface3 instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface3 : new C17237r0(strongBinder3);
                }
                C17069U.m21331d(parcel);
                getMaxUserProperties(string9, c17237r14);
                break;
            case 7:
                String string10 = parcel.readString();
                long j14 = parcel.readLong();
                C17069U.m21331d(parcel);
                setUserId(string10, j14);
                break;
            case 8:
                Bundle bundle3 = (Bundle) C17069U.m21328a(parcel, Bundle.CREATOR);
                long j15 = parcel.readLong();
                C17069U.m21331d(parcel);
                setConditionalUserProperty(bundle3, j15);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) C17069U.m21328a(parcel, Bundle.CREATOR);
                C17069U.m21331d(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r13 = iInterfaceQueryLocalInterface4 instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface4 : new C17237r0(strongBinder4);
                }
                C17069U.m21331d(parcel);
                getConditionalUserProperties(string13, string14, c17237r13);
                break;
            case 11:
                ClassLoader classLoader3 = C17069U.f55051a;
                z10 = parcel.readInt() != 0;
                long j16 = parcel.readLong();
                C17069U.m21331d(parcel);
                setMeasurementEnabled(z10, j16);
                break;
            case 12:
                long j17 = parcel.readLong();
                C17069U.m21331d(parcel);
                resetAnalyticsData(j17);
                break;
            case 13:
                long j18 = parcel.readLong();
                C17069U.m21331d(parcel);
                setMinimumSessionDuration(j18);
                break;
            case 14:
                long j19 = parcel.readLong();
                C17069U.m21331d(parcel);
                setSessionTimeoutDuration(j19);
                break;
            case 15:
                InterfaceC23743a interfaceC23743aM30097A3 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j20 = parcel.readLong();
                C17069U.m21331d(parcel);
                setCurrentScreen(interfaceC23743aM30097A3, string15, string16, j20);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r12 = iInterfaceQueryLocalInterface5 instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface5 : new C17237r0(strongBinder5);
                }
                C17069U.m21331d(parcel);
                getCurrentScreenName(c17237r12);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r11 = iInterfaceQueryLocalInterface6 instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface6 : new C17237r0(strongBinder6);
                }
                C17069U.m21331d(parcel);
                getCurrentScreenClass(c17237r11);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    c17293z0 = iInterfaceQueryLocalInterface7 instanceof InterfaceC17265v0 ? (InterfaceC17265v0) iInterfaceQueryLocalInterface7 : new C17293z0(strongBinder7, "com.google.android.gms.measurement.api.internal.IStringProvider");
                }
                C17069U.m21331d(parcel);
                setInstanceIdProvider(c17293z0);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r10 = iInterfaceQueryLocalInterface8 instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface8 : new C17237r0(strongBinder8);
                }
                C17069U.m21331d(parcel);
                getCachedAppInstanceId(c17237r10);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r9 = iInterfaceQueryLocalInterface9 instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface9 : new C17237r0(strongBinder9);
                }
                C17069U.m21331d(parcel);
                getAppInstanceId(c17237r9);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r8 = iInterfaceQueryLocalInterface10 instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface10 : new C17237r0(strongBinder10);
                }
                C17069U.m21331d(parcel);
                getGmpAppId(c17237r8);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r7 = iInterfaceQueryLocalInterface11 instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface11 : new C17237r0(strongBinder11);
                }
                C17069U.m21331d(parcel);
                generateEventId(c17237r7);
                break;
            case 23:
                String string17 = parcel.readString();
                long j21 = parcel.readLong();
                C17069U.m21331d(parcel);
                beginAdUnitExposure(string17, j21);
                break;
            case 24:
                String string18 = parcel.readString();
                long j22 = parcel.readLong();
                C17069U.m21331d(parcel);
                endAdUnitExposure(string18, j22);
                break;
            case 25:
                InterfaceC23743a interfaceC23743aM30097A4 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                long j23 = parcel.readLong();
                C17069U.m21331d(parcel);
                onActivityStarted(interfaceC23743aM30097A4, j23);
                break;
            case 26:
                InterfaceC23743a interfaceC23743aM30097A5 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                long j24 = parcel.readLong();
                C17069U.m21331d(parcel);
                onActivityStopped(interfaceC23743aM30097A5, j24);
                break;
            case 27:
                InterfaceC23743a interfaceC23743aM30097A6 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) C17069U.m21328a(parcel, Bundle.CREATOR);
                long j25 = parcel.readLong();
                C17069U.m21331d(parcel);
                onActivityCreated(interfaceC23743aM30097A6, bundle5, j25);
                break;
            case 28:
                InterfaceC23743a interfaceC23743aM30097A7 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                long j26 = parcel.readLong();
                C17069U.m21331d(parcel);
                onActivityDestroyed(interfaceC23743aM30097A7, j26);
                break;
            case 29:
                InterfaceC23743a interfaceC23743aM30097A8 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                long j27 = parcel.readLong();
                C17069U.m21331d(parcel);
                onActivityPaused(interfaceC23743aM30097A8, j27);
                break;
            case 30:
                InterfaceC23743a interfaceC23743aM30097A9 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                long j28 = parcel.readLong();
                C17069U.m21331d(parcel);
                onActivityResumed(interfaceC23743aM30097A9, j28);
                break;
            case 31:
                InterfaceC23743a interfaceC23743aM30097A10 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r6 = iInterfaceQueryLocalInterface12 instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface12 : new C17237r0(strongBinder12);
                }
                long j29 = parcel.readLong();
                C17069U.m21331d(parcel);
                onActivitySaveInstanceState(interfaceC23743aM30097A10, c17237r6, j29);
                break;
            case 32:
                Bundle bundle6 = (Bundle) C17069U.m21328a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r5 = iInterfaceQueryLocalInterface13 instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface13 : new C17237r0(strongBinder13);
                }
                long j30 = parcel.readLong();
                C17069U.m21331d(parcel);
                performAction(bundle6, c17237r5, j30);
                break;
            case 33:
                int i11 = parcel.readInt();
                String string19 = parcel.readString();
                InterfaceC23743a interfaceC23743aM30097A11 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                InterfaceC23743a interfaceC23743aM30097A12 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                InterfaceC23743a interfaceC23743aM30097A13 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                C17069U.m21331d(parcel);
                logHealthData(i11, string19, interfaceC23743aM30097A11, interfaceC23743aM30097A12, interfaceC23743aM30097A13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c17272w2 = iInterfaceQueryLocalInterface14 instanceof InterfaceC17258u0 ? (InterfaceC17258u0) iInterfaceQueryLocalInterface14 : new C17272w0(strongBinder14);
                }
                C17069U.m21331d(parcel);
                setEventInterceptor(c17272w2);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c17272w1 = iInterfaceQueryLocalInterface15 instanceof InterfaceC17258u0 ? (InterfaceC17258u0) iInterfaceQueryLocalInterface15 : new C17272w0(strongBinder15);
                }
                C17069U.m21331d(parcel);
                registerOnMeasurementEventListener(c17272w1);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c17272w0 = iInterfaceQueryLocalInterface16 instanceof InterfaceC17258u0 ? (InterfaceC17258u0) iInterfaceQueryLocalInterface16 : new C17272w0(strongBinder16);
                }
                C17069U.m21331d(parcel);
                unregisterOnMeasurementEventListener(c17272w0);
                break;
            case 37:
                HashMap hashMap = parcel.readHashMap(C17069U.f55051a);
                C17069U.m21331d(parcel);
                initForTests(hashMap);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r4 = iInterfaceQueryLocalInterface17 instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface17 : new C17237r0(strongBinder17);
                }
                int i12 = parcel.readInt();
                C17069U.m21331d(parcel);
                getTestFlag(c17237r4, i12);
                break;
            case 39:
                ClassLoader classLoader4 = C17069U.f55051a;
                z10 = parcel.readInt() != 0;
                C17069U.m21331d(parcel);
                setDataCollectionEnabled(z10);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r3 = iInterfaceQueryLocalInterface18 instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface18 : new C17237r0(strongBinder18);
                }
                C17069U.m21331d(parcel);
                isDataCollectionEnabled(c17237r3);
                break;
            case 41:
            case 47:
            case 49:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) C17069U.m21328a(parcel, Bundle.CREATOR);
                C17069U.m21331d(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j31 = parcel.readLong();
                C17069U.m21331d(parcel);
                clearMeasurementEnabled(j31);
                break;
            case 44:
                Bundle bundle8 = (Bundle) C17069U.m21328a(parcel, Bundle.CREATOR);
                long j32 = parcel.readLong();
                C17069U.m21331d(parcel);
                setConsent(bundle8, j32);
                break;
            case 45:
                Bundle bundle9 = (Bundle) C17069U.m21328a(parcel, Bundle.CREATOR);
                long j33 = parcel.readLong();
                C17069U.m21331d(parcel);
                setConsentThirdParty(bundle9, j33);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r2 = iInterfaceQueryLocalInterface19 instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface19 : new C17237r0(strongBinder19);
                }
                C17069U.m21331d(parcel);
                getSessionId(c17237r2);
                break;
            case 48:
                Intent intent = (Intent) C17069U.m21328a(parcel, Intent.CREATOR);
                C17069U.m21331d(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 50:
                C16931A0 c16931a0 = (C16931A0) C17069U.m21328a(parcel, C16931A0.CREATOR);
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                long j34 = parcel.readLong();
                C17069U.m21331d(parcel);
                setCurrentScreenByScionActivityInfo(c16931a0, string20, string21, j34);
                break;
            case 51:
                C16931A0 c16931a1 = (C16931A0) C17069U.m21328a(parcel, C16931A0.CREATOR);
                long j35 = parcel.readLong();
                C17069U.m21331d(parcel);
                onActivityStartedByScionActivityInfo(c16931a1, j35);
                break;
            case 52:
                C16931A0 c16931a2 = (C16931A0) C17069U.m21328a(parcel, C16931A0.CREATOR);
                long j36 = parcel.readLong();
                C17069U.m21331d(parcel);
                onActivityStoppedByScionActivityInfo(c16931a2, j36);
                break;
            case 53:
                C16931A0 c16931a3 = (C16931A0) C17069U.m21328a(parcel, C16931A0.CREATOR);
                Bundle bundle10 = (Bundle) C17069U.m21328a(parcel, Bundle.CREATOR);
                long j37 = parcel.readLong();
                C17069U.m21331d(parcel);
                onActivityCreatedByScionActivityInfo(c16931a3, bundle10, j37);
                break;
            case 54:
                C16931A0 c16931a4 = (C16931A0) C17069U.m21328a(parcel, C16931A0.CREATOR);
                long j38 = parcel.readLong();
                C17069U.m21331d(parcel);
                onActivityDestroyedByScionActivityInfo(c16931a4, j38);
                break;
            case 55:
                C16931A0 c16931a5 = (C16931A0) C17069U.m21328a(parcel, C16931A0.CREATOR);
                long j39 = parcel.readLong();
                C17069U.m21331d(parcel);
                onActivityPausedByScionActivityInfo(c16931a5, j39);
                break;
            case 56:
                C16931A0 c16931a6 = (C16931A0) C17069U.m21328a(parcel, C16931A0.CREATOR);
                long j40 = parcel.readLong();
                C17069U.m21331d(parcel);
                onActivityResumedByScionActivityInfo(c16931a6, j40);
                break;
            case 57:
                C16931A0 c16931a7 = (C16931A0) C17069U.m21328a(parcel, C16931A0.CREATOR);
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c17237r1 = iInterfaceQueryLocalInterface20 instanceof InterfaceC17223p0 ? (InterfaceC17223p0) iInterfaceQueryLocalInterface20 : new C17237r0(strongBinder20);
                }
                long j41 = parcel.readLong();
                C17069U.m21331d(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(c16931a7, c17237r1, j41);
                break;
            case 58:
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    c17244s0 = iInterfaceQueryLocalInterface21 instanceof InterfaceC17230q0 ? (InterfaceC17230q0) iInterfaceQueryLocalInterface21 : new C17244s0(strongBinder21, "com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                }
                C17069U.m21331d(parcel);
                retrieveAndUploadBatches(c17244s0);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
