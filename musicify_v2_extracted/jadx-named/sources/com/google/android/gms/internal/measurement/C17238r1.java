package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17238r1 extends AbstractC17254t3<C17238r1, a> implements InterfaceC17080V3 {
    private static final C17238r1 zzc;
    private static volatile InterfaceC17108Z3<C17238r1> zzd;
    private int zze;
    private String zzf = "";
    private InterfaceC16948C3<C17273w1> zzg = C17132c4.f55146e;
    private boolean zzh;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17238r1, a> implements InterfaceC17080V3 {
    }

    static {
        C17238r1 c17238r1 = new C17238r1();
        zzc = c17238r1;
        AbstractC17254t3.m21718n(C17238r1.class, c17238r1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16932A1.f54827a[i10 - 1]) {
            case 1:
                return new C17238r1();
            case 2:
                return new a(zzc);
            case 3:
                return new C17148e4(zzc, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zze", "zzf", "zzg", C17273w1.class, "zzh"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17238r1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17238r1.class) {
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

    /* JADX INFO: renamed from: t */
    public final String m21667t() {
        return this.zzf;
    }
}
