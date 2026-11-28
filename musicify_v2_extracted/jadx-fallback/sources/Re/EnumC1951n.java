package Re;

/* JADX INFO: renamed from: Re.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC1951n extends java.lang.Enum<Re.EnumC1951n> {
    public static final Re.EnumC1951n zza = null;
    public static final Re.EnumC1951n zzb = null;
    public static final Re.EnumC1951n zzc = null;
    public static final Re.EnumC1951n zzd = null;
    public static final Re.EnumC1951n zze = null;
    public static final Re.EnumC1951n zzf = null;
    public static final Re.EnumC1951n zzg = null;
    public static final Re.EnumC1951n zzh = null;
    public static final Re.EnumC1951n zzi = null;
    private static final Re.EnumC1951n zzj = null;
    private static final /* synthetic */ Re.EnumC1951n[] zzk = null;
    private final char zzl;

    static {
            Re.n r0 = new Re.n
            r1 = 48
            java.lang.String r2 = "UNSET"
            r3 = 0
            r0.<init>(r2, r3, r1)
            Re.EnumC1951n.zza = r0
            Re.n r1 = new Re.n
            r2 = 49
            java.lang.String r3 = "REMOTE_DEFAULT"
            r4 = 1
            r1.<init>(r3, r4, r2)
            Re.EnumC1951n.zzb = r1
            Re.n r2 = new Re.n
            r3 = 50
            java.lang.String r4 = "REMOTE_DELEGATION"
            r5 = 2
            r2.<init>(r4, r5, r3)
            Re.EnumC1951n.zzc = r2
            Re.n r3 = new Re.n
            r4 = 51
            java.lang.String r5 = "MANIFEST"
            r6 = 3
            r3.<init>(r5, r6, r4)
            Re.EnumC1951n.zzd = r3
            Re.n r4 = new Re.n
            r5 = 52
            java.lang.String r6 = "INITIALIZATION"
            r7 = 4
            r4.<init>(r6, r7, r5)
            Re.EnumC1951n.zze = r4
            Re.n r5 = new Re.n
            r6 = 53
            java.lang.String r7 = "API"
            r8 = 5
            r5.<init>(r7, r8, r6)
            Re.EnumC1951n.zzf = r5
            Re.n r6 = new Re.n
            r7 = 54
            java.lang.String r8 = "CHILD_ACCOUNT"
            r9 = 6
            r6.<init>(r8, r9, r7)
            Re.EnumC1951n.zzj = r6
            Re.n r7 = new Re.n
            r8 = 55
            java.lang.String r9 = "TCF"
            r10 = 7
            r7.<init>(r9, r10, r8)
            Re.EnumC1951n.zzg = r7
            Re.n r8 = new Re.n
            r9 = 56
            java.lang.String r10 = "REMOTE_ENFORCED_DEFAULT"
            r11 = 8
            r8.<init>(r10, r11, r9)
            Re.EnumC1951n.zzh = r8
            Re.n r9 = new Re.n
            r10 = 57
            java.lang.String r11 = "FAILSAFE"
            r12 = 9
            r9.<init>(r11, r12, r10)
            Re.EnumC1951n.zzi = r9
            Re.n[] r0 = new Re.EnumC1951n[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
            Re.EnumC1951n.zzk = r0
            return
    }

    public EnumC1951n(java.lang.String r1, int r2, char r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.zzl = r3
            return
    }

    public static /* bridge */ /* synthetic */ char a(Re.EnumC1951n r0) {
            char r0 = r0.zzl
            return r0
    }

    public static Re.EnumC1951n e(char r5) {
            Re.n[] r0 = values()
            int r1 = r0.length
            r2 = 0
        L6:
            if (r2 >= r1) goto L12
            r3 = r0[r2]
            char r4 = r3.zzl
            if (r4 != r5) goto Lf
            return r3
        Lf:
            int r2 = r2 + 1
            goto L6
        L12:
            Re.n r5 = Re.EnumC1951n.zza
            return r5
    }

    public static Re.EnumC1951n[] values() {
            Re.n[] r0 = Re.EnumC1951n.zzk
            java.lang.Object r0 = r0.clone()
            Re.n[] r0 = (Re.EnumC1951n[]) r0
            return r0
    }
}
