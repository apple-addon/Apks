package p377s6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum Q extends java.lang.Enum {
    public static final p377s6.Q zza = null;
    public static final p377s6.Q zzb = null;
    public static final p377s6.Q zzc = null;
    public static final p377s6.Q zzd = null;
    private static final /* synthetic */ p377s6.Q[] zze = null;
    private final java.lang.String zzf;
    private final int zzg;

    static {
            s6.Q r0 = new s6.Q
            r1 = 0
            r2 = 29
            java.lang.String r3 = "GET_BILLING_CONFIG"
            java.lang.String r4 = "getBillingConfig"
            r0.<init>(r1, r2, r3, r4)
            p377s6.Q.zza = r0
            s6.Q r1 = new s6.Q
            r2 = 1
            r3 = 33
            java.lang.String r4 = "IS_BILLING_PROGRAM_AVAILABLE_ASYNC"
            java.lang.String r5 = "isIndirectBillingProgramAvailable"
            r1.<init>(r2, r3, r4, r5)
            p377s6.Q.zzb = r1
            s6.Q r2 = new s6.Q
            r3 = 2
            r4 = 35
            java.lang.String r5 = "CREATE_BILLING_PROGRAM_REPORTING_DETAILS_ASYNC"
            java.lang.String r6 = "createIndirectBillingReportingDetails"
            r2.<init>(r3, r4, r5, r6)
            p377s6.Q.zzc = r2
            s6.Q r3 = new s6.Q
            r4 = 3
            r5 = 40
            java.lang.String r6 = "GET_BILLING_CHOICE_INFO_ASYNC"
            java.lang.String r7 = "getBillingChoiceInfo"
            r3.<init>(r4, r5, r6, r7)
            p377s6.Q.zzd = r3
            s6.Q[] r0 = new p377s6.Q[]{r0, r1, r2, r3}
            p377s6.Q.zze = r0
            return
    }

    public Q(int r1, int r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.<init>(r3, r1)
            r0.zzf = r4
            r0.zzg = r2
            return
    }

    public static p377s6.Q[] values() {
            s6.Q[] r0 = p377s6.Q.zze
            java.lang.Object r0 = r0.clone()
            s6.Q[] r0 = (p377s6.Q[]) r0
            return r0
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.zzf
            return r0
    }

    public final int e() {
            r0 = this;
            int r0 = r0.zzg
            return r0
    }
}
