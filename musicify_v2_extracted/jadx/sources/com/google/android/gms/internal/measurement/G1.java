package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G1 extends AbstractC4695t3<G1, a> implements V3 {
    private static final G1 zzc;
    private static volatile Z3<G1> zzd;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<G1, a> implements V3 {
        public a() {
            super(G1.zzc);
        }

        public final void m(boolean z10) {
            k();
            G1.u((G1) this.f53885b, z10);
        }

        public final void n(boolean z10) {
            k();
            G1.w((G1) this.f53885b, z10);
        }

        public final void o(boolean z10) {
            k();
            G1.y((G1) this.f53885b, z10);
        }

        public final void p(boolean z10) {
            k();
            G1.z((G1) this.f53885b, z10);
        }

        public final void q(boolean z10) {
            k();
            G1.B((G1) this.f53885b, z10);
        }

        public final void r(boolean z10) {
            k();
            G1.D((G1) this.f53885b, z10);
        }

        public final void s(boolean z10) {
            k();
            G1.F((G1) this.f53885b, z10);
        }
    }

    static {
        G1 g10 = new G1();
        zzc = g10;
        AbstractC4695t3.n(G1.class, g10);
    }

    public static /* synthetic */ void B(G1 g10, boolean z10) {
        g10.zze |= 2;
        g10.zzg = z10;
    }

    public static /* synthetic */ void D(G1 g10, boolean z10) {
        g10.zze |= 4;
        g10.zzh = z10;
    }

    public static /* synthetic */ void F(G1 g10, boolean z10) {
        g10.zze |= 8;
        g10.zzi = z10;
    }

    public static a t() {
        return zzc.o();
    }

    public static /* synthetic */ void u(G1 g10, boolean z10) {
        g10.zze |= 32;
        g10.zzk = z10;
    }

    public static /* synthetic */ void w(G1 g10, boolean z10) {
        g10.zze |= 16;
        g10.zzj = z10;
    }

    public static G1 x() {
        return zzc;
    }

    public static /* synthetic */ void y(G1 g10, boolean z10) {
        g10.zze |= 1;
        g10.zzf = z10;
    }

    public static /* synthetic */ void z(G1 g10, boolean z10) {
        g10.zze |= 64;
        g10.zzl = z10;
    }

    public final boolean A() {
        return this.zzk;
    }

    public final boolean C() {
        return this.zzj;
    }

    public final boolean E() {
        return this.zzf;
    }

    public final boolean G() {
        return this.zzl;
    }

    public final boolean H() {
        return this.zzg;
    }

    public final boolean I() {
        return this.zzh;
    }

    public final boolean J() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (D1.f53423a[i10 - 1]) {
            case 1:
                return new G1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzc;
            case 5:
                Z3<G1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (G1.class) {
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
