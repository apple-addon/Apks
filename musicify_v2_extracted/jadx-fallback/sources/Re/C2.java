package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum C2 extends java.lang.Enum<Re.C2> {
    public static final Re.C2 zza = null;
    public static final Re.C2 zzb = null;
    public static final Re.C2 zzc = null;
    public static final Re.C2 zzd = null;
    private static final /* synthetic */ Re.C2[] zze = null;
    private final int zzf;

    static {
            Re.C2 r0 = new Re.C2
            java.lang.String r1 = "UNKNOWN"
            r2 = 0
            r0.<init>(r1, r2, r2)
            Re.C2.zza = r0
            Re.C2 r1 = new Re.C2
            java.lang.String r2 = "SUCCESS"
            r3 = 1
            r1.<init>(r2, r3, r3)
            Re.C2.zzb = r1
            Re.C2 r2 = new Re.C2
            java.lang.String r3 = "FAILURE"
            r4 = 2
            r2.<init>(r3, r4, r4)
            Re.C2.zzc = r2
            Re.C2 r3 = new Re.C2
            java.lang.String r4 = "BACKOFF"
            r5 = 3
            r3.<init>(r4, r5, r5)
            Re.C2.zzd = r3
            Re.C2[] r0 = new Re.C2[]{r0, r1, r2, r3}
            Re.C2.zze = r0
            return
    }

    public C2(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.zzf = r3
            return
    }

    public static Re.C2[] values() {
            Re.C2[] r0 = Re.C2.zze
            java.lang.Object r0 = r0.clone()
            Re.C2[] r0 = (Re.C2[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.zzf
            return r0
    }
}
