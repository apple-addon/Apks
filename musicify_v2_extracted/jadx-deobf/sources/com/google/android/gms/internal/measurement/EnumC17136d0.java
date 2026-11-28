package com.google.android.gms.internal.measurement;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC17136d0 {
    public static final EnumC17136d0 zza;
    private static final EnumC17136d0 zzb;
    private static final EnumC17136d0 zzc;
    private static final /* synthetic */ EnumC17136d0[] zzd;

    static {
        EnumC17136d0 enumC17136d0 = new EnumC17136d0("READ_AND_WRITE", 0);
        zza = enumC17136d0;
        EnumC17136d0 enumC17136d1 = new EnumC17136d0("READ_ONLY", 1);
        zzb = enumC17136d1;
        EnumC17136d0 enumC17136d2 = new EnumC17136d0("WRITE_ONLY", 2);
        zzc = enumC17136d2;
        zzd = new EnumC17136d0[]{enumC17136d0, enumC17136d1, enumC17136d2};
    }

    public EnumC17136d0() {
        throw null;
    }

    public static EnumC17136d0[] values() {
        return (EnumC17136d0[]) zzd.clone();
    }
}
