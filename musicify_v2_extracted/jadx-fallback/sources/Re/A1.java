package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum A1 extends java.lang.Enum<Re.A1> {
    public static final Re.A1 zza = null;
    public static final Re.A1 zzb = null;
    public static final Re.A1 zzc = null;
    public static final Re.A1 zzd = null;
    private static final /* synthetic */ Re.A1[] zze = null;
    private final java.lang.String zzf;

    static {
            Re.A1 r0 = new Re.A1
            java.lang.String r1 = "uninitialized"
            java.lang.String r2 = "UNINITIALIZED"
            r3 = 0
            r0.<init>(r2, r3, r1)
            Re.A1.zza = r0
            Re.A1 r1 = new Re.A1
            java.lang.String r2 = "eu_consent_policy"
            java.lang.String r3 = "POLICY"
            r4 = 1
            r1.<init>(r3, r4, r2)
            Re.A1.zzb = r1
            Re.A1 r2 = new Re.A1
            java.lang.String r3 = "denied"
            java.lang.String r4 = "DENIED"
            r5 = 2
            r2.<init>(r4, r5, r3)
            Re.A1.zzc = r2
            Re.A1 r3 = new Re.A1
            java.lang.String r4 = "granted"
            java.lang.String r5 = "GRANTED"
            r6 = 3
            r3.<init>(r5, r6, r4)
            Re.A1.zzd = r3
            Re.A1[] r0 = new Re.A1[]{r0, r1, r2, r3}
            Re.A1.zze = r0
            return
    }

    public A1(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.zzf = r3
            return
    }

    public static Re.A1[] values() {
            Re.A1[] r0 = Re.A1.zze
            java.lang.Object r0 = r0.clone()
            Re.A1[] r0 = (Re.A1[]) r0
            return r0
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.zzf
            return r0
    }
}
