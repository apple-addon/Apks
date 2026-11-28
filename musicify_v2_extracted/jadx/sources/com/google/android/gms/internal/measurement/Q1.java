package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q1 extends AbstractC4695t3<Q1, a> implements V3 {
    private static final Q1 zzc;
    private static volatile Z3<Q1> zzd;
    private InterfaceC4737z3 zze;
    private InterfaceC4737z3 zzf;
    private C3<I1> zzg;
    private C3<R1> zzh;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<Q1, a> implements V3 {
        public a() {
            super(Q1.zzc);
        }
    }

    static {
        Q1 q2 = new Q1();
        zzc = q2;
        AbstractC4695t3.n(Q1.class, q2);
    }

    public Q1() {
        L3 l10 = L3.f53548e;
        this.zze = l10;
        this.zzf = l10;
        C4578c4<Object> c4578c4 = C4578c4.f53702e;
        this.zzg = c4578c4;
        this.zzh = c4578c4;
    }

    public static void A(Q1 q2) {
        q2.zzh = C4578c4.f53702e;
    }

    public static void B(Q1 q2, List list) {
        C3<R1> c10 = q2.zzh;
        if (!c10.c()) {
            q2.zzh = c10.l(c10.size() << 1);
        }
        Q2.g(list, q2.zzh);
    }

    public static void D(Q1 q2) {
        q2.zze = L3.f53548e;
    }

    public static void E(Q1 q2, List list) {
        C3 c10 = q2.zze;
        if (!((S2) c10).f53597a) {
            q2.zze = ((L3) c10).l(c10.size() << 1);
        }
        Q2.g(list, q2.zze);
    }

    public static a F() {
        return zzc.o();
    }

    public static Q1 H() {
        return zzc;
    }

    public static void u(Q1 q2) {
        q2.zzg = C4578c4.f53702e;
    }

    public static void v(Q1 q2, ArrayList arrayList) {
        C3<I1> c10 = q2.zzg;
        if (!c10.c()) {
            q2.zzg = c10.l(c10.size() << 1);
        }
        Q2.g(arrayList, q2.zzg);
    }

    public static void x(Q1 q2) {
        q2.zzf = L3.f53548e;
    }

    public static void y(Q1 q2, List list) {
        C3 c10 = q2.zzf;
        if (!((S2) c10).f53597a) {
            q2.zzf = ((L3) c10).l(c10.size() << 1);
        }
        Q2.g(list, q2.zzf);
    }

    public final int C() {
        return this.zze.size();
    }

    public final C3 I() {
        return this.zzg;
    }

    public final List<Long> J() {
        return this.zzf;
    }

    public final C3 K() {
        return this.zzh;
    }

    public final List<Long> L() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (D1.f53423a[i10 - 1]) {
            case 1:
                return new Q1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", I1.class, "zzh", R1.class});
            case 4:
                return zzc;
            case 5:
                Z3<Q1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (Q1.class) {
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

    public final int w() {
        return this.zzf.size();
    }

    public final int z() {
        return this.zzh.size();
    }
}
