package com.google.android.gms.internal.measurement;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC17226p3 {
    public static final EnumC17226p3 zza;
    public static final EnumC17226p3 zzb;
    public static final EnumC17226p3 zzc;
    public static final EnumC17226p3 zzd;
    private static final /* synthetic */ EnumC17226p3[] zze;

    static {
        EnumC17226p3 enumC17226p3 = new EnumC17226p3("SCALAR", 0);
        zza = enumC17226p3;
        EnumC17226p3 enumC17226p4 = new EnumC17226p3("VECTOR", 1);
        zzb = enumC17226p4;
        EnumC17226p3 enumC17226p5 = new EnumC17226p3("PACKED_VECTOR", 2);
        zzc = enumC17226p5;
        EnumC17226p3 enumC17226p6 = new EnumC17226p3("MAP", 3);
        zzd = enumC17226p6;
        zze = new EnumC17226p3[]{enumC17226p3, enumC17226p4, enumC17226p5, enumC17226p6};
    }

    public EnumC17226p3() {
        throw null;
    }

    public static EnumC17226p3[] values() {
        return (EnumC17226p3[]) zze.clone();
    }
}
