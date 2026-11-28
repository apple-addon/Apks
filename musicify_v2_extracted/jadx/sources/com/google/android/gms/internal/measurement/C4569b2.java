package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4569b2 extends AbstractC4695t3<C4569b2, a> implements V3 {
    private static final C4569b2 zzc;
    private static volatile Z3<C4569b2> zzd;
    private C3<C4576c2> zze = C4578c4.f53702e;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<C4569b2, a> implements V3 {
    }

    static {
        C4569b2 c4569b2 = new C4569b2();
        zzc = c4569b2;
        AbstractC4695t3.n(C4569b2.class, c4569b2);
    }

    public static C4569b2 u() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (C4597f2.f53739a[i10 - 1]) {
            case 1:
                return new C4569b2();
            case 2:
                return new a(zzc);
            case 3:
                return new C4592e4(zzc, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", C4576c2.class});
            case 4:
                return zzc;
            case 5:
                Z3<C4569b2> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (C4569b2.class) {
                    try {
                        aVar = zzd;
                        if (aVar == null) {
                            aVar = new AbstractC4695t3.a(5);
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

    public final int t() {
        return this.zze.size();
    }

    public final List<C4576c2> v() {
        return this.zze;
    }
}
