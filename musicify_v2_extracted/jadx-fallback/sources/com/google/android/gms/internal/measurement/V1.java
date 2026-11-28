package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum V1 extends java.lang.Enum<com.google.android.gms.internal.measurement.V1> implements com.google.android.gms.internal.measurement.InterfaceC4730y3 {
    private static final com.google.android.gms.internal.measurement.V1 zza = null;
    private static final com.google.android.gms.internal.measurement.V1 zzb = null;
    private static final com.google.android.gms.internal.measurement.V1 zzc = null;
    private static final com.google.android.gms.internal.measurement.V1 zzd = null;
    private static final com.google.android.gms.internal.measurement.V1 zze = null;
    private static final com.google.android.gms.internal.measurement.V1 zzf = null;
    private static final /* synthetic */ com.google.android.gms.internal.measurement.V1[] zzg = null;
    private final int zzh;

    static {
            com.google.android.gms.internal.measurement.V1 r0 = new com.google.android.gms.internal.measurement.V1
            java.lang.String r1 = "AT_TRACKING_MANAGER_AUTHORIZATION_STATUS_UNKNOWN"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.google.android.gms.internal.measurement.V1.zza = r0
            com.google.android.gms.internal.measurement.V1 r1 = new com.google.android.gms.internal.measurement.V1
            java.lang.String r2 = "AT_TRACKING_MANAGER_AUTHORIZATION_STATUS_RESTRICTED"
            r3 = 1
            r1.<init>(r2, r3, r3)
            com.google.android.gms.internal.measurement.V1.zzb = r1
            com.google.android.gms.internal.measurement.V1 r2 = new com.google.android.gms.internal.measurement.V1
            java.lang.String r3 = "AT_TRACKING_MANAGER_AUTHORIZATION_STATUS_DENIED"
            r4 = 2
            r2.<init>(r3, r4, r4)
            com.google.android.gms.internal.measurement.V1.zzc = r2
            com.google.android.gms.internal.measurement.V1 r3 = new com.google.android.gms.internal.measurement.V1
            java.lang.String r4 = "AT_TRACKING_MANAGER_AUTHORIZATION_STATUS_AUTHORIZED"
            r5 = 3
            r3.<init>(r4, r5, r5)
            com.google.android.gms.internal.measurement.V1.zzd = r3
            com.google.android.gms.internal.measurement.V1 r4 = new com.google.android.gms.internal.measurement.V1
            java.lang.String r5 = "AT_TRACKING_MANAGER_AUTHORIZATION_STATUS_NOT_DETERMINED"
            r6 = 4
            r4.<init>(r5, r6, r6)
            com.google.android.gms.internal.measurement.V1.zze = r4
            com.google.android.gms.internal.measurement.V1 r5 = new com.google.android.gms.internal.measurement.V1
            java.lang.String r6 = "AT_TRACKING_MANAGER_AUTHORIZATION_STATUS_NOT_CONFIGURED"
            r7 = 5
            r5.<init>(r6, r7, r7)
            com.google.android.gms.internal.measurement.V1.zzf = r5
            com.google.android.gms.internal.measurement.V1[] r0 = new com.google.android.gms.internal.measurement.V1[]{r0, r1, r2, r3, r4, r5}
            com.google.android.gms.internal.measurement.V1.zzg = r0
            return
    }

    public V1(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.zzh = r3
            return
    }

    public static com.google.android.gms.internal.measurement.V1 a(int r1) {
            if (r1 == 0) goto L22
            r0 = 1
            if (r1 == r0) goto L1f
            r0 = 2
            if (r1 == r0) goto L1c
            r0 = 3
            if (r1 == r0) goto L19
            r0 = 4
            if (r1 == r0) goto L16
            r0 = 5
            if (r1 == r0) goto L13
            r1 = 0
            return r1
        L13:
            com.google.android.gms.internal.measurement.V1 r1 = com.google.android.gms.internal.measurement.V1.zzf
            return r1
        L16:
            com.google.android.gms.internal.measurement.V1 r1 = com.google.android.gms.internal.measurement.V1.zze
            return r1
        L19:
            com.google.android.gms.internal.measurement.V1 r1 = com.google.android.gms.internal.measurement.V1.zzd
            return r1
        L1c:
            com.google.android.gms.internal.measurement.V1 r1 = com.google.android.gms.internal.measurement.V1.zzc
            return r1
        L1f:
            com.google.android.gms.internal.measurement.V1 r1 = com.google.android.gms.internal.measurement.V1.zzb
            return r1
        L22:
            com.google.android.gms.internal.measurement.V1 r1 = com.google.android.gms.internal.measurement.V1.zza
            return r1
    }

    public static com.google.android.gms.internal.measurement.V1[] values() {
            com.google.android.gms.internal.measurement.V1[] r0 = com.google.android.gms.internal.measurement.V1.zzg
            java.lang.Object r0 = r0.clone()
            com.google.android.gms.internal.measurement.V1[] r0 = (com.google.android.gms.internal.measurement.V1[]) r0
            return r0
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "<"
            r0.<init>(r1)
            java.lang.Class<com.google.android.gms.internal.measurement.V1> r1 = com.google.android.gms.internal.measurement.V1.class
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            r1 = 64
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r2)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = " number="
            r0.append(r1)
            int r1 = r2.zzh
            r0.append(r1)
            java.lang.String r1 = " name="
            r0.append(r1)
            java.lang.String r2 = r2.name()
            r0.append(r2)
            r2 = 62
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
