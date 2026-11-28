package com.google.android.gms.internal.measurement;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4581d0 {
    public static final EnumC4581d0 zza;
    private static final EnumC4581d0 zzb;
    private static final EnumC4581d0 zzc;
    private static final /* synthetic */ EnumC4581d0[] zzd;

    static {
        EnumC4581d0 enumC4581d0 = new EnumC4581d0("READ_AND_WRITE", 0);
        zza = enumC4581d0;
        EnumC4581d0 enumC4581d1 = new EnumC4581d0("READ_ONLY", 1);
        zzb = enumC4581d1;
        EnumC4581d0 enumC4581d2 = new EnumC4581d0("WRITE_ONLY", 2);
        zzc = enumC4581d2;
        zzd = new EnumC4581d0[]{enumC4581d0, enumC4581d1, enumC4581d2};
    }

    public EnumC4581d0() {
        throw null;
    }

    public static EnumC4581d0[] values() {
        return (EnumC4581d0[]) zzd.clone();
    }
}
