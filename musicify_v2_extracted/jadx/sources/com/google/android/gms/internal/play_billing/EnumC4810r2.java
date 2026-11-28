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
/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4810r2 {
    public static final EnumC4810r2 zza;
    public static final EnumC4810r2 zzb;
    public static final EnumC4810r2 zzc;
    public static final EnumC4810r2 zzd;
    public static final EnumC4810r2 zze;
    public static final EnumC4810r2 zzf;
    public static final EnumC4810r2 zzg;
    public static final EnumC4810r2 zzh;
    public static final EnumC4810r2 zzi;
    public static final EnumC4810r2 zzj;
    public static final EnumC4810r2 zzk;
    public static final EnumC4810r2 zzl;
    public static final EnumC4810r2 zzm;
    public static final EnumC4810r2 zzn;
    public static final EnumC4810r2 zzo;
    public static final EnumC4810r2 zzp;
    public static final EnumC4810r2 zzq;
    public static final EnumC4810r2 zzr;
    private static final /* synthetic */ EnumC4810r2[] zzs;
    private final EnumC4814s2 zzt;
    private final int zzu;

    static {
        EnumC4810r2 enumC4810r2 = new EnumC4810r2("DOUBLE", 0, EnumC4814s2.zzd, 1);
        zza = enumC4810r2;
        EnumC4810r2 enumC4810r3 = new EnumC4810r2("FLOAT", 1, EnumC4814s2.zzc, 5);
        zzb = enumC4810r3;
        EnumC4814s2 enumC4814s2 = EnumC4814s2.zzb;
        EnumC4810r2 enumC4810r4 = new EnumC4810r2("INT64", 2, enumC4814s2, 0);
        zzc = enumC4810r4;
        EnumC4810r2 enumC4810r5 = new EnumC4810r2("UINT64", 3, enumC4814s2, 0);
        zzd = enumC4810r5;
        EnumC4814s2 enumC4814s3 = EnumC4814s2.zza;
        EnumC4810r2 enumC4810r6 = new EnumC4810r2("INT32", 4, enumC4814s3, 0);
        zze = enumC4810r6;
        EnumC4810r2 enumC4810r7 = new EnumC4810r2("FIXED64", 5, enumC4814s2, 1);
        zzf = enumC4810r7;
        EnumC4810r2 enumC4810r8 = new EnumC4810r2("FIXED32", 6, enumC4814s3, 5);
        zzg = enumC4810r8;
        EnumC4810r2 enumC4810r9 = new EnumC4810r2("BOOL", 7, EnumC4814s2.zze, 0);
        zzh = enumC4810r9;
        EnumC4810r2 enumC4810r10 = new EnumC4810r2("STRING", 8, EnumC4814s2.zzf, 2);
        zzi = enumC4810r10;
        EnumC4814s2 enumC4814s4 = EnumC4814s2.zzi;
        EnumC4810r2 enumC4810r11 = new EnumC4810r2("GROUP", 9, enumC4814s4, 3);
        zzj = enumC4810r11;
        EnumC4810r2 enumC4810r12 = new EnumC4810r2("MESSAGE", 10, enumC4814s4, 2);
        zzk = enumC4810r12;
        EnumC4810r2 enumC4810r13 = new EnumC4810r2("BYTES", 11, EnumC4814s2.zzg, 2);
        zzl = enumC4810r13;
        EnumC4810r2 enumC4810r14 = new EnumC4810r2("UINT32", 12, enumC4814s3, 0);
        zzm = enumC4810r14;
        EnumC4810r2 enumC4810r15 = new EnumC4810r2("ENUM", 13, EnumC4814s2.zzh, 0);
        zzn = enumC4810r15;
        EnumC4810r2 enumC4810r16 = new EnumC4810r2("SFIXED32", 14, enumC4814s3, 5);
        zzo = enumC4810r16;
        EnumC4810r2 enumC4810r17 = new EnumC4810r2("SFIXED64", 15, enumC4814s2, 1);
        zzp = enumC4810r17;
        EnumC4810r2 enumC4810r18 = new EnumC4810r2("SINT32", 16, enumC4814s3, 0);
        zzq = enumC4810r18;
        EnumC4810r2 enumC4810r19 = new EnumC4810r2("SINT64", 17, enumC4814s2, 0);
        zzr = enumC4810r19;
        zzs = new EnumC4810r2[]{enumC4810r2, enumC4810r3, enumC4810r4, enumC4810r5, enumC4810r6, enumC4810r7, enumC4810r8, enumC4810r9, enumC4810r10, enumC4810r11, enumC4810r12, enumC4810r13, enumC4810r14, enumC4810r15, enumC4810r16, enumC4810r17, enumC4810r18, enumC4810r19};
    }

    public EnumC4810r2(String str, int i10, EnumC4814s2 enumC4814s2, int i11) {
        super(str, i10);
        this.zzt = enumC4814s2;
        this.zzu = i11;
    }

    public static EnumC4810r2[] values() {
        return (EnumC4810r2[]) zzs.clone();
    }

    public final int a() {
        return this.zzu;
    }

    public final EnumC4814s2 e() {
        return this.zzt;
    }
}
