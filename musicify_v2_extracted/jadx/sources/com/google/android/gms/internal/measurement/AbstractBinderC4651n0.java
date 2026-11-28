package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4651n0 extends V implements InterfaceC4630k0 {
    public AbstractBinderC4651n0() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static InterfaceC4630k0 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC4630k0 ? (InterfaceC4630k0) iInterfaceQueryLocalInterface : new C4644m0(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        boolean z10;
        InterfaceC4665p0 c4678r0 = null;
        InterfaceC4672q0 c4685s0 = null;
        InterfaceC4665p0 c4678r1 = null;
        InterfaceC4665p0 c4678r2 = null;
        InterfaceC4665p0 c4678r3 = null;
        InterfaceC4665p0 c4678r4 = null;
        InterfaceC4699u0 c4713w0 = null;
        InterfaceC4699u0 c4713w1 = null;
        InterfaceC4699u0 c4713w2 = null;
        InterfaceC4665p0 c4678r5 = null;
        InterfaceC4665p0 c4678r6 = null;
        InterfaceC4665p0 c4678r7 = null;
        InterfaceC4665p0 c4678r8 = null;
        InterfaceC4665p0 c4678r9 = null;
        InterfaceC4665p0 c4678r10 = null;
        InterfaceC4706v0 c4734z0 = null;
        InterfaceC4665p0 c4678r11 = null;
        InterfaceC4665p0 c4678r12 = null;
        InterfaceC4665p0 c4678r13 = null;
        InterfaceC4665p0 c4678r14 = null;
        InterfaceC4665p0 c4678r15 = null;
        switch (i10) {
            case 1:
                p441ve.a aVarA = p441ve.a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                C4720x0 c4720x0 = (C4720x0) U.a(parcel, C4720x0.CREATOR);
                long j10 = parcel.readLong();
                U.d(parcel);
                initialize(aVarA, c4720x0, j10);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) U.a(parcel, Bundle.CREATOR);
                boolean z11 = parcel.readInt() != 0;
                boolean z12 = parcel.readInt() != 0;
                long j11 = parcel.readLong();
                U.d(parcel);
                logEvent(string, string2, bundle, z11, z12, j11);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) U.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r0 = iInterfaceQueryLocalInterface instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface : new C4678r0(strongBinder);
                }
                InterfaceC4665p0 interfaceC4665p0 = c4678r0;
                long j12 = parcel.readLong();
                U.d(parcel);
                logEventAndBundle(string3, string4, bundle2, interfaceC4665p0, j12);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                p441ve.a aVarA2 = p441ve.a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                ClassLoader classLoader = U.f53608a;
                z10 = parcel.readInt() != 0;
                long j13 = parcel.readLong();
                U.d(parcel);
                setUserProperty(string5, string6, aVarA2, z10, j13);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                ClassLoader classLoader2 = U.f53608a;
                z10 = parcel.readInt() != 0;
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r15 = iInterfaceQueryLocalInterface2 instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface2 : new C4678r0(strongBinder2);
                }
                U.d(parcel);
                getUserProperties(string7, string8, z10, c4678r15);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r14 = iInterfaceQueryLocalInterface3 instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface3 : new C4678r0(strongBinder3);
                }
                U.d(parcel);
                getMaxUserProperties(string9, c4678r14);
                break;
            case 7:
                String string10 = parcel.readString();
                long j14 = parcel.readLong();
                U.d(parcel);
                setUserId(string10, j14);
                break;
            case 8:
                Bundle bundle3 = (Bundle) U.a(parcel, Bundle.CREATOR);
                long j15 = parcel.readLong();
                U.d(parcel);
                setConditionalUserProperty(bundle3, j15);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) U.a(parcel, Bundle.CREATOR);
                U.d(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r13 = iInterfaceQueryLocalInterface4 instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface4 : new C4678r0(strongBinder4);
                }
                U.d(parcel);
                getConditionalUserProperties(string13, string14, c4678r13);
                break;
            case 11:
                ClassLoader classLoader3 = U.f53608a;
                z10 = parcel.readInt() != 0;
                long j16 = parcel.readLong();
                U.d(parcel);
                setMeasurementEnabled(z10, j16);
                break;
            case 12:
                long j17 = parcel.readLong();
                U.d(parcel);
                resetAnalyticsData(j17);
                break;
            case 13:
                long j18 = parcel.readLong();
                U.d(parcel);
                setMinimumSessionDuration(j18);
                break;
            case 14:
                long j19 = parcel.readLong();
                U.d(parcel);
                setSessionTimeoutDuration(j19);
                break;
            case 15:
                p441ve.a aVarA3 = p441ve.a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j20 = parcel.readLong();
                U.d(parcel);
                setCurrentScreen(aVarA3, string15, string16, j20);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r12 = iInterfaceQueryLocalInterface5 instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface5 : new C4678r0(strongBinder5);
                }
                U.d(parcel);
                getCurrentScreenName(c4678r12);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r11 = iInterfaceQueryLocalInterface6 instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface6 : new C4678r0(strongBinder6);
                }
                U.d(parcel);
                getCurrentScreenClass(c4678r11);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    c4734z0 = iInterfaceQueryLocalInterface7 instanceof InterfaceC4706v0 ? (InterfaceC4706v0) iInterfaceQueryLocalInterface7 : new C4734z0(strongBinder7, "com.google.android.gms.measurement.api.internal.IStringProvider");
                }
                U.d(parcel);
                setInstanceIdProvider(c4734z0);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r10 = iInterfaceQueryLocalInterface8 instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface8 : new C4678r0(strongBinder8);
                }
                U.d(parcel);
                getCachedAppInstanceId(c4678r10);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r9 = iInterfaceQueryLocalInterface9 instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface9 : new C4678r0(strongBinder9);
                }
                U.d(parcel);
                getAppInstanceId(c4678r9);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r8 = iInterfaceQueryLocalInterface10 instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface10 : new C4678r0(strongBinder10);
                }
                U.d(parcel);
                getGmpAppId(c4678r8);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r7 = iInterfaceQueryLocalInterface11 instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface11 : new C4678r0(strongBinder11);
                }
                U.d(parcel);
                generateEventId(c4678r7);
                break;
            case 23:
                String string17 = parcel.readString();
                long j21 = parcel.readLong();
                U.d(parcel);
                beginAdUnitExposure(string17, j21);
                break;
            case 24:
                String string18 = parcel.readString();
                long j22 = parcel.readLong();
                U.d(parcel);
                endAdUnitExposure(string18, j22);
                break;
            case 25:
                p441ve.a aVarA4 = p441ve.a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                long j23 = parcel.readLong();
                U.d(parcel);
                onActivityStarted(aVarA4, j23);
                break;
            case 26:
                p441ve.a aVarA5 = p441ve.a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                long j24 = parcel.readLong();
                U.d(parcel);
                onActivityStopped(aVarA5, j24);
                break;
            case 27:
                p441ve.a aVarA6 = p441ve.a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) U.a(parcel, Bundle.CREATOR);
                long j25 = parcel.readLong();
                U.d(parcel);
                onActivityCreated(aVarA6, bundle5, j25);
                break;
            case 28:
                p441ve.a aVarA7 = p441ve.a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                long j26 = parcel.readLong();
                U.d(parcel);
                onActivityDestroyed(aVarA7, j26);
                break;
            case 29:
                p441ve.a aVarA8 = p441ve.a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                long j27 = parcel.readLong();
                U.d(parcel);
                onActivityPaused(aVarA8, j27);
                break;
            case 30:
                p441ve.a aVarA9 = p441ve.a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                long j28 = parcel.readLong();
                U.d(parcel);
                onActivityResumed(aVarA9, j28);
                break;
            case 31:
                p441ve.a aVarA10 = p441ve.a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r6 = iInterfaceQueryLocalInterface12 instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface12 : new C4678r0(strongBinder12);
                }
                long j29 = parcel.readLong();
                U.d(parcel);
                onActivitySaveInstanceState(aVarA10, c4678r6, j29);
                break;
            case 32:
                Bundle bundle6 = (Bundle) U.a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r5 = iInterfaceQueryLocalInterface13 instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface13 : new C4678r0(strongBinder13);
                }
                long j30 = parcel.readLong();
                U.d(parcel);
                performAction(bundle6, c4678r5, j30);
                break;
            case 33:
                int i11 = parcel.readInt();
                String string19 = parcel.readString();
                p441ve.a aVarA11 = p441ve.a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                p441ve.a aVarA12 = p441ve.a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                p441ve.a aVarA13 = p441ve.a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                U.d(parcel);
                logHealthData(i11, string19, aVarA11, aVarA12, aVarA13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c4713w2 = iInterfaceQueryLocalInterface14 instanceof InterfaceC4699u0 ? (InterfaceC4699u0) iInterfaceQueryLocalInterface14 : new C4713w0(strongBinder14);
                }
                U.d(parcel);
                setEventInterceptor(c4713w2);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c4713w1 = iInterfaceQueryLocalInterface15 instanceof InterfaceC4699u0 ? (InterfaceC4699u0) iInterfaceQueryLocalInterface15 : new C4713w0(strongBinder15);
                }
                U.d(parcel);
                registerOnMeasurementEventListener(c4713w1);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c4713w0 = iInterfaceQueryLocalInterface16 instanceof InterfaceC4699u0 ? (InterfaceC4699u0) iInterfaceQueryLocalInterface16 : new C4713w0(strongBinder16);
                }
                U.d(parcel);
                unregisterOnMeasurementEventListener(c4713w0);
                break;
            case 37:
                HashMap hashMap = parcel.readHashMap(U.f53608a);
                U.d(parcel);
                initForTests(hashMap);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r4 = iInterfaceQueryLocalInterface17 instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface17 : new C4678r0(strongBinder17);
                }
                int i12 = parcel.readInt();
                U.d(parcel);
                getTestFlag(c4678r4, i12);
                break;
            case 39:
                ClassLoader classLoader4 = U.f53608a;
                z10 = parcel.readInt() != 0;
                U.d(parcel);
                setDataCollectionEnabled(z10);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r3 = iInterfaceQueryLocalInterface18 instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface18 : new C4678r0(strongBinder18);
                }
                U.d(parcel);
                isDataCollectionEnabled(c4678r3);
                break;
            case 41:
            case 47:
            case 49:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) U.a(parcel, Bundle.CREATOR);
                U.d(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j31 = parcel.readLong();
                U.d(parcel);
                clearMeasurementEnabled(j31);
                break;
            case 44:
                Bundle bundle8 = (Bundle) U.a(parcel, Bundle.CREATOR);
                long j32 = parcel.readLong();
                U.d(parcel);
                setConsent(bundle8, j32);
                break;
            case 45:
                Bundle bundle9 = (Bundle) U.a(parcel, Bundle.CREATOR);
                long j33 = parcel.readLong();
                U.d(parcel);
                setConsentThirdParty(bundle9, j33);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r2 = iInterfaceQueryLocalInterface19 instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface19 : new C4678r0(strongBinder19);
                }
                U.d(parcel);
                getSessionId(c4678r2);
                break;
            case 48:
                Intent intent = (Intent) U.a(parcel, Intent.CREATOR);
                U.d(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 50:
                A0 a10 = (A0) U.a(parcel, A0.CREATOR);
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                long j34 = parcel.readLong();
                U.d(parcel);
                setCurrentScreenByScionActivityInfo(a10, string20, string21, j34);
                break;
            case 51:
                A0 a11 = (A0) U.a(parcel, A0.CREATOR);
                long j35 = parcel.readLong();
                U.d(parcel);
                onActivityStartedByScionActivityInfo(a11, j35);
                break;
            case 52:
                A0 a12 = (A0) U.a(parcel, A0.CREATOR);
                long j36 = parcel.readLong();
                U.d(parcel);
                onActivityStoppedByScionActivityInfo(a12, j36);
                break;
            case 53:
                A0 a13 = (A0) U.a(parcel, A0.CREATOR);
                Bundle bundle10 = (Bundle) U.a(parcel, Bundle.CREATOR);
                long j37 = parcel.readLong();
                U.d(parcel);
                onActivityCreatedByScionActivityInfo(a13, bundle10, j37);
                break;
            case 54:
                A0 a14 = (A0) U.a(parcel, A0.CREATOR);
                long j38 = parcel.readLong();
                U.d(parcel);
                onActivityDestroyedByScionActivityInfo(a14, j38);
                break;
            case 55:
                A0 a15 = (A0) U.a(parcel, A0.CREATOR);
                long j39 = parcel.readLong();
                U.d(parcel);
                onActivityPausedByScionActivityInfo(a15, j39);
                break;
            case 56:
                A0 a16 = (A0) U.a(parcel, A0.CREATOR);
                long j40 = parcel.readLong();
                U.d(parcel);
                onActivityResumedByScionActivityInfo(a16, j40);
                break;
            case 57:
                A0 a17 = (A0) U.a(parcel, A0.CREATOR);
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4678r1 = iInterfaceQueryLocalInterface20 instanceof InterfaceC4665p0 ? (InterfaceC4665p0) iInterfaceQueryLocalInterface20 : new C4678r0(strongBinder20);
                }
                long j41 = parcel.readLong();
                U.d(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(a17, c4678r1, j41);
                break;
            case 58:
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    c4685s0 = iInterfaceQueryLocalInterface21 instanceof InterfaceC4672q0 ? (InterfaceC4672q0) iInterfaceQueryLocalInterface21 : new C4685s0(strongBinder21, "com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                }
                U.d(parcel);
                retrieveAndUploadBatches(c4685s0);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
