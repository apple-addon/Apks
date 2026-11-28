package Re;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M3 {
    public static final M3 zza;
    public static final M3 zzb;
    private static final M3 zzc;
    private static final M3 zzd;
    private static final /* synthetic */ M3[] zze;

    static {
        M3 m10 = new M3("CONSENT", 0);
        zza = m10;
        M3 m11 = new M3("LEGITIMATE_INTEREST", 1);
        zzc = m11;
        M3 m12 = new M3("FLEXIBLE_CONSENT", 2);
        zzd = m12;
        M3 m13 = new M3("FLEXIBLE_LEGITIMATE_INTEREST", 3);
        zzb = m13;
        zze = new M3[]{m10, m11, m12, m13};
    }

    public M3() {
        throw null;
    }

    public static M3[] values() {
        return (M3[]) zze.clone();
    }
}
