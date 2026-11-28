package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4624j1 extends AbstractC4695t3<C4624j1, a> implements V3 {
    private static final C4624j1 zzc;
    private static volatile Z3<C4624j1> zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private C3<C4631k1> zzh = C4578c4.f53702e;
    private boolean zzi;
    private C4638l1 zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<C4624j1, a> implements V3 {
        public a() {
            super(C4624j1.zzc);
        }
    }

    static {
        C4624j1 c4624j1 = new C4624j1();
        zzc = c4624j1;
        AbstractC4695t3.n(C4624j1.class, c4624j1);
    }

    public static void v(C4624j1 c4624j1, int i10, C4631k1 c4631k1) {
        C3<C4631k1> c10 = c4624j1.zzh;
        if (!c10.c()) {
            c4624j1.zzh = c10.l(c10.size() << 1);
        }
        c4624j1.zzh.set(i10, c4631k1);
    }

    public static /* synthetic */ void w(C4624j1 c4624j1, String str) {
        c4624j1.zze |= 2;
        c4624j1.zzg = str;
    }

    public static a y() {
        return zzc.o();
    }

    public final C4638l1 A() {
        C4638l1 c4638l1 = this.zzj;
        return c4638l1 == null ? C4638l1.u() : c4638l1;
    }

    public final String B() {
        return this.zzg;
    }

    public final C3 C() {
        return this.zzh;
    }

    public final boolean D() {
        return this.zzk;
    }

    public final boolean E() {
        return this.zzl;
    }

    public final boolean F() {
        return this.zzm;
    }

    public final boolean G() {
        return (this.zze & 8) != 0;
    }

    public final boolean H() {
        return (this.zze & 1) != 0;
    }

    public final boolean I() {
        return (this.zze & 64) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (C4610h1.f53767a[i10 - 1]) {
            case 1:
                return new C4624j1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", C4631k1.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
            case 4:
                return zzc;
            case 5:
                Z3<C4624j1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (C4624j1.class) {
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
        return this.zzh.size();
    }

    public final C4631k1 u(int i10) {
        return this.zzh.get(i10);
    }

    public final int x() {
        return this.zzf;
    }
}
