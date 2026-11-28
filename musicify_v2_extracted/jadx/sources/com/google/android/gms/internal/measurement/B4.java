package com.google.android.gms.internal.measurement;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B4 {
    public static final B4 zza;
    public static final B4 zzb;
    public static final B4 zzc;
    public static final B4 zzd;
    public static final B4 zze;
    public static final B4 zzf;
    public static final B4 zzg;
    public static final B4 zzh;
    public static final B4 zzi;
    private static final /* synthetic */ B4[] zzj;

    static {
        B4 b10 = new B4("INT", 0);
        zza = b10;
        B4 b11 = new B4("LONG", 1);
        zzb = b11;
        B4 b12 = new B4("FLOAT", 2);
        zzc = b12;
        B4 b13 = new B4("DOUBLE", 3);
        zzd = b13;
        B4 b14 = new B4("BOOLEAN", 4);
        zze = b14;
        B4 b15 = new B4("STRING", 5);
        zzf = b15;
        C4577c3 c4577c3 = X2.f53652b;
        B4 b16 = new B4("BYTE_STRING", 6);
        zzg = b16;
        B4 b17 = new B4("ENUM", 7);
        zzh = b17;
        B4 b18 = new B4("MESSAGE", 8);
        zzi = b18;
        zzj = new B4[]{b10, b11, b12, b13, b14, b15, b16, b17, b18};
    }

    public B4() {
        throw null;
    }

    public static B4[] values() {
        return (B4[]) zzj.clone();
    }
}
