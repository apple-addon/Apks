package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4679r1 extends AbstractC4695t3<C4679r1, a> implements V3 {
    private static final C4679r1 zzc;
    private static volatile Z3<C4679r1> zzd;
    private int zze;
    private String zzf = "";
    private C3<C4714w1> zzg = C4578c4.f53702e;
    private boolean zzh;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<C4679r1, a> implements V3 {
    }

    static {
        C4679r1 c4679r1 = new C4679r1();
        zzc = c4679r1;
        AbstractC4695t3.n(C4679r1.class, c4679r1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (A1.f53386a[i10 - 1]) {
            case 1:
                return new C4679r1();
            case 2:
                return new a(zzc);
            case 3:
                return new C4592e4(zzc, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zze", "zzf", "zzg", C4714w1.class, "zzh"});
            case 4:
                return zzc;
            case 5:
                Z3<C4679r1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (C4679r1.class) {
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

    public final String t() {
        return this.zzf;
    }
}
