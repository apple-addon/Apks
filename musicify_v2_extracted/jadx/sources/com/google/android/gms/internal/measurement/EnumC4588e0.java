package com.google.android.gms.internal.measurement;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4588e0 {
    public static final EnumC4588e0 zza;
    public static final EnumC4588e0 zzb;
    public static final EnumC4588e0 zzc;
    private static final EnumC4588e0 zzd;
    private static final /* synthetic */ EnumC4588e0[] zze;

    static {
        EnumC4588e0 enumC4588e0 = new EnumC4588e0("ALL_CHECKS", 0);
        zza = enumC4588e0;
        EnumC4588e0 enumC4588e1 = new EnumC4588e0("SKIP_COMPLIANCE_CHECK", 1);
        zzb = enumC4588e1;
        EnumC4588e0 enumC4588e2 = new EnumC4588e0("SKIP_SECURITY_CHECK", 2);
        zzd = enumC4588e2;
        EnumC4588e0 enumC4588e3 = new EnumC4588e0("NO_CHECKS", 3);
        zzc = enumC4588e3;
        zze = new EnumC4588e0[]{enumC4588e0, enumC4588e1, enumC4588e2, enumC4588e3};
    }

    public EnumC4588e0() {
        throw null;
    }

    public static EnumC4588e0[] values() {
        return (EnumC4588e0[]) zze.clone();
    }
}
