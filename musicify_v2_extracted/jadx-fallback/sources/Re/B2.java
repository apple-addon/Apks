package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum B2 extends java.lang.Enum<Re.B2> {
    public static final Re.B2 zza = null;
    public static final Re.B2 zzb = null;
    public static final Re.B2 zzc = null;
    public static final Re.B2 zzd = null;
    public static final Re.B2 zze = null;
    public static final Re.B2 zzf = null;
    private static final /* synthetic */ Re.B2[] zzg = null;
    private final int zzh;

    static {
            Re.B2 r0 = new Re.B2
            java.lang.String r1 = "GOOGLE_ANALYTICS"
            r2 = 0
            r0.<init>(r1, r2, r2)
            Re.B2.zza = r0
            Re.B2 r1 = new Re.B2
            java.lang.String r2 = "GOOGLE_SIGNAL"
            r3 = 1
            r1.<init>(r2, r3, r3)
            Re.B2.zzb = r1
            Re.B2 r2 = new Re.B2
            java.lang.String r3 = "SGTM"
            r4 = 2
            r2.<init>(r3, r4, r4)
            Re.B2.zzc = r2
            Re.B2 r3 = new Re.B2
            java.lang.String r4 = "SGTM_CLIENT"
            r5 = 3
            r3.<init>(r4, r5, r5)
            Re.B2.zzd = r3
            Re.B2 r4 = new Re.B2
            java.lang.String r5 = "GOOGLE_SIGNAL_PENDING"
            r6 = 4
            r4.<init>(r5, r6, r6)
            Re.B2.zze = r4
            Re.B2 r5 = new Re.B2
            r6 = 99
            java.lang.String r7 = "UNKNOWN"
            r8 = 5
            r5.<init>(r7, r8, r6)
            Re.B2.zzf = r5
            Re.B2[] r0 = new Re.B2[]{r0, r1, r2, r3, r4, r5}
            Re.B2.zzg = r0
            return
    }

    public B2(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.zzh = r3
            return
    }

    public static Re.B2[] values() {
            Re.B2[] r0 = Re.B2.zzg
            java.lang.Object r0 = r0.clone()
            Re.B2[] r0 = (Re.B2[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.zzh
            return r0
    }
}
