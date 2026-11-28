package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4693t1 extends AbstractC4695t3<C4693t1, a> implements V3 {
    private static final C4693t1 zzc;
    private static volatile Z3<C4693t1> zzd;
    private int zze;
    private long zzf;
    private String zzg = "";
    private int zzh;
    private C3<C4721x1> zzi;
    private C3<C4686s1> zzj;
    private C3<C4617i1> zzk;
    private String zzl;
    private boolean zzm;
    private C3<C4583d2> zzn;
    private C3<C4679r1> zzo;
    private String zzp;
    private String zzq;
    private C4673q1 zzr;
    private C4707v1 zzs;
    private C4728y1 zzt;
    private C4714w1 zzu;
    private C4700u1 zzv;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<C4693t1, a> implements V3 {
        public a() {
            super(C4693t1.zzc);
        }
    }

    static {
        C4693t1 c4693t1 = new C4693t1();
        zzc = c4693t1;
        AbstractC4695t3.n(C4693t1.class, c4693t1);
    }

    public C4693t1() {
        C4578c4<Object> c4578c4 = C4578c4.f53702e;
        this.zzi = c4578c4;
        this.zzj = c4578c4;
        this.zzk = c4578c4;
        this.zzl = "";
        this.zzn = c4578c4;
        this.zzo = c4578c4;
        this.zzp = "";
        this.zzq = "";
    }

    public static a B() {
        return zzc.o();
    }

    public static C4693t1 D() {
        return zzc;
    }

    public static void v(C4693t1 c4693t1) {
        c4693t1.zzk = C4578c4.f53702e;
    }

    public static void w(C4693t1 c4693t1, int i10, C4686s1 c4686s1) {
        C3<C4686s1> c10 = c4693t1.zzj;
        if (!c10.c()) {
            c4693t1.zzj = c10.l(c10.size() << 1);
        }
        c4693t1.zzj.set(i10, c4686s1);
    }

    public static void y(C4693t1 c4693t1) {
        c4693t1.zzn = C4578c4.f53702e;
    }

    public final C4673q1 A() {
        C4673q1 c4673q1 = this.zzr;
        return c4673q1 == null ? C4673q1.t() : c4673q1;
    }

    public final C4728y1 E() {
        C4728y1 c4728y1 = this.zzt;
        return c4728y1 == null ? C4728y1.u() : c4728y1;
    }

    public final String F() {
        return this.zzg;
    }

    public final String G() {
        return this.zzp;
    }

    public final List<C4617i1> H() {
        return this.zzk;
    }

    public final C3 I() {
        return this.zzo;
    }

    public final C3 J() {
        return this.zzn;
    }

    public final C3 K() {
        return this.zzi;
    }

    public final boolean L() {
        return (this.zze & 128) != 0;
    }

    public final boolean M() {
        return (this.zze & 2) != 0;
    }

    public final boolean N() {
        return (this.zze & 512) != 0;
    }

    public final boolean O() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (A1.f53386a[i10 - 1]) {
            case 1:
                return new C4693t1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", C4721x1.class, "zzj", C4686s1.class, "zzk", C4617i1.class, "zzl", "zzm", "zzn", C4583d2.class, "zzo", C4679r1.class, "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv"});
            case 4:
                return zzc;
            case 5:
                Z3<C4693t1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (C4693t1.class) {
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
        return this.zzn.size();
    }

    public final C4686s1 u(int i10) {
        return this.zzj.get(i10);
    }

    public final int x() {
        return this.zzj.size();
    }

    public final long z() {
        return this.zzf;
    }
}
