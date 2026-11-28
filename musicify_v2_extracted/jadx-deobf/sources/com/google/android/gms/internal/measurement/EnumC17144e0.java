package com.google.android.gms.internal.measurement;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC17144e0 {
    public static final EnumC17144e0 zza;
    public static final EnumC17144e0 zzb;
    public static final EnumC17144e0 zzc;
    private static final EnumC17144e0 zzd;
    private static final /* synthetic */ EnumC17144e0[] zze;

    static {
        EnumC17144e0 enumC17144e0 = new EnumC17144e0("ALL_CHECKS", 0);
        zza = enumC17144e0;
        EnumC17144e0 enumC17144e1 = new EnumC17144e0("SKIP_COMPLIANCE_CHECK", 1);
        zzb = enumC17144e1;
        EnumC17144e0 enumC17144e2 = new EnumC17144e0("SKIP_SECURITY_CHECK", 2);
        zzd = enumC17144e2;
        EnumC17144e0 enumC17144e3 = new EnumC17144e0("NO_CHECKS", 3);
        zzc = enumC17144e3;
        zze = new EnumC17144e0[]{enumC17144e0, enumC17144e1, enumC17144e2, enumC17144e3};
    }

    public EnumC17144e0() {
        throw null;
    }

    public static EnumC17144e0[] values() {
        return (EnumC17144e0[]) zze.clone();
    }
}
