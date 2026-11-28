package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4617i1 extends AbstractC4695t3<C4617i1, a> implements V3 {
    private static final C4617i1 zzc;
    private static volatile Z3<C4617i1> zzd;
    private int zze;
    private int zzf;
    private C3<C4645m1> zzg;
    private C3<C4624j1> zzh;
    private boolean zzi;
    private boolean zzj;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<C4617i1, a> implements V3 {
        public a() {
            super(C4617i1.zzc);
        }
    }

    static {
        C4617i1 c4617i1 = new C4617i1();
        zzc = c4617i1;
        AbstractC4695t3.n(C4617i1.class, c4617i1);
    }

    public C4617i1() {
        C4578c4<Object> c4578c4 = C4578c4.f53702e;
        this.zzg = c4578c4;
        this.zzh = c4578c4;
    }

    public static void v(C4617i1 c4617i1, int i10, C4624j1 c4624j1) {
        C3<C4624j1> c10 = c4617i1.zzh;
        if (!c10.c()) {
            c4617i1.zzh = c10.l(c10.size() << 1);
        }
        c4617i1.zzh.set(i10, c4624j1);
    }

    public static void w(C4617i1 c4617i1, int i10, C4645m1 c4645m1) {
        C3<C4645m1> c10 = c4617i1.zzg;
        if (!c10.c()) {
            c4617i1.zzg = c10.l(c10.size() << 1);
        }
        c4617i1.zzg.set(i10, c4645m1);
    }

    public final List<C4624j1> B() {
        return this.zzh;
    }

    public final List<C4645m1> C() {
        return this.zzg;
    }

    public final boolean D() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (C4610h1.f53767a[i10 - 1]) {
            case 1:
                return new C4617i1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", C4645m1.class, "zzh", C4624j1.class, "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                Z3<C4617i1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (C4617i1.class) {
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

    public final C4624j1 u(int i10) {
        return this.zzh.get(i10);
    }

    public final int x() {
        return this.zzh.size();
    }

    public final C4645m1 y(int i10) {
        return this.zzg.get(i10);
    }

    public final int z() {
        return this.zzg.size();
    }
}
