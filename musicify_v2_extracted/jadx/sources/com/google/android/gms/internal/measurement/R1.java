package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R1 extends AbstractC4695t3<R1, a> implements V3 {
    private static final R1 zzc;
    private static volatile Z3<R1> zzd;
    private int zze;
    private int zzf;
    private InterfaceC4737z3 zzg = L3.f53548e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<R1, a> implements V3 {
        public a() {
            super(R1.zzc);
        }
    }

    static {
        R1 r10 = new R1();
        zzc = r10;
        AbstractC4695t3.n(R1.class, r10);
    }

    public static /* synthetic */ void v(R1 r10, int i10) {
        r10.zze |= 1;
        r10.zzf = i10;
    }

    public static void w(R1 r10, List list) {
        C3 c10 = r10.zzg;
        if (!((S2) c10).f53597a) {
            r10.zzg = ((L3) c10).l(c10.size() << 1);
        }
        Q2.g(list, r10.zzg);
    }

    public static a y() {
        return zzc.o();
    }

    public final List<Long> A() {
        return this.zzg;
    }

    public final boolean B() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (D1.f53423a[i10 - 1]) {
            case 1:
                return new R1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                Z3<R1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (R1.class) {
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
        return this.zzg.size();
    }

    public final long u(int i10) {
        return ((L3) this.zzg).e(i10);
    }

    public final int x() {
        return this.zzf;
    }
}
