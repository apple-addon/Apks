package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17266v1 extends AbstractC17254t3<C17266v1, a> implements InterfaceC17080V3 {
    private static final C17266v1 zzc;
    private static volatile InterfaceC17108Z3<C17266v1> zzd;
    private int zze;
    private int zzf = 14;
    private int zzg = 11;
    private int zzh = 60;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17266v1, a> implements InterfaceC17080V3 {
    }

    static {
        C17266v1 c17266v1 = new C17266v1();
        zzc = c17266v1;
        AbstractC17254t3.m21718n(C17266v1.class, c17266v1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16932A1.f54827a[i10 - 1]) {
            case 1:
                return new C17266v1();
            case 2:
                return new a(zzc);
            case 3:
                return new C17148e4(zzc, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17266v1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17266v1.class) {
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
