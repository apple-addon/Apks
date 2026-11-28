package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzc' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class EnumC4710v4 {
    public static final EnumC4710v4 zza;
    public static final EnumC4710v4 zzb;
    public static final EnumC4710v4 zzc;
    public static final EnumC4710v4 zzd;
    public static final EnumC4710v4 zze;
    public static final EnumC4710v4 zzf;
    public static final EnumC4710v4 zzg;
    public static final EnumC4710v4 zzh;
    public static final EnumC4710v4 zzi;
    public static final EnumC4710v4 zzj;
    public static final EnumC4710v4 zzk;
    public static final EnumC4710v4 zzl;
    public static final EnumC4710v4 zzm;
    public static final EnumC4710v4 zzn;
    public static final EnumC4710v4 zzo;
    public static final EnumC4710v4 zzp;
    public static final EnumC4710v4 zzq;
    public static final EnumC4710v4 zzr;
    private static final /* synthetic */ EnumC4710v4[] zzs;
    private final B4 zzt;
    private final int zzu;

    static {
        EnumC4710v4 enumC4710v4 = new EnumC4710v4("DOUBLE", 0, B4.zzd, 1);
        zza = enumC4710v4;
        EnumC4710v4 enumC4710v5 = new EnumC4710v4("FLOAT", 1, B4.zzc, 5);
        zzb = enumC4710v5;
        B4 b10 = B4.zzb;
        EnumC4710v4 enumC4710v6 = new EnumC4710v4("INT64", 2, b10, 0);
        zzc = enumC4710v6;
        EnumC4710v4 enumC4710v7 = new EnumC4710v4("UINT64", 3, b10, 0);
        zzd = enumC4710v7;
        B4 b11 = B4.zza;
        EnumC4710v4 enumC4710v8 = new EnumC4710v4("INT32", 4, b11, 0);
        zze = enumC4710v8;
        EnumC4710v4 enumC4710v9 = new EnumC4710v4("FIXED64", 5, b10, 1);
        zzf = enumC4710v9;
        EnumC4710v4 enumC4710v10 = new EnumC4710v4("FIXED32", 6, b11, 5);
        zzg = enumC4710v10;
        EnumC4710v4 enumC4710v11 = new EnumC4710v4("BOOL", 7, B4.zze, 0);
        zzh = enumC4710v11;
        C4731y4 c4731y4 = new C4731y4("STRING", 8, B4.zzf, 2);
        zzi = c4731y4;
        B4 b12 = B4.zzi;
        C4724x4 c4724x4 = new C4724x4("GROUP", 9, b12, 3);
        zzj = c4724x4;
        A4 a10 = new A4("MESSAGE", 10, b12, 2);
        zzk = a10;
        C4738z4 c4738z4 = new C4738z4("BYTES", 11, B4.zzg, 2);
        zzl = c4738z4;
        EnumC4710v4 enumC4710v12 = new EnumC4710v4("UINT32", 12, b11, 0);
        zzm = enumC4710v12;
        EnumC4710v4 enumC4710v13 = new EnumC4710v4("ENUM", 13, B4.zzh, 0);
        zzn = enumC4710v13;
        EnumC4710v4 enumC4710v14 = new EnumC4710v4("SFIXED32", 14, b11, 5);
        zzo = enumC4710v14;
        EnumC4710v4 enumC4710v15 = new EnumC4710v4("SFIXED64", 15, b10, 1);
        zzp = enumC4710v15;
        EnumC4710v4 enumC4710v16 = new EnumC4710v4("SINT32", 16, b11, 0);
        zzq = enumC4710v16;
        EnumC4710v4 enumC4710v17 = new EnumC4710v4("SINT64", 17, b10, 0);
        zzr = enumC4710v17;
        zzs = new EnumC4710v4[]{enumC4710v4, enumC4710v5, enumC4710v6, enumC4710v7, enumC4710v8, enumC4710v9, enumC4710v10, enumC4710v11, c4731y4, c4724x4, a10, c4738z4, enumC4710v12, enumC4710v13, enumC4710v14, enumC4710v15, enumC4710v16, enumC4710v17};
    }

    public EnumC4710v4(String str, int i10, B4 b10, int i11) {
        super(str, i10);
        this.zzt = b10;
        this.zzu = i11;
    }

    public static EnumC4710v4[] values() {
        return (EnumC4710v4[]) zzs.clone();
    }
}
