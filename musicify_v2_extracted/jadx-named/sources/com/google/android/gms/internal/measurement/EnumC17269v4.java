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
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class EnumC17269v4 {
    public static final EnumC17269v4 zza;
    public static final EnumC17269v4 zzb;
    public static final EnumC17269v4 zzc;
    public static final EnumC17269v4 zzd;
    public static final EnumC17269v4 zze;
    public static final EnumC17269v4 zzf;
    public static final EnumC17269v4 zzg;
    public static final EnumC17269v4 zzh;
    public static final EnumC17269v4 zzi;
    public static final EnumC17269v4 zzj;
    public static final EnumC17269v4 zzk;
    public static final EnumC17269v4 zzl;
    public static final EnumC17269v4 zzm;
    public static final EnumC17269v4 zzn;
    public static final EnumC17269v4 zzo;
    public static final EnumC17269v4 zzp;
    public static final EnumC17269v4 zzq;
    public static final EnumC17269v4 zzr;
    private static final /* synthetic */ EnumC17269v4[] zzs;
    private final EnumC16942B4 zzt;
    private final int zzu;

    static {
        EnumC17269v4 enumC17269v4 = new EnumC17269v4("DOUBLE", 0, EnumC16942B4.zzd, 1);
        zza = enumC17269v4;
        EnumC17269v4 enumC17269v5 = new EnumC17269v4("FLOAT", 1, EnumC16942B4.zzc, 5);
        zzb = enumC17269v5;
        EnumC16942B4 enumC16942B4 = EnumC16942B4.zzb;
        EnumC17269v4 enumC17269v6 = new EnumC17269v4("INT64", 2, enumC16942B4, 0);
        zzc = enumC17269v6;
        EnumC17269v4 enumC17269v7 = new EnumC17269v4("UINT64", 3, enumC16942B4, 0);
        zzd = enumC17269v7;
        EnumC16942B4 enumC16942B5 = EnumC16942B4.zza;
        EnumC17269v4 enumC17269v8 = new EnumC17269v4("INT32", 4, enumC16942B5, 0);
        zze = enumC17269v8;
        EnumC17269v4 enumC17269v9 = new EnumC17269v4("FIXED64", 5, enumC16942B4, 1);
        zzf = enumC17269v9;
        EnumC17269v4 enumC17269v10 = new EnumC17269v4("FIXED32", 6, enumC16942B5, 5);
        zzg = enumC17269v10;
        EnumC17269v4 enumC17269v11 = new EnumC17269v4("BOOL", 7, EnumC16942B4.zze, 0);
        zzh = enumC17269v11;
        C17290y4 c17290y4 = new C17290y4("STRING", 8, EnumC16942B4.zzf, 2);
        zzi = c17290y4;
        EnumC16942B4 enumC16942B6 = EnumC16942B4.zzi;
        C17283x4 c17283x4 = new C17283x4("GROUP", 9, enumC16942B6, 3);
        zzj = c17283x4;
        C16935A4 c16935a4 = new C16935A4("MESSAGE", 10, enumC16942B6, 2);
        zzk = c16935a4;
        C17297z4 c17297z4 = new C17297z4("BYTES", 11, EnumC16942B4.zzg, 2);
        zzl = c17297z4;
        EnumC17269v4 enumC17269v12 = new EnumC17269v4("UINT32", 12, enumC16942B5, 0);
        zzm = enumC17269v12;
        EnumC17269v4 enumC17269v13 = new EnumC17269v4("ENUM", 13, EnumC16942B4.zzh, 0);
        zzn = enumC17269v13;
        EnumC17269v4 enumC17269v14 = new EnumC17269v4("SFIXED32", 14, enumC16942B5, 5);
        zzo = enumC17269v14;
        EnumC17269v4 enumC17269v15 = new EnumC17269v4("SFIXED64", 15, enumC16942B4, 1);
        zzp = enumC17269v15;
        EnumC17269v4 enumC17269v16 = new EnumC17269v4("SINT32", 16, enumC16942B5, 0);
        zzq = enumC17269v16;
        EnumC17269v4 enumC17269v17 = new EnumC17269v4("SINT64", 17, enumC16942B4, 0);
        zzr = enumC17269v17;
        zzs = new EnumC17269v4[]{enumC17269v4, enumC17269v5, enumC17269v6, enumC17269v7, enumC17269v8, enumC17269v9, enumC17269v10, enumC17269v11, c17290y4, c17283x4, c16935a4, c17297z4, enumC17269v12, enumC17269v13, enumC17269v14, enumC17269v15, enumC17269v16, enumC17269v17};
    }

    public EnumC17269v4(String str, int i10, EnumC16942B4 enumC16942B4, int i11) {
        super(str, i10);
        this.zzt = enumC16942B4;
        this.zzu = i11;
    }

    public static EnumC17269v4[] values() {
        return (EnumC17269v4[]) zzs.clone();
    }
}
