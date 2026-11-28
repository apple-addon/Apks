package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4686s1 extends AbstractC4695t3<C4686s1, a> implements V3 {
    private static final C4686s1 zzc;
    private static volatile Z3<C4686s1> zzd;
    private int zze;
    private String zzf = "";
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<C4686s1, a> implements V3 {
        public a() {
            super(C4686s1.zzc);
        }

        public final String m() {
            return ((C4686s1) this.f53885b).w();
        }
    }

    static {
        C4686s1 c4686s1 = new C4686s1();
        zzc = c4686s1;
        AbstractC4695t3.n(C4686s1.class, c4686s1);
    }

    public static /* synthetic */ void u(C4686s1 c4686s1, String str) {
        str.getClass();
        c4686s1.zze |= 1;
        c4686s1.zzf = str;
    }

    public final boolean A() {
        return (this.zze & 4) != 0;
    }

    public final boolean B() {
        return (this.zze & 8) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (A1.f53386a[i10 - 1]) {
            case 1:
                return new C4686s1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                Z3<C4686s1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (C4686s1.class) {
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
        return this.zzi;
    }

    public final String w() {
        return this.zzf;
    }

    public final boolean x() {
        return this.zzg;
    }

    public final boolean y() {
        return this.zzh;
    }

    public final boolean z() {
        return (this.zze & 2) != 0;
    }
}
