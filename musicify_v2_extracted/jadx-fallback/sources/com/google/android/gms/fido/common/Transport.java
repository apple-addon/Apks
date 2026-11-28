package com.google.android.gms.fido.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum Transport extends java.lang.Enum<com.google.android.gms.fido.common.Transport> implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final com.google.android.gms.fido.common.Transport BLUETOOTH_CLASSIC = null;
    public static final com.google.android.gms.fido.common.Transport BLUETOOTH_LOW_ENERGY = null;
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.common.Transport> CREATOR = null;
    public static final com.google.android.gms.fido.common.Transport HYBRID = null;
    public static final com.google.android.gms.fido.common.Transport INTERNAL = null;
    public static final com.google.android.gms.fido.common.Transport NFC = null;
    public static final com.google.android.gms.fido.common.Transport USB = null;
    public static final com.google.android.gms.fido.common.Transport zza = null;
    private static final /* synthetic */ com.google.android.gms.fido.common.Transport[] zzb = null;
    private final java.lang.String zzc;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends java.lang.Exception {
    }

    static {
            com.google.android.gms.fido.common.Transport r0 = new com.google.android.gms.fido.common.Transport
            r1 = 0
            java.lang.String r2 = "bt"
            java.lang.String r3 = "BLUETOOTH_CLASSIC"
            r0.<init>(r3, r1, r2)
            com.google.android.gms.fido.common.Transport.BLUETOOTH_CLASSIC = r0
            com.google.android.gms.fido.common.Transport r1 = new com.google.android.gms.fido.common.Transport
            r2 = 1
            java.lang.String r3 = "ble"
            java.lang.String r4 = "BLUETOOTH_LOW_ENERGY"
            r1.<init>(r4, r2, r3)
            com.google.android.gms.fido.common.Transport.BLUETOOTH_LOW_ENERGY = r1
            com.google.android.gms.fido.common.Transport r2 = new com.google.android.gms.fido.common.Transport
            r3 = 2
            java.lang.String r4 = "nfc"
            java.lang.String r5 = "NFC"
            r2.<init>(r5, r3, r4)
            com.google.android.gms.fido.common.Transport.NFC = r2
            com.google.android.gms.fido.common.Transport r3 = new com.google.android.gms.fido.common.Transport
            r4 = 3
            java.lang.String r5 = "usb"
            java.lang.String r6 = "USB"
            r3.<init>(r6, r4, r5)
            com.google.android.gms.fido.common.Transport.USB = r3
            com.google.android.gms.fido.common.Transport r4 = new com.google.android.gms.fido.common.Transport
            r5 = 4
            java.lang.String r6 = "internal"
            java.lang.String r7 = "INTERNAL"
            r4.<init>(r7, r5, r6)
            com.google.android.gms.fido.common.Transport.INTERNAL = r4
            com.google.android.gms.fido.common.Transport r5 = new com.google.android.gms.fido.common.Transport
            r6 = 5
            java.lang.String r7 = "cable"
            java.lang.String r8 = "HYBRID"
            r5.<init>(r8, r6, r7)
            com.google.android.gms.fido.common.Transport.HYBRID = r5
            com.google.android.gms.fido.common.Transport r6 = new com.google.android.gms.fido.common.Transport
            r7 = 6
            java.lang.String r8 = "hybrid"
            java.lang.String r9 = "HYBRID_V2"
            r6.<init>(r9, r7, r8)
            com.google.android.gms.fido.common.Transport.zza = r6
            com.google.android.gms.fido.common.Transport[] r0 = new com.google.android.gms.fido.common.Transport[]{r0, r1, r2, r3, r4, r5, r6}
            com.google.android.gms.fido.common.Transport.zzb = r0
            com.google.android.gms.fido.common.a r0 = new com.google.android.gms.fido.common.a
            r0.<init>()
            com.google.android.gms.fido.common.Transport.CREATOR = r0
            return
    }

    public Transport(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.zzc = r3
            return
    }

    public static com.google.android.gms.fido.common.Transport a(java.lang.String r5) throws com.google.android.gms.fido.common.Transport.a {
            java.lang.String r0 = "hybrid"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L2c
            com.google.android.gms.fido.common.Transport[] r0 = values()
            int r1 = r0.length
            r2 = 0
        Le:
            if (r2 >= r1) goto L1e
            r3 = r0[r2]
            java.lang.String r4 = r3.zzc
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L1b
            return r3
        L1b:
            int r2 = r2 + 1
            goto Le
        L1e:
            com.google.android.gms.fido.common.Transport$a r0 = new com.google.android.gms.fido.common.Transport$a
            java.lang.String r1 = "Transport "
            java.lang.String r2 = " not supported"
            java.lang.String r5 = F9.j.c(r1, r5, r2)
            r0.<init>(r5)
            throw r0
        L2c:
            Je.Q r5 = Je.Q.f9346b
            Je.m r5 = r5.f9347a
            java.lang.Object r5 = r5.f9356a
            Je.S r5 = (Je.S) r5
            r5.a()
            r5 = 0
            throw r5
    }

    public static com.google.android.gms.fido.common.Transport valueOf(java.lang.String r1) {
            java.lang.Class<com.google.android.gms.fido.common.Transport> r0 = com.google.android.gms.fido.common.Transport.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.google.android.gms.fido.common.Transport r1 = (com.google.android.gms.fido.common.Transport) r1
            return r1
    }

    public static com.google.android.gms.fido.common.Transport[] values() {
            com.google.android.gms.fido.common.Transport[] r0 = com.google.android.gms.fido.common.Transport.zzb
            java.lang.Object r0 = r0.clone()
            com.google.android.gms.fido.common.Transport[] r0 = (com.google.android.gms.fido.common.Transport[]) r0
            return r0
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.zzc
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r0 = r0.zzc
            r1.writeString(r0)
            return
    }
}
