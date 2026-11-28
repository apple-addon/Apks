package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.F1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16967F1 extends AbstractC17254t3<C16967F1, a> implements InterfaceC17080V3 {
    private static final C16967F1 zzc;
    private static volatile InterfaceC17108Z3<C16967F1> zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.F1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C16967F1, a> implements InterfaceC17080V3 {
    }

    static {
        C16967F1 c16967f1 = new C16967F1();
        zzc = c16967f1;
        AbstractC17254t3.m21718n(C16967F1.class, c16967f1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16953D1.f54864a[i10 - 1]) {
            case 1:
                return new C16967F1();
            case 2:
                return new a(zzc);
            case 3:
                return new C17148e4(zzc, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C16967F1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C16967F1.class) {
                    try {
                        aVar = zzd;
                        if (aVar == null) {
                            aVar = new AbstractC17254t3.a(5);
                            zzd = aVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return aVar;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }
}
