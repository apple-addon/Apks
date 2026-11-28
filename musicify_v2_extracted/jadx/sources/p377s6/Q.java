package p377s6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public enum Q {
    zza("GET_BILLING_CONFIG", "getBillingConfig"),
    zzb("IS_BILLING_PROGRAM_AVAILABLE_ASYNC", "isIndirectBillingProgramAvailable"),
    zzc("CREATE_BILLING_PROGRAM_REPORTING_DETAILS_ASYNC", "createIndirectBillingReportingDetails"),
    zzd("GET_BILLING_CHOICE_INFO_ASYNC", "getBillingChoiceInfo");

    private final String zzf;
    private final int zzg;

    Q(String str, String str2) {
        this.zzf = str2;
        this.zzg = i;
    }

    public final String a() {
        return this.zzf;
    }

    public final int e() {
        return this.zzg;
    }
}
