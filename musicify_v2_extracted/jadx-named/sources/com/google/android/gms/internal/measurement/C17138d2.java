package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17138d2 extends AbstractC17254t3<C17138d2, a> implements InterfaceC17080V3 {
    private static final C17138d2 zzc;
    private static volatile InterfaceC17108Z3<C17138d2> zzd;
    private int zze;
    private InterfaceC16948C3<C17146e2> zzf = C17132c4.f55146e;
    private C17122b2 zzg;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17138d2, a> implements InterfaceC17080V3 {
    }

    static {
        C17138d2 c17138d2 = new C17138d2();
        zzc = c17138d2;
        AbstractC17254t3.m21718n(C17138d2.class, c17138d2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C17154f2.f55183a[i10 - 1]) {
            case 1:
                return new C17138d2();
            case 2:
                return new a(zzc);
            case 3:
                return new C17148e4(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", C17146e2.class, "zzg"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17138d2> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17138d2.class) {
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
    public final C17122b2 m21404t() {
        C17122b2 c17122b2 = this.zzg;
        return c17122b2 == null ? C17122b2.m21397u() : c17122b2;
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceC16948C3 m21405u() {
        return this.zzf;
    }
}
