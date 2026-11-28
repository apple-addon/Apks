package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17122b2 extends AbstractC17254t3<C17122b2, a> implements InterfaceC17080V3 {
    private static final C17122b2 zzc;
    private static volatile InterfaceC17108Z3<C17122b2> zzd;
    private InterfaceC16948C3<C17130c2> zze = C17132c4.f55146e;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17122b2, a> implements InterfaceC17080V3 {
    }

    static {
        C17122b2 c17122b2 = new C17122b2();
        zzc = c17122b2;
        AbstractC17254t3.m21718n(C17122b2.class, c17122b2);
    }

    /* JADX INFO: renamed from: u */
    public static C17122b2 m21397u() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C17154f2.f55183a[i10 - 1]) {
            case 1:
                return new C17122b2();
            case 2:
                return new a(zzc);
            case 3:
                return new C17148e4(zzc, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", C17130c2.class});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17122b2> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17122b2.class) {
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
    public final int m21398t() {
        return this.zze.size();
    }

    /* JADX INFO: renamed from: v */
    public final List<C17130c2> m21399v() {
        return this.zze;
    }
}
