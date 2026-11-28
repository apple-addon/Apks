package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H1 extends AbstractC4695t3<H1, a> implements V3 {
    private static final H1 zzc;
    private static volatile Z3<H1> zzd;
    private int zze;
    private int zzf;
    private Q1 zzg;
    private Q1 zzh;
    private boolean zzi;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<H1, a> implements V3 {
        public a() {
            super(H1.zzc);
        }
    }

    static {
        H1 h3 = new H1();
        zzc = h3;
        AbstractC4695t3.n(H1.class, h3);
    }

    public static /* synthetic */ void u(H1 h3, int i10) {
        h3.zze |= 1;
        h3.zzf = i10;
    }

    public static /* synthetic */ void v(H1 h3, Q1 q2) {
        h3.zzg = q2;
        h3.zze |= 2;
    }

    public static /* synthetic */ void w(H1 h3, boolean z10) {
        h3.zze |= 8;
        h3.zzi = z10;
    }

    public static a x() {
        return zzc.o();
    }

    public static /* synthetic */ void y(H1 h3, Q1 q2) {
        q2.getClass();
        h3.zzh = q2;
        h3.zze |= 4;
    }

    public final Q1 A() {
        Q1 q2 = this.zzg;
        return q2 == null ? Q1.H() : q2;
    }

    public final Q1 B() {
        Q1 q2 = this.zzh;
        return q2 == null ? Q1.H() : q2;
    }

    public final boolean C() {
        return this.zzi;
    }

    public final boolean D() {
        return (this.zze & 1) != 0;
    }

    public final boolean E() {
        return (this.zze & 8) != 0;
    }

    public final boolean F() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (D1.f53423a[i10 - 1]) {
            case 1:
                return new H1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                Z3<H1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (H1.class) {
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
        return this.zzf;
    }
}
