package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P1 extends AbstractC4695t3<P1, a> implements V3 {
    private static final P1 zzc;
    private static volatile Z3<P1> zzd;
    private int zze;
    private int zzf = 1;
    private C3<K1> zzg = C4578c4.f53702e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<P1, a> implements V3 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum b implements InterfaceC4730y3 {
        RADS(1),
        PROVISIONING(2);

        private final int zzd;

        b(int i10) {
            this.zzd = i10;
        }

        public static b a(int i10) {
            if (i10 == 1) {
                return RADS;
            }
            if (i10 != 2) {
                return null;
            }
            return PROVISIONING;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + b.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
        }
    }

    static {
        P1 p8 = new P1();
        zzc = p8;
        AbstractC4695t3.n(P1.class, p8);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (D1.f53423a[i10 - 1]) {
            case 1:
                return new P1();
            case 2:
                return new a(zzc);
            case 3:
                return new C4592e4(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zze", "zzf", X1.f53651a, "zzg", K1.class});
            case 4:
                return zzc;
            case 5:
                Z3<P1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (P1.class) {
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
}
