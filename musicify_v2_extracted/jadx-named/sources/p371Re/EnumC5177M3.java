package p371Re;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Re.M3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC5177M3 {
    public static final EnumC5177M3 zza;
    public static final EnumC5177M3 zzb;
    private static final EnumC5177M3 zzc;
    private static final EnumC5177M3 zzd;
    private static final /* synthetic */ EnumC5177M3[] zze;

    static {
        EnumC5177M3 enumC5177M3 = new EnumC5177M3("CONSENT", 0);
        zza = enumC5177M3;
        EnumC5177M3 enumC5177M4 = new EnumC5177M3("LEGITIMATE_INTEREST", 1);
        zzc = enumC5177M4;
        EnumC5177M3 enumC5177M5 = new EnumC5177M3("FLEXIBLE_CONSENT", 2);
        zzd = enumC5177M5;
        EnumC5177M3 enumC5177M6 = new EnumC5177M3("FLEXIBLE_LEGITIMATE_INTEREST", 3);
        zzb = enumC5177M6;
        zze = new EnumC5177M3[]{enumC5177M3, enumC5177M4, enumC5177M5, enumC5177M6};
    }

    public EnumC5177M3() {
        throw null;
    }

    public static EnumC5177M3[] values() {
        return (EnumC5177M3[]) zze.clone();
    }
}
