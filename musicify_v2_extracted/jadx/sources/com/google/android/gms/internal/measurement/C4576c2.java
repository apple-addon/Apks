package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4576c2 extends AbstractC4695t3<C4576c2, a> implements V3 {
    private static final C4576c2 zzc;
    private static volatile Z3<C4576c2> zzd;
    private int zze;
    private String zzf = "";
    private C3<C4590e2> zzg = C4578c4.f53702e;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<C4576c2, a> implements V3 {
    }

    static {
        C4576c2 c4576c2 = new C4576c2();
        zzc = c4576c2;
        AbstractC4695t3.n(C4576c2.class, c4576c2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (C4597f2.f53739a[i10 - 1]) {
            case 1:
                return new C4576c2();
            case 2:
                return new a(zzc);
            case 3:
                return new C4592e4(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", C4590e2.class});
            case 4:
                return zzc;
            case 5:
                Z3<C4576c2> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (C4576c2.class) {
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

    public final C3 u() {
        return this.zzg;
    }
}
