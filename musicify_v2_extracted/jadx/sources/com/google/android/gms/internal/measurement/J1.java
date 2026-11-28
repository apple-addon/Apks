package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J1 extends AbstractC4695t3<J1, a> implements V3 {
    private static final J1 zzc;
    private static volatile Z3<J1> zzd;
    private int zze;
    private C3<L1> zzf = C4578c4.f53702e;
    private String zzg = "";
    private long zzh;
    private long zzi;
    private int zzj;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<J1, a> implements V3 {
        public a() {
            super(J1.zzc);
        }

        public final void m(L1.a aVar) {
            k();
            J1.z((J1) this.f53885b, (L1) aVar.i());
        }

        public final void n(L1 l10) {
            k();
            J1.z((J1) this.f53885b, l10);
        }

        public final long o() {
            return ((J1) this.f53885b).E();
        }

        public final L1 p(int i10) {
            return ((J1) this.f53885b).u(i10);
        }

        public final long q() {
            return ((J1) this.f53885b).F();
        }

        public final String r() {
            return ((J1) this.f53885b).I();
        }

        public final List<L1> s() {
            return Collections.unmodifiableList(((J1) this.f53885b).J());
        }
    }

    static {
        J1 j10 = new J1();
        zzc = j10;
        AbstractC4695t3.n(J1.class, j10);
    }

    public static /* synthetic */ void A(J1 j10, Iterable iterable) {
        j10.N();
        Q2.g(iterable, j10.zzf);
    }

    public static /* synthetic */ void B(J1 j10, String str) {
        str.getClass();
        j10.zze |= 1;
        j10.zzg = str;
    }

    public static /* synthetic */ void D(long j10, J1 j11) {
        j11.zze |= 2;
        j11.zzh = j10;
    }

    public static a G() {
        return zzc.o();
    }

    public static /* synthetic */ void v(int i10, J1 j10) {
        j10.N();
        j10.zzf.remove(i10);
    }

    public static /* synthetic */ void w(long j10, J1 j11) {
        j11.zze |= 4;
        j11.zzi = j10;
    }

    public static void x(J1 j10) {
        j10.zzf = C4578c4.f53702e;
    }

    public static /* synthetic */ void y(J1 j10, int i10, L1 l10) {
        j10.N();
        j10.zzf.set(i10, l10);
    }

    public static /* synthetic */ void z(J1 j10, L1 l10) {
        l10.getClass();
        j10.N();
        j10.zzf.add(l10);
    }

    public final int C() {
        return this.zzf.size();
    }

    public final long E() {
        return this.zzi;
    }

    public final long F() {
        return this.zzh;
    }

    public final String I() {
        return this.zzg;
    }

    public final C3 J() {
        return this.zzf;
    }

    public final boolean K() {
        return (this.zze & 8) != 0;
    }

    public final boolean L() {
        return (this.zze & 4) != 0;
    }

    public final boolean M() {
        return (this.zze & 2) != 0;
    }

    public final void N() {
        C3<L1> c10 = this.zzf;
        if (c10.c()) {
            return;
        }
        this.zzf = c10.l(c10.size() << 1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (D1.f53423a[i10 - 1]) {
            case 1:
                return new J1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", L1.class, "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                Z3<J1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (J1.class) {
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
        return this.zzj;
    }

    public final L1 u(int i10) {
        return this.zzf.get(i10);
    }
}
