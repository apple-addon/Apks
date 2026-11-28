package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum F2 extends java.lang.Enum implements com.google.android.gms.internal.play_billing.InterfaceC4809r1 {
    public static final com.google.android.gms.internal.play_billing.F2 zza = null;
    public static final com.google.android.gms.internal.play_billing.F2 zzb = null;
    public static final com.google.android.gms.internal.play_billing.F2 zzc = null;
    public static final com.google.android.gms.internal.play_billing.F2 zzd = null;
    public static final com.google.android.gms.internal.play_billing.F2 zze = null;
    public static final com.google.android.gms.internal.play_billing.F2 zzf = null;
    private static final /* synthetic */ com.google.android.gms.internal.play_billing.F2[] zzg = null;
    private final int zzh;

    static {
            com.google.android.gms.internal.play_billing.F2 r0 = new com.google.android.gms.internal.play_billing.F2
            java.lang.String r1 = "BROADCAST_ACTION_UNSPECIFIED"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.google.android.gms.internal.play_billing.F2.zza = r0
            com.google.android.gms.internal.play_billing.F2 r1 = new com.google.android.gms.internal.play_billing.F2
            java.lang.String r2 = "PURCHASES_UPDATED_ACTION"
            r3 = 1
            r1.<init>(r2, r3, r3)
            com.google.android.gms.internal.play_billing.F2.zzb = r1
            com.google.android.gms.internal.play_billing.F2 r2 = new com.google.android.gms.internal.play_billing.F2
            java.lang.String r3 = "LOCAL_PURCHASES_UPDATED_ACTION"
            r4 = 2
            r2.<init>(r3, r4, r4)
            com.google.android.gms.internal.play_billing.F2.zzc = r2
            com.google.android.gms.internal.play_billing.F2 r3 = new com.google.android.gms.internal.play_billing.F2
            java.lang.String r4 = "ALTERNATIVE_BILLING_ACTION"
            r5 = 3
            r3.<init>(r4, r5, r5)
            com.google.android.gms.internal.play_billing.F2.zzd = r3
            com.google.android.gms.internal.play_billing.F2 r4 = new com.google.android.gms.internal.play_billing.F2
            java.lang.String r5 = "IN_APP_BILLING_RESULT_UPDATE_ACTION"
            r6 = 4
            r4.<init>(r5, r6, r6)
            com.google.android.gms.internal.play_billing.F2.zze = r4
            com.google.android.gms.internal.play_billing.F2 r5 = new com.google.android.gms.internal.play_billing.F2
            java.lang.String r6 = "PLAY_BILLING_ACTIVITY_CREATED_ACTION"
            r7 = 5
            r5.<init>(r6, r7, r7)
            com.google.android.gms.internal.play_billing.F2.zzf = r5
            com.google.android.gms.internal.play_billing.F2[] r0 = new com.google.android.gms.internal.play_billing.F2[]{r0, r1, r2, r3, r4, r5}
            com.google.android.gms.internal.play_billing.F2.zzg = r0
            return
    }

    public F2(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.zzh = r3
            return
    }

    public static com.google.android.gms.internal.play_billing.F2[] values() {
            com.google.android.gms.internal.play_billing.F2[] r0 = com.google.android.gms.internal.play_billing.F2.zzg
            java.lang.Object r0 = r0.clone()
            com.google.android.gms.internal.play_billing.F2[] r0 = (com.google.android.gms.internal.play_billing.F2[]) r0
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4809r1
    public final int a() {
            r0 = this;
            int r0 = r0.zzh
            return r0
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
            r0 = this;
            int r0 = r0.zzh
            java.lang.String r0 = java.lang.Integer.toString(r0)
            return r0
    }
}
