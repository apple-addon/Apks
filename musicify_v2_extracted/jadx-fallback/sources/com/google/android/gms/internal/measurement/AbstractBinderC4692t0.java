package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4692t0 extends com.google.android.gms.internal.measurement.V implements com.google.android.gms.internal.measurement.InterfaceC4699u0 {
    @Override // com.google.android.gms.internal.measurement.V
    public final boolean s(int r8, android.os.Parcel r9, android.os.Parcel r10) throws android.os.RemoteException {
            r7 = this;
            r0 = 1
            if (r8 == r0) goto L17
            r9 = 2
            if (r8 == r9) goto L8
            r7 = 0
            return r7
        L8:
            com.google.android.gms.internal.measurement.C0$b r7 = (com.google.android.gms.internal.measurement.C0.b) r7
            Qe.a$a r7 = r7.f53408f
            int r7 = java.lang.System.identityHashCode(r7)
            r10.writeNoException()
            r10.writeInt(r7)
            return r0
        L17:
            java.lang.String r5 = r9.readString()
            java.lang.String r6 = r9.readString()
            android.os.Parcelable$Creator r8 = android.os.Bundle.CREATOR
            android.os.Parcelable r8 = com.google.android.gms.internal.measurement.U.a(r9, r8)
            r4 = r8
            android.os.Bundle r4 = (android.os.Bundle) r4
            long r2 = r9.readLong()
            com.google.android.gms.internal.measurement.U.d(r9)
            r1 = r7
            com.google.android.gms.internal.measurement.C0$b r1 = (com.google.android.gms.internal.measurement.C0.b) r1
            r1.m1(r2, r4, r5, r6)
            r10.writeNoException()
            return r0
    }
}
