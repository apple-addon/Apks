package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17130c2 extends AbstractC17254t3<C17130c2, a> implements InterfaceC17080V3 {
    private static final C17130c2 zzc;
    private static volatile InterfaceC17108Z3<C17130c2> zzd;
    private int zze;
    private String zzf = "";
    private InterfaceC16948C3<C17146e2> zzg = C17132c4.f55146e;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17130c2, a> implements InterfaceC17080V3 {
    }

    static {
        C17130c2 c17130c2 = new C17130c2();
        zzc = c17130c2;
        AbstractC17254t3.m21718n(C17130c2.class, c17130c2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C17154f2.f55183a[i10 - 1]) {
            case 1:
                return new C17130c2();
            case 2:
                return new a(zzc);
            case 3:
                return new C17148e4(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", C17146e2.class});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17130c2> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17130c2.class) {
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
    public final String m21400t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceC16948C3 m21401u() {
        return this.zzg;
    }
}
