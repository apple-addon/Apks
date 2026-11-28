package com.google.android.gms.internal.play_billing;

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
/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC17490r2 {
    public static final EnumC17490r2 zza;
    public static final EnumC17490r2 zzb;
    public static final EnumC17490r2 zzc;
    public static final EnumC17490r2 zzd;
    public static final EnumC17490r2 zze;
    public static final EnumC17490r2 zzf;
    public static final EnumC17490r2 zzg;
    public static final EnumC17490r2 zzh;
    public static final EnumC17490r2 zzi;
    public static final EnumC17490r2 zzj;
    public static final EnumC17490r2 zzk;
    public static final EnumC17490r2 zzl;
    public static final EnumC17490r2 zzm;
    public static final EnumC17490r2 zzn;
    public static final EnumC17490r2 zzo;
    public static final EnumC17490r2 zzp;
    public static final EnumC17490r2 zzq;
    public static final EnumC17490r2 zzr;
    private static final /* synthetic */ EnumC17490r2[] zzs;
    private final EnumC17495s2 zzt;
    private final int zzu;

    static {
        EnumC17490r2 enumC17490r2 = new EnumC17490r2("DOUBLE", 0, EnumC17495s2.zzd, 1);
        zza = enumC17490r2;
        EnumC17490r2 enumC17490r3 = new EnumC17490r2("FLOAT", 1, EnumC17495s2.zzc, 5);
        zzb = enumC17490r3;
        EnumC17495s2 enumC17495s2 = EnumC17495s2.zzb;
        EnumC17490r2 enumC17490r4 = new EnumC17490r2("INT64", 2, enumC17495s2, 0);
        zzc = enumC17490r4;
        EnumC17490r2 enumC17490r5 = new EnumC17490r2("UINT64", 3, enumC17495s2, 0);
        zzd = enumC17490r5;
        EnumC17495s2 enumC17495s3 = EnumC17495s2.zza;
        EnumC17490r2 enumC17490r6 = new EnumC17490r2("INT32", 4, enumC17495s3, 0);
        zze = enumC17490r6;
        EnumC17490r2 enumC17490r7 = new EnumC17490r2("FIXED64", 5, enumC17495s2, 1);
        zzf = enumC17490r7;
        EnumC17490r2 enumC17490r8 = new EnumC17490r2("FIXED32", 6, enumC17495s3, 5);
        zzg = enumC17490r8;
        EnumC17490r2 enumC17490r9 = new EnumC17490r2("BOOL", 7, EnumC17495s2.zze, 0);
        zzh = enumC17490r9;
        EnumC17490r2 enumC17490r10 = new EnumC17490r2("STRING", 8, EnumC17495s2.zzf, 2);
        zzi = enumC17490r10;
        EnumC17495s2 enumC17495s4 = EnumC17495s2.zzi;
        EnumC17490r2 enumC17490r11 = new EnumC17490r2("GROUP", 9, enumC17495s4, 3);
        zzj = enumC17490r11;
        EnumC17490r2 enumC17490r12 = new EnumC17490r2("MESSAGE", 10, enumC17495s4, 2);
        zzk = enumC17490r12;
        EnumC17490r2 enumC17490r13 = new EnumC17490r2("BYTES", 11, EnumC17495s2.zzg, 2);
        zzl = enumC17490r13;
        EnumC17490r2 enumC17490r14 = new EnumC17490r2("UINT32", 12, enumC17495s3, 0);
        zzm = enumC17490r14;
        EnumC17490r2 enumC17490r15 = new EnumC17490r2("ENUM", 13, EnumC17495s2.zzh, 0);
        zzn = enumC17490r15;
        EnumC17490r2 enumC17490r16 = new EnumC17490r2("SFIXED32", 14, enumC17495s3, 5);
        zzo = enumC17490r16;
        EnumC17490r2 enumC17490r17 = new EnumC17490r2("SFIXED64", 15, enumC17495s2, 1);
        zzp = enumC17490r17;
        EnumC17490r2 enumC17490r18 = new EnumC17490r2("SINT32", 16, enumC17495s3, 0);
        zzq = enumC17490r18;
        EnumC17490r2 enumC17490r19 = new EnumC17490r2("SINT64", 17, enumC17495s2, 0);
        zzr = enumC17490r19;
        zzs = new EnumC17490r2[]{enumC17490r2, enumC17490r3, enumC17490r4, enumC17490r5, enumC17490r6, enumC17490r7, enumC17490r8, enumC17490r9, enumC17490r10, enumC17490r11, enumC17490r12, enumC17490r13, enumC17490r14, enumC17490r15, enumC17490r16, enumC17490r17, enumC17490r18, enumC17490r19};
    }

    public EnumC17490r2(String str, int i10, EnumC17495s2 enumC17495s2, int i11) {
        super(str, i10);
        this.zzt = enumC17495s2;
        this.zzu = i11;
    }

    public static EnumC17490r2[] values() {
        return (EnumC17490r2[]) zzs.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m22150a() {
        return this.zzu;
    }

    /* JADX INFO: renamed from: e */
    public final EnumC17495s2 m22151e() {
        return this.zzt;
    }
}
