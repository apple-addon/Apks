package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4651n0 extends com.google.android.gms.internal.measurement.V implements com.google.android.gms.internal.measurement.InterfaceC4630k0 {
    public AbstractBinderC4651n0() {
            r1 = this;
            java.lang.String r0 = "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService"
            r1.<init>(r0)
            return
    }

    public static com.google.android.gms.internal.measurement.InterfaceC4630k0 asInterface(android.os.IBinder r3) {
            if (r3 != 0) goto L4
            r3 = 0
            return r3
        L4:
            java.lang.String r0 = "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService"
            android.os.IInterface r1 = r3.queryLocalInterface(r0)
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.InterfaceC4630k0
            if (r2 == 0) goto L11
            com.google.android.gms.internal.measurement.k0 r1 = (com.google.android.gms.internal.measurement.InterfaceC4630k0) r1
            return r1
        L11:
            com.google.android.gms.internal.measurement.m0 r1 = new com.google.android.gms.internal.measurement.m0
            r1.<init>(r3, r0)
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final boolean s(int r10, android.os.Parcel r11, android.os.Parcel r12) throws android.os.RemoteException {
            r9 = this;
            java.lang.String r2 = "com.google.android.gms.measurement.api.internal.IEventHandlerProxy"
            r8 = 1
            r3 = 0
            java.lang.String r4 = "com.google.android.gms.measurement.api.internal.IBundleReceiver"
            r5 = 0
            switch(r10) {
                case 1: goto L5cf;
                case 2: goto L5a0;
                case 3: goto L569;
                case 4: goto L540;
                case 5: goto L50f;
                case 6: goto L4eb;
                case 7: goto L4db;
                case 8: goto L4c7;
                case 9: goto L4af;
                case 10: goto L487;
                case 11: goto L472;
                case 12: goto L466;
                case 13: goto L45a;
                case 14: goto L44e;
                case 15: goto L431;
                case 16: goto L411;
                case 17: goto L3f1;
                case 18: goto L3cf;
                case 19: goto L3af;
                case 20: goto L38f;
                case 21: goto L36f;
                case 22: goto L34f;
                case 23: goto L33f;
                case 24: goto L32f;
                case 25: goto L31b;
                case 26: goto L307;
                case 27: goto L2eb;
                case 28: goto L2d7;
                case 29: goto L2c3;
                case 30: goto L2af;
                case 31: goto L283;
                case 32: goto L257;
                case 33: goto L22e;
                case 34: goto L20e;
                case 35: goto L1ee;
                case 36: goto L1ce;
                case 37: goto L1c0;
                case 38: goto L19c;
                case 39: goto L18b;
                case 40: goto L16b;
                case 41: goto La;
                case 42: goto L15b;
                case 43: goto L14f;
                case 44: goto L13b;
                case 45: goto L127;
                case 46: goto L107;
                case 47: goto La;
                case 48: goto Lf7;
                case 49: goto La;
                case 50: goto Ld9;
                case 51: goto Lc5;
                case 52: goto Lb1;
                case 53: goto L95;
                case 54: goto L81;
                case 55: goto L6d;
                case 56: goto L59;
                case 57: goto L2d;
                case 58: goto Lb;
                default: goto La;
            }
        La:
            return r3
        Lb:
            android.os.IBinder r2 = r11.readStrongBinder()
            if (r2 != 0) goto L12
            goto L25
        L12:
            java.lang.String r3 = "com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback"
            android.os.IInterface r4 = r2.queryLocalInterface(r3)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.InterfaceC4672q0
            if (r5 == 0) goto L20
            r5 = r4
            com.google.android.gms.internal.measurement.q0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4672q0) r5
            goto L25
        L20:
            com.google.android.gms.internal.measurement.s0 r5 = new com.google.android.gms.internal.measurement.s0
            r5.<init>(r2, r3)
        L25:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.retrieveAndUploadBatches(r5)
            goto L5e9
        L2d:
            android.os.Parcelable$Creator<com.google.android.gms.internal.measurement.A0> r2 = com.google.android.gms.internal.measurement.A0.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.U.a(r11, r2)
            com.google.android.gms.internal.measurement.A0 r2 = (com.google.android.gms.internal.measurement.A0) r2
            android.os.IBinder r3 = r11.readStrongBinder()
            if (r3 != 0) goto L3c
            goto L4d
        L3c:
            android.os.IInterface r4 = r3.queryLocalInterface(r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r5 == 0) goto L48
            r5 = r4
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L4d
        L48:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r3)
        L4d:
            long r3 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.onActivitySaveInstanceStateByScionActivityInfo(r2, r5, r3)
            goto L5e9
        L59:
            android.os.Parcelable$Creator<com.google.android.gms.internal.measurement.A0> r2 = com.google.android.gms.internal.measurement.A0.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.U.a(r11, r2)
            com.google.android.gms.internal.measurement.A0 r2 = (com.google.android.gms.internal.measurement.A0) r2
            long r3 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.onActivityResumedByScionActivityInfo(r2, r3)
            goto L5e9
        L6d:
            android.os.Parcelable$Creator<com.google.android.gms.internal.measurement.A0> r2 = com.google.android.gms.internal.measurement.A0.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.U.a(r11, r2)
            com.google.android.gms.internal.measurement.A0 r2 = (com.google.android.gms.internal.measurement.A0) r2
            long r3 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.onActivityPausedByScionActivityInfo(r2, r3)
            goto L5e9
        L81:
            android.os.Parcelable$Creator<com.google.android.gms.internal.measurement.A0> r2 = com.google.android.gms.internal.measurement.A0.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.U.a(r11, r2)
            com.google.android.gms.internal.measurement.A0 r2 = (com.google.android.gms.internal.measurement.A0) r2
            long r3 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.onActivityDestroyedByScionActivityInfo(r2, r3)
            goto L5e9
        L95:
            android.os.Parcelable$Creator<com.google.android.gms.internal.measurement.A0> r2 = com.google.android.gms.internal.measurement.A0.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.U.a(r11, r2)
            com.google.android.gms.internal.measurement.A0 r2 = (com.google.android.gms.internal.measurement.A0) r2
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.U.a(r11, r3)
            android.os.Bundle r3 = (android.os.Bundle) r3
            long r4 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.onActivityCreatedByScionActivityInfo(r2, r3, r4)
            goto L5e9
        Lb1:
            android.os.Parcelable$Creator<com.google.android.gms.internal.measurement.A0> r2 = com.google.android.gms.internal.measurement.A0.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.U.a(r11, r2)
            com.google.android.gms.internal.measurement.A0 r2 = (com.google.android.gms.internal.measurement.A0) r2
            long r3 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.onActivityStoppedByScionActivityInfo(r2, r3)
            goto L5e9
        Lc5:
            android.os.Parcelable$Creator<com.google.android.gms.internal.measurement.A0> r2 = com.google.android.gms.internal.measurement.A0.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.U.a(r11, r2)
            com.google.android.gms.internal.measurement.A0 r2 = (com.google.android.gms.internal.measurement.A0) r2
            long r3 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.onActivityStartedByScionActivityInfo(r2, r3)
            goto L5e9
        Ld9:
            android.os.Parcelable$Creator<com.google.android.gms.internal.measurement.A0> r2 = com.google.android.gms.internal.measurement.A0.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.U.a(r11, r2)
            com.google.android.gms.internal.measurement.A0 r2 = (com.google.android.gms.internal.measurement.A0) r2
            r1 = r2
            java.lang.String r2 = r11.readString()
            java.lang.String r3 = r11.readString()
            long r4 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r0 = r9
            r0.setCurrentScreenByScionActivityInfo(r1, r2, r3, r4)
            goto L5e9
        Lf7:
            android.os.Parcelable$Creator r1 = android.content.Intent.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.measurement.U.a(r11, r1)
            android.content.Intent r1 = (android.content.Intent) r1
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.setSgtmDebugInfo(r1)
            goto L5e9
        L107:
            android.os.IBinder r1 = r11.readStrongBinder()
            if (r1 != 0) goto L10e
            goto L11f
        L10e:
            android.os.IInterface r2 = r1.queryLocalInterface(r4)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r3 == 0) goto L11a
            r5 = r2
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L11f
        L11a:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r1)
        L11f:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.getSessionId(r5)
            goto L5e9
        L127:
            android.os.Parcelable$Creator r1 = android.os.Bundle.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.measurement.U.a(r11, r1)
            android.os.Bundle r1 = (android.os.Bundle) r1
            long r2 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.setConsentThirdParty(r1, r2)
            goto L5e9
        L13b:
            android.os.Parcelable$Creator r1 = android.os.Bundle.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.measurement.U.a(r11, r1)
            android.os.Bundle r1 = (android.os.Bundle) r1
            long r2 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.setConsent(r1, r2)
            goto L5e9
        L14f:
            long r1 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.clearMeasurementEnabled(r1)
            goto L5e9
        L15b:
            android.os.Parcelable$Creator r1 = android.os.Bundle.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.measurement.U.a(r11, r1)
            android.os.Bundle r1 = (android.os.Bundle) r1
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.setDefaultEventParameters(r1)
            goto L5e9
        L16b:
            android.os.IBinder r1 = r11.readStrongBinder()
            if (r1 != 0) goto L172
            goto L183
        L172:
            android.os.IInterface r2 = r1.queryLocalInterface(r4)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r3 == 0) goto L17e
            r5 = r2
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L183
        L17e:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r1)
        L183:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.isDataCollectionEnabled(r5)
            goto L5e9
        L18b:
            java.lang.ClassLoader r1 = com.google.android.gms.internal.measurement.U.f53608a
            int r1 = r11.readInt()
            if (r1 == 0) goto L194
            r3 = r8
        L194:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.setDataCollectionEnabled(r3)
            goto L5e9
        L19c:
            android.os.IBinder r1 = r11.readStrongBinder()
            if (r1 != 0) goto L1a3
            goto L1b4
        L1a3:
            android.os.IInterface r2 = r1.queryLocalInterface(r4)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r3 == 0) goto L1af
            r5 = r2
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L1b4
        L1af:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r1)
        L1b4:
            int r1 = r11.readInt()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.getTestFlag(r5, r1)
            goto L5e9
        L1c0:
            java.lang.ClassLoader r1 = com.google.android.gms.internal.measurement.U.f53608a
            java.util.HashMap r1 = r11.readHashMap(r1)
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.initForTests(r1)
            goto L5e9
        L1ce:
            android.os.IBinder r1 = r11.readStrongBinder()
            if (r1 != 0) goto L1d5
            goto L1e6
        L1d5:
            android.os.IInterface r2 = r1.queryLocalInterface(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.InterfaceC4699u0
            if (r3 == 0) goto L1e1
            r5 = r2
            com.google.android.gms.internal.measurement.u0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4699u0) r5
            goto L1e6
        L1e1:
            com.google.android.gms.internal.measurement.w0 r5 = new com.google.android.gms.internal.measurement.w0
            r5.<init>(r1)
        L1e6:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.unregisterOnMeasurementEventListener(r5)
            goto L5e9
        L1ee:
            android.os.IBinder r1 = r11.readStrongBinder()
            if (r1 != 0) goto L1f5
            goto L206
        L1f5:
            android.os.IInterface r2 = r1.queryLocalInterface(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.InterfaceC4699u0
            if (r3 == 0) goto L201
            r5 = r2
            com.google.android.gms.internal.measurement.u0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4699u0) r5
            goto L206
        L201:
            com.google.android.gms.internal.measurement.w0 r5 = new com.google.android.gms.internal.measurement.w0
            r5.<init>(r1)
        L206:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.registerOnMeasurementEventListener(r5)
            goto L5e9
        L20e:
            android.os.IBinder r1 = r11.readStrongBinder()
            if (r1 != 0) goto L215
            goto L226
        L215:
            android.os.IInterface r2 = r1.queryLocalInterface(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.InterfaceC4699u0
            if (r3 == 0) goto L221
            r5 = r2
            com.google.android.gms.internal.measurement.u0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4699u0) r5
            goto L226
        L221:
            com.google.android.gms.internal.measurement.w0 r5 = new com.google.android.gms.internal.measurement.w0
            r5.<init>(r1)
        L226:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.setEventInterceptor(r5)
            goto L5e9
        L22e:
            int r1 = r11.readInt()
            java.lang.String r2 = r11.readString()
            android.os.IBinder r3 = r11.readStrongBinder()
            ve.a r3 = p441ve.a.AbstractBinderC0855a.A(r3)
            android.os.IBinder r4 = r11.readStrongBinder()
            ve.a r4 = p441ve.a.AbstractBinderC0855a.A(r4)
            android.os.IBinder r5 = r11.readStrongBinder()
            ve.a r5 = p441ve.a.AbstractBinderC0855a.A(r5)
            com.google.android.gms.internal.measurement.U.d(r11)
            r0 = r9
            r0.logHealthData(r1, r2, r3, r4, r5)
            goto L5e9
        L257:
            android.os.Parcelable$Creator r1 = android.os.Bundle.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.measurement.U.a(r11, r1)
            android.os.Bundle r1 = (android.os.Bundle) r1
            android.os.IBinder r2 = r11.readStrongBinder()
            if (r2 != 0) goto L266
            goto L277
        L266:
            android.os.IInterface r3 = r2.queryLocalInterface(r4)
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r4 == 0) goto L272
            r5 = r3
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L277
        L272:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r2)
        L277:
            long r2 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.performAction(r1, r5, r2)
            goto L5e9
        L283:
            android.os.IBinder r1 = r11.readStrongBinder()
            ve.a r1 = p441ve.a.AbstractBinderC0855a.A(r1)
            android.os.IBinder r2 = r11.readStrongBinder()
            if (r2 != 0) goto L292
            goto L2a3
        L292:
            android.os.IInterface r3 = r2.queryLocalInterface(r4)
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r4 == 0) goto L29e
            r5 = r3
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L2a3
        L29e:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r2)
        L2a3:
            long r2 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.onActivitySaveInstanceState(r1, r5, r2)
            goto L5e9
        L2af:
            android.os.IBinder r1 = r11.readStrongBinder()
            ve.a r1 = p441ve.a.AbstractBinderC0855a.A(r1)
            long r2 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.onActivityResumed(r1, r2)
            goto L5e9
        L2c3:
            android.os.IBinder r1 = r11.readStrongBinder()
            ve.a r1 = p441ve.a.AbstractBinderC0855a.A(r1)
            long r2 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.onActivityPaused(r1, r2)
            goto L5e9
        L2d7:
            android.os.IBinder r1 = r11.readStrongBinder()
            ve.a r1 = p441ve.a.AbstractBinderC0855a.A(r1)
            long r2 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.onActivityDestroyed(r1, r2)
            goto L5e9
        L2eb:
            android.os.IBinder r1 = r11.readStrongBinder()
            ve.a r1 = p441ve.a.AbstractBinderC0855a.A(r1)
            android.os.Parcelable$Creator r2 = android.os.Bundle.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.U.a(r11, r2)
            android.os.Bundle r2 = (android.os.Bundle) r2
            long r3 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.onActivityCreated(r1, r2, r3)
            goto L5e9
        L307:
            android.os.IBinder r1 = r11.readStrongBinder()
            ve.a r1 = p441ve.a.AbstractBinderC0855a.A(r1)
            long r2 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.onActivityStopped(r1, r2)
            goto L5e9
        L31b:
            android.os.IBinder r1 = r11.readStrongBinder()
            ve.a r1 = p441ve.a.AbstractBinderC0855a.A(r1)
            long r2 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.onActivityStarted(r1, r2)
            goto L5e9
        L32f:
            java.lang.String r1 = r11.readString()
            long r2 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.endAdUnitExposure(r1, r2)
            goto L5e9
        L33f:
            java.lang.String r1 = r11.readString()
            long r2 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.beginAdUnitExposure(r1, r2)
            goto L5e9
        L34f:
            android.os.IBinder r1 = r11.readStrongBinder()
            if (r1 != 0) goto L356
            goto L367
        L356:
            android.os.IInterface r2 = r1.queryLocalInterface(r4)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r3 == 0) goto L362
            r5 = r2
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L367
        L362:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r1)
        L367:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.generateEventId(r5)
            goto L5e9
        L36f:
            android.os.IBinder r1 = r11.readStrongBinder()
            if (r1 != 0) goto L376
            goto L387
        L376:
            android.os.IInterface r2 = r1.queryLocalInterface(r4)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r3 == 0) goto L382
            r5 = r2
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L387
        L382:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r1)
        L387:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.getGmpAppId(r5)
            goto L5e9
        L38f:
            android.os.IBinder r1 = r11.readStrongBinder()
            if (r1 != 0) goto L396
            goto L3a7
        L396:
            android.os.IInterface r2 = r1.queryLocalInterface(r4)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r3 == 0) goto L3a2
            r5 = r2
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L3a7
        L3a2:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r1)
        L3a7:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.getAppInstanceId(r5)
            goto L5e9
        L3af:
            android.os.IBinder r1 = r11.readStrongBinder()
            if (r1 != 0) goto L3b6
            goto L3c7
        L3b6:
            android.os.IInterface r2 = r1.queryLocalInterface(r4)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r3 == 0) goto L3c2
            r5 = r2
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L3c7
        L3c2:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r1)
        L3c7:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.getCachedAppInstanceId(r5)
            goto L5e9
        L3cf:
            android.os.IBinder r1 = r11.readStrongBinder()
            if (r1 != 0) goto L3d6
            goto L3e9
        L3d6:
            java.lang.String r2 = "com.google.android.gms.measurement.api.internal.IStringProvider"
            android.os.IInterface r3 = r1.queryLocalInterface(r2)
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.InterfaceC4706v0
            if (r4 == 0) goto L3e4
            r5 = r3
            com.google.android.gms.internal.measurement.v0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4706v0) r5
            goto L3e9
        L3e4:
            com.google.android.gms.internal.measurement.z0 r5 = new com.google.android.gms.internal.measurement.z0
            r5.<init>(r1, r2)
        L3e9:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.setInstanceIdProvider(r5)
            goto L5e9
        L3f1:
            android.os.IBinder r1 = r11.readStrongBinder()
            if (r1 != 0) goto L3f8
            goto L409
        L3f8:
            android.os.IInterface r2 = r1.queryLocalInterface(r4)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r3 == 0) goto L404
            r5 = r2
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L409
        L404:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r1)
        L409:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.getCurrentScreenClass(r5)
            goto L5e9
        L411:
            android.os.IBinder r1 = r11.readStrongBinder()
            if (r1 != 0) goto L418
            goto L429
        L418:
            android.os.IInterface r2 = r1.queryLocalInterface(r4)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r3 == 0) goto L424
            r5 = r2
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L429
        L424:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r1)
        L429:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.getCurrentScreenName(r5)
            goto L5e9
        L431:
            android.os.IBinder r1 = r11.readStrongBinder()
            ve.a r1 = p441ve.a.AbstractBinderC0855a.A(r1)
            java.lang.String r2 = r11.readString()
            java.lang.String r3 = r11.readString()
            long r4 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r0 = r9
            r0.setCurrentScreen(r1, r2, r3, r4)
            goto L5e9
        L44e:
            long r1 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.setSessionTimeoutDuration(r1)
            goto L5e9
        L45a:
            long r1 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.setMinimumSessionDuration(r1)
            goto L5e9
        L466:
            long r1 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.resetAnalyticsData(r1)
            goto L5e9
        L472:
            java.lang.ClassLoader r1 = com.google.android.gms.internal.measurement.U.f53608a
            int r1 = r11.readInt()
            if (r1 == 0) goto L47b
            r3 = r8
        L47b:
            long r1 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.setMeasurementEnabled(r3, r1)
            goto L5e9
        L487:
            java.lang.String r1 = r11.readString()
            java.lang.String r2 = r11.readString()
            android.os.IBinder r3 = r11.readStrongBinder()
            if (r3 != 0) goto L496
            goto L4a7
        L496:
            android.os.IInterface r4 = r3.queryLocalInterface(r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r5 == 0) goto L4a2
            r5 = r4
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L4a7
        L4a2:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r3)
        L4a7:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.getConditionalUserProperties(r1, r2, r5)
            goto L5e9
        L4af:
            java.lang.String r1 = r11.readString()
            java.lang.String r2 = r11.readString()
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.U.a(r11, r3)
            android.os.Bundle r3 = (android.os.Bundle) r3
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.clearConditionalUserProperty(r1, r2, r3)
            goto L5e9
        L4c7:
            android.os.Parcelable$Creator r1 = android.os.Bundle.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.measurement.U.a(r11, r1)
            android.os.Bundle r1 = (android.os.Bundle) r1
            long r2 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.setConditionalUserProperty(r1, r2)
            goto L5e9
        L4db:
            java.lang.String r1 = r11.readString()
            long r2 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.setUserId(r1, r2)
            goto L5e9
        L4eb:
            java.lang.String r1 = r11.readString()
            android.os.IBinder r2 = r11.readStrongBinder()
            if (r2 != 0) goto L4f6
            goto L507
        L4f6:
            android.os.IInterface r3 = r2.queryLocalInterface(r4)
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r4 == 0) goto L502
            r5 = r3
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L507
        L502:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r2)
        L507:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.getMaxUserProperties(r1, r5)
            goto L5e9
        L50f:
            java.lang.String r1 = r11.readString()
            java.lang.String r2 = r11.readString()
            java.lang.ClassLoader r7 = com.google.android.gms.internal.measurement.U.f53608a
            int r7 = r11.readInt()
            if (r7 == 0) goto L520
            r3 = r8
        L520:
            android.os.IBinder r7 = r11.readStrongBinder()
            if (r7 != 0) goto L527
            goto L538
        L527:
            android.os.IInterface r4 = r7.queryLocalInterface(r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r5 == 0) goto L533
            r5 = r4
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L538
        L533:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r7)
        L538:
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.getUserProperties(r1, r2, r3, r5)
            goto L5e9
        L540:
            java.lang.String r1 = r11.readString()
            java.lang.String r2 = r11.readString()
            android.os.IBinder r4 = r11.readStrongBinder()
            ve.a r4 = p441ve.a.AbstractBinderC0855a.A(r4)
            java.lang.ClassLoader r5 = com.google.android.gms.internal.measurement.U.f53608a
            int r5 = r11.readInt()
            if (r5 == 0) goto L559
            r3 = r8
        L559:
            long r5 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r0 = r4
            r4 = r3
            r3 = r0
            r0 = r9
            r0.setUserProperty(r1, r2, r3, r4, r5)
            goto L5e9
        L569:
            java.lang.String r1 = r11.readString()
            java.lang.String r2 = r11.readString()
            android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.U.a(r11, r0)
            r3 = r0
            android.os.Bundle r3 = (android.os.Bundle) r3
            android.os.IBinder r0 = r11.readStrongBinder()
            if (r0 != 0) goto L582
        L580:
            r4 = r5
            goto L594
        L582:
            android.os.IInterface r4 = r0.queryLocalInterface(r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.InterfaceC4665p0
            if (r5 == 0) goto L58e
            r5 = r4
            com.google.android.gms.internal.measurement.p0 r5 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r5
            goto L580
        L58e:
            com.google.android.gms.internal.measurement.r0 r5 = new com.google.android.gms.internal.measurement.r0
            r5.<init>(r0)
            goto L580
        L594:
            long r5 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r0 = r9
            r0.logEventAndBundle(r1, r2, r3, r4, r5)
            goto L5e9
        L5a0:
            java.lang.String r1 = r11.readString()
            java.lang.String r2 = r11.readString()
            android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.U.a(r11, r0)
            android.os.Bundle r0 = (android.os.Bundle) r0
            int r4 = r11.readInt()
            if (r4 == 0) goto L5b8
            r4 = r8
            goto L5b9
        L5b8:
            r4 = r3
        L5b9:
            int r5 = r11.readInt()
            if (r5 == 0) goto L5c1
            r5 = r8
            goto L5c2
        L5c1:
            r5 = r3
        L5c2:
            long r6 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r3 = r0
            r0 = r9
            r0.logEvent(r1, r2, r3, r4, r5, r6)
            goto L5e9
        L5cf:
            android.os.IBinder r1 = r11.readStrongBinder()
            ve.a r1 = p441ve.a.AbstractBinderC0855a.A(r1)
            android.os.Parcelable$Creator<com.google.android.gms.internal.measurement.x0> r2 = com.google.android.gms.internal.measurement.C4720x0.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.U.a(r11, r2)
            com.google.android.gms.internal.measurement.x0 r2 = (com.google.android.gms.internal.measurement.C4720x0) r2
            long r4 = r11.readLong()
            com.google.android.gms.internal.measurement.U.d(r11)
            r9.initialize(r1, r2, r4)
        L5e9:
            r12.writeNoException()
            return r8
    }
}
