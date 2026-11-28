package com.google.android.gms.internal.measurement;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a6 {
    public static final a6 zza;
    public static final a6 zzb;
    public static final a6 zzc;
    public static final a6 zzd;
    public static final a6 zze;
    private static final /* synthetic */ a6[] zzf;

    static {
        a6 a6Var = new a6("DEBUG", 0);
        zza = a6Var;
        a6 a6Var2 = new a6("ERROR", 1);
        zzb = a6Var2;
        a6 a6Var3 = new a6("INFO", 2);
        zzc = a6Var3;
        a6 a6Var4 = new a6("VERBOSE", 3);
        zzd = a6Var4;
        a6 a6Var5 = new a6("WARN", 4);
        zze = a6Var5;
        zzf = new a6[]{a6Var, a6Var2, a6Var3, a6Var4, a6Var5};
    }

    public a6() {
        throw null;
    }

    public static a6[] values() {
        return (a6[]) zzf.clone();
    }
}
