package com.google.android.gms.internal.cast;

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
/* JADX INFO: renamed from: com.google.android.gms.internal.cast.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC16797l {
    public static final EnumC16797l zza;
    public static final EnumC16797l zzb;
    public static final EnumC16797l zzc;
    public static final EnumC16797l zzd;
    public static final EnumC16797l zze;
    public static final EnumC16797l zzf;
    public static final EnumC16797l zzg;
    public static final EnumC16797l zzh;
    public static final EnumC16797l zzi;
    public static final EnumC16797l zzj;
    public static final EnumC16797l zzk;
    public static final EnumC16797l zzl;
    public static final EnumC16797l zzm;
    public static final EnumC16797l zzn;
    public static final EnumC16797l zzo;
    public static final EnumC16797l zzp;
    public static final EnumC16797l zzq;
    public static final EnumC16797l zzr;
    private static final /* synthetic */ EnumC16797l[] zzt;
    private final EnumC16806m zzs;

    static {
        EnumC16797l enumC16797l = new EnumC16797l("DOUBLE", 0, EnumC16806m.zzd);
        zza = enumC16797l;
        EnumC16797l enumC16797l2 = new EnumC16797l("FLOAT", 1, EnumC16806m.zzc);
        zzb = enumC16797l2;
        EnumC16806m enumC16806m = EnumC16806m.zzb;
        EnumC16797l enumC16797l3 = new EnumC16797l("INT64", 2, enumC16806m);
        zzc = enumC16797l3;
        EnumC16797l enumC16797l4 = new EnumC16797l("UINT64", 3, enumC16806m);
        zzd = enumC16797l4;
        EnumC16806m enumC16806m2 = EnumC16806m.zza;
        EnumC16797l enumC16797l5 = new EnumC16797l("INT32", 4, enumC16806m2);
        zze = enumC16797l5;
        EnumC16797l enumC16797l6 = new EnumC16797l("FIXED64", 5, enumC16806m);
        zzf = enumC16797l6;
        EnumC16797l enumC16797l7 = new EnumC16797l("FIXED32", 6, enumC16806m2);
        zzg = enumC16797l7;
        EnumC16797l enumC16797l8 = new EnumC16797l("BOOL", 7, EnumC16806m.zze);
        zzh = enumC16797l8;
        EnumC16797l enumC16797l9 = new EnumC16797l("STRING", 8, EnumC16806m.zzf);
        zzi = enumC16797l9;
        EnumC16806m enumC16806m3 = EnumC16806m.zzi;
        EnumC16797l enumC16797l10 = new EnumC16797l("GROUP", 9, enumC16806m3);
        zzj = enumC16797l10;
        EnumC16797l enumC16797l11 = new EnumC16797l("MESSAGE", 10, enumC16806m3);
        zzk = enumC16797l11;
        EnumC16797l enumC16797l12 = new EnumC16797l("BYTES", 11, EnumC16806m.zzg);
        zzl = enumC16797l12;
        EnumC16797l enumC16797l13 = new EnumC16797l("UINT32", 12, enumC16806m2);
        zzm = enumC16797l13;
        EnumC16797l enumC16797l14 = new EnumC16797l("ENUM", 13, EnumC16806m.zzh);
        zzn = enumC16797l14;
        EnumC16797l enumC16797l15 = new EnumC16797l("SFIXED32", 14, enumC16806m2);
        zzo = enumC16797l15;
        EnumC16797l enumC16797l16 = new EnumC16797l("SFIXED64", 15, enumC16806m);
        zzp = enumC16797l16;
        EnumC16797l enumC16797l17 = new EnumC16797l("SINT32", 16, enumC16806m2);
        zzq = enumC16797l17;
        EnumC16797l enumC16797l18 = new EnumC16797l("SINT64", 17, enumC16806m);
        zzr = enumC16797l18;
        zzt = new EnumC16797l[]{enumC16797l, enumC16797l2, enumC16797l3, enumC16797l4, enumC16797l5, enumC16797l6, enumC16797l7, enumC16797l8, enumC16797l9, enumC16797l10, enumC16797l11, enumC16797l12, enumC16797l13, enumC16797l14, enumC16797l15, enumC16797l16, enumC16797l17, enumC16797l18};
    }

    public EnumC16797l(String str, int i10, EnumC16806m enumC16806m) {
        super(str, i10);
        this.zzs = enumC16806m;
    }

    public static EnumC16797l[] values() {
        return (EnumC16797l[]) zzt.clone();
    }
}
