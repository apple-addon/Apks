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
/* JADX INFO: renamed from: com.google.android.gms.internal.cast.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4440l {
    public static final EnumC4440l zza;
    public static final EnumC4440l zzb;
    public static final EnumC4440l zzc;
    public static final EnumC4440l zzd;
    public static final EnumC4440l zze;
    public static final EnumC4440l zzf;
    public static final EnumC4440l zzg;
    public static final EnumC4440l zzh;
    public static final EnumC4440l zzi;
    public static final EnumC4440l zzj;
    public static final EnumC4440l zzk;
    public static final EnumC4440l zzl;
    public static final EnumC4440l zzm;
    public static final EnumC4440l zzn;
    public static final EnumC4440l zzo;
    public static final EnumC4440l zzp;
    public static final EnumC4440l zzq;
    public static final EnumC4440l zzr;
    private static final /* synthetic */ EnumC4440l[] zzt;
    private final EnumC4448m zzs;

    static {
        EnumC4440l enumC4440l = new EnumC4440l("DOUBLE", 0, EnumC4448m.zzd);
        zza = enumC4440l;
        EnumC4440l enumC4440l2 = new EnumC4440l("FLOAT", 1, EnumC4448m.zzc);
        zzb = enumC4440l2;
        EnumC4448m enumC4448m = EnumC4448m.zzb;
        EnumC4440l enumC4440l3 = new EnumC4440l("INT64", 2, enumC4448m);
        zzc = enumC4440l3;
        EnumC4440l enumC4440l4 = new EnumC4440l("UINT64", 3, enumC4448m);
        zzd = enumC4440l4;
        EnumC4448m enumC4448m2 = EnumC4448m.zza;
        EnumC4440l enumC4440l5 = new EnumC4440l("INT32", 4, enumC4448m2);
        zze = enumC4440l5;
        EnumC4440l enumC4440l6 = new EnumC4440l("FIXED64", 5, enumC4448m);
        zzf = enumC4440l6;
        EnumC4440l enumC4440l7 = new EnumC4440l("FIXED32", 6, enumC4448m2);
        zzg = enumC4440l7;
        EnumC4440l enumC4440l8 = new EnumC4440l("BOOL", 7, EnumC4448m.zze);
        zzh = enumC4440l8;
        EnumC4440l enumC4440l9 = new EnumC4440l("STRING", 8, EnumC4448m.zzf);
        zzi = enumC4440l9;
        EnumC4448m enumC4448m3 = EnumC4448m.zzi;
        EnumC4440l enumC4440l10 = new EnumC4440l("GROUP", 9, enumC4448m3);
        zzj = enumC4440l10;
        EnumC4440l enumC4440l11 = new EnumC4440l("MESSAGE", 10, enumC4448m3);
        zzk = enumC4440l11;
        EnumC4440l enumC4440l12 = new EnumC4440l("BYTES", 11, EnumC4448m.zzg);
        zzl = enumC4440l12;
        EnumC4440l enumC4440l13 = new EnumC4440l("UINT32", 12, enumC4448m2);
        zzm = enumC4440l13;
        EnumC4440l enumC4440l14 = new EnumC4440l("ENUM", 13, EnumC4448m.zzh);
        zzn = enumC4440l14;
        EnumC4440l enumC4440l15 = new EnumC4440l("SFIXED32", 14, enumC4448m2);
        zzo = enumC4440l15;
        EnumC4440l enumC4440l16 = new EnumC4440l("SFIXED64", 15, enumC4448m);
        zzp = enumC4440l16;
        EnumC4440l enumC4440l17 = new EnumC4440l("SINT32", 16, enumC4448m2);
        zzq = enumC4440l17;
        EnumC4440l enumC4440l18 = new EnumC4440l("SINT64", 17, enumC4448m);
        zzr = enumC4440l18;
        zzt = new EnumC4440l[]{enumC4440l, enumC4440l2, enumC4440l3, enumC4440l4, enumC4440l5, enumC4440l6, enumC4440l7, enumC4440l8, enumC4440l9, enumC4440l10, enumC4440l11, enumC4440l12, enumC4440l13, enumC4440l14, enumC4440l15, enumC4440l16, enumC4440l17, enumC4440l18};
    }

    public EnumC4440l(String str, int i10, EnumC4448m enumC4448m) {
        super(str, i10);
        this.zzs = enumC4448m;
    }

    public static EnumC4440l[] values() {
        return (EnumC4440l[]) zzt.clone();
    }
}
