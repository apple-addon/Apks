package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I1 extends AbstractC4695t3<I1, a> implements V3 {
    private static final I1 zzc;
    private static volatile Z3<I1> zzd;
    private int zze;
    private int zzf;
    private long zzg;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<I1, a> implements V3 {
        public a() {
            super(I1.zzc);
        }
    }

    static {
        I1 i10 = new I1();
        zzc = i10;
        AbstractC4695t3.n(I1.class, i10);
    }

    public static /* synthetic */ void u(I1 i10, int i11) {
        i10.zze |= 1;
        i10.zzf = i11;
    }

    public static /* synthetic */ void v(I1 i10, long j10) {
        i10.zze |= 2;
        i10.zzg = j10;
    }

    public static a x() {
        return zzc.o();
    }

    public final boolean A() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (D1.f53423a[i10 - 1]) {
            case 1:
                return new I1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                Z3<I1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (I1.class) {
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

    public final long w() {
        return this.zzg;
    }

    public final boolean z() {
        return (this.zze & 2) != 0;
    }
}
