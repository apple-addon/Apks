package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L1 extends AbstractC4695t3<L1, a> implements V3 {
    private static final L1 zzc;
    private static volatile Z3<L1> zzd;
    private int zze;
    private long zzh;
    private float zzi;
    private double zzj;
    private String zzf = "";
    private String zzg = "";
    private C3<L1> zzk = C4578c4.f53702e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<L1, a> implements V3 {
        public a() {
            super(L1.zzc);
        }

        public final void m(long j10) {
            k();
            L1.v((L1) this.f53885b, j10);
        }

        public final void n(String str) {
            k();
            L1.x((L1) this.f53885b, str);
        }

        public final void o(String str) {
            k();
            L1.C((L1) this.f53885b, str);
        }
    }

    static {
        L1 l10 = new L1();
        zzc = l10;
        AbstractC4695t3.n(L1.class, l10);
    }

    public static /* synthetic */ void B(L1 l10) {
        l10.zze &= -5;
        l10.zzh = 0L;
    }

    public static /* synthetic */ void C(L1 l10, String str) {
        str.getClass();
        l10.zze |= 2;
        l10.zzg = str;
    }

    public static void E(L1 l10) {
        l10.zzk = C4578c4.f53702e;
    }

    public static /* synthetic */ void G(L1 l10) {
        l10.zze &= -3;
        l10.zzg = zzc.zzg;
    }

    public static a H() {
        return zzc.o();
    }

    public static /* synthetic */ void u(L1 l10, double d10) {
        l10.zze |= 16;
        l10.zzj = d10;
    }

    public static /* synthetic */ void v(L1 l10, long j10) {
        l10.zze |= 4;
        l10.zzh = j10;
    }

    public static void w(L1 l10, L1 l11) {
        C3<L1> c10 = l10.zzk;
        if (!c10.c()) {
            l10.zzk = c10.l(c10.size() << 1);
        }
        l10.zzk.add(l11);
    }

    public static /* synthetic */ void x(L1 l10, String str) {
        str.getClass();
        l10.zze |= 1;
        l10.zzf = str;
    }

    public static void y(L1 l10, ArrayList arrayList) {
        C3<L1> c10 = l10.zzk;
        if (!c10.c()) {
            l10.zzk = c10.l(c10.size() << 1);
        }
        Q2.g(arrayList, l10.zzk);
    }

    public static /* synthetic */ void z(L1 l10) {
        l10.zze &= -17;
        l10.zzj = 0.0d;
    }

    public final float A() {
        return this.zzi;
    }

    public final int D() {
        return this.zzk.size();
    }

    public final long F() {
        return this.zzh;
    }

    public final String J() {
        return this.zzf;
    }

    public final String K() {
        return this.zzg;
    }

    public final List<L1> L() {
        return this.zzk;
    }

    public final boolean M() {
        return (this.zze & 16) != 0;
    }

    public final boolean N() {
        return (this.zze & 8) != 0;
    }

    public final boolean O() {
        return (this.zze & 4) != 0;
    }

    public final boolean P() {
        return (this.zze & 1) != 0;
    }

    public final boolean Q() {
        return (this.zze & 2) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (D1.f53423a[i10 - 1]) {
            case 1:
                return new L1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", L1.class});
            case 4:
                return zzc;
            case 5:
                Z3<L1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (L1.class) {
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

    public final double t() {
        return this.zzj;
    }
}
