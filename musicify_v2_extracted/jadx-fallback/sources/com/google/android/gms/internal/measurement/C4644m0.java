package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4644m0 extends com.google.android.gms.internal.measurement.S implements com.google.android.gms.internal.measurement.InterfaceC4630k0 {
    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void beginAdUnitExposure(java.lang.String r2, long r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            r0.writeLong(r3)
            r2 = 23
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void clearConditionalUserProperty(java.lang.String r2, java.lang.String r3, android.os.Bundle r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            r0.writeString(r3)
            com.google.android.gms.internal.measurement.U.c(r0, r4)
            r2 = 9
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void endAdUnitExposure(java.lang.String r2, long r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            r0.writeLong(r3)
            r2 = 24
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void generateEventId(com.google.android.gms.internal.measurement.InterfaceC4665p0 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.b(r0, r2)
            r2 = 22
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void getCachedAppInstanceId(com.google.android.gms.internal.measurement.InterfaceC4665p0 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.b(r0, r2)
            r2 = 19
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void getConditionalUserProperties(java.lang.String r2, java.lang.String r3, com.google.android.gms.internal.measurement.InterfaceC4665p0 r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            r0.writeString(r3)
            com.google.android.gms.internal.measurement.U.b(r0, r4)
            r2 = 10
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void getCurrentScreenClass(com.google.android.gms.internal.measurement.InterfaceC4665p0 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.b(r0, r2)
            r2 = 17
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void getCurrentScreenName(com.google.android.gms.internal.measurement.InterfaceC4665p0 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.b(r0, r2)
            r2 = 16
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void getGmpAppId(com.google.android.gms.internal.measurement.InterfaceC4665p0 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.b(r0, r2)
            r2 = 21
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void getMaxUserProperties(java.lang.String r2, com.google.android.gms.internal.measurement.InterfaceC4665p0 r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            com.google.android.gms.internal.measurement.U.b(r0, r3)
            r2 = 6
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void getUserProperties(java.lang.String r2, java.lang.String r3, boolean r4, com.google.android.gms.internal.measurement.InterfaceC4665p0 r5) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            r0.writeString(r3)
            java.lang.ClassLoader r2 = com.google.android.gms.internal.measurement.U.f53608a
            r0.writeInt(r4)
            com.google.android.gms.internal.measurement.U.b(r0, r5)
            r2 = 5
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void initialize(p441ve.a r2, com.google.android.gms.internal.measurement.C4720x0 r3, long r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.b(r0, r2)
            com.google.android.gms.internal.measurement.U.c(r0, r3)
            r0.writeLong(r4)
            r2 = 1
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void logEvent(java.lang.String r1, java.lang.String r2, android.os.Bundle r3, boolean r4, boolean r5, long r6) throws android.os.RemoteException {
            r0 = this;
            android.os.Parcel r4 = r0.s()
            r4.writeString(r1)
            r4.writeString(r2)
            com.google.android.gms.internal.measurement.U.c(r4, r3)
            r1 = 1
            r4.writeInt(r1)
            r4.writeInt(r1)
            r4.writeLong(r6)
            r1 = 2
            r0.j1(r4, r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void logHealthData(int r1, java.lang.String r2, p441ve.a r3, p441ve.a r4, p441ve.a r5) throws android.os.RemoteException {
            r0 = this;
            android.os.Parcel r1 = r0.s()
            r2 = 5
            r1.writeInt(r2)
            java.lang.String r2 = "Error with data collection. Data lost."
            r1.writeString(r2)
            com.google.android.gms.internal.measurement.U.b(r1, r3)
            com.google.android.gms.internal.measurement.U.b(r1, r4)
            com.google.android.gms.internal.measurement.U.b(r1, r5)
            r2 = 33
            r0.j1(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void onActivityCreatedByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r2, android.os.Bundle r3, long r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            com.google.android.gms.internal.measurement.U.c(r0, r3)
            r0.writeLong(r4)
            r2 = 53
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void onActivityDestroyedByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r2, long r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r0.writeLong(r3)
            r2 = 54
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void onActivityPausedByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r2, long r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r0.writeLong(r3)
            r2 = 55
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void onActivityResumedByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r2, long r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r0.writeLong(r3)
            r2 = 56
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void onActivitySaveInstanceStateByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r2, com.google.android.gms.internal.measurement.InterfaceC4665p0 r3, long r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            com.google.android.gms.internal.measurement.U.b(r0, r3)
            r0.writeLong(r4)
            r2 = 57
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void onActivityStartedByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r2, long r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r0.writeLong(r3)
            r2 = 51
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void onActivityStoppedByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r2, long r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r0.writeLong(r3)
            r2 = 52
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void registerOnMeasurementEventListener(com.google.android.gms.internal.measurement.InterfaceC4699u0 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.b(r0, r2)
            r2 = 35
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void retrieveAndUploadBatches(com.google.android.gms.internal.measurement.InterfaceC4672q0 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.b(r0, r2)
            r2 = 58
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void setConditionalUserProperty(android.os.Bundle r2, long r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r0.writeLong(r3)
            r2 = 8
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r2, java.lang.String r3, java.lang.String r4, long r5) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r0.writeString(r3)
            r0.writeString(r4)
            r0.writeLong(r5)
            r2 = 50
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void setDataCollectionEnabled(boolean r1) throws android.os.RemoteException {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public final void setUserProperty(java.lang.String r1, java.lang.String r2, p441ve.a r3, boolean r4, long r5) throws android.os.RemoteException {
            r0 = this;
            android.os.Parcel r1 = r0.s()
            java.lang.String r2 = "fcm"
            r1.writeString(r2)
            java.lang.String r2 = "_ln"
            r1.writeString(r2)
            com.google.android.gms.internal.measurement.U.b(r1, r3)
            r2 = 1
            r1.writeInt(r2)
            r1.writeLong(r5)
            r2 = 4
            r0.j1(r1, r2)
            return
    }
}
