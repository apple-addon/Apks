package com.google.android.gms.internal.measurement;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4668p3 {
    public static final EnumC4668p3 zza;
    public static final EnumC4668p3 zzb;
    public static final EnumC4668p3 zzc;
    public static final EnumC4668p3 zzd;
    private static final /* synthetic */ EnumC4668p3[] zze;

    static {
        EnumC4668p3 enumC4668p3 = new EnumC4668p3("SCALAR", 0);
        zza = enumC4668p3;
        EnumC4668p3 enumC4668p4 = new EnumC4668p3("VECTOR", 1);
        zzb = enumC4668p4;
        EnumC4668p3 enumC4668p5 = new EnumC4668p3("PACKED_VECTOR", 2);
        zzc = enumC4668p5;
        EnumC4668p3 enumC4668p6 = new EnumC4668p3("MAP", 3);
        zzd = enumC4668p6;
        zze = new EnumC4668p3[]{enumC4668p3, enumC4668p4, enumC4668p5, enumC4668p6};
    }

    public EnumC4668p3() {
        throw null;
    }

    public static EnumC4668p3[] values() {
        return (EnumC4668p3[]) zze.clone();
    }
}
