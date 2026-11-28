package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N1 extends AbstractC4695t3<N1, a> implements V3 {
    private static final N1 zzc;
    private static volatile Z3<N1> zzd;
    private int zze;
    private C3<O1> zzf = C4578c4.f53702e;
    private String zzg = "";
    private String zzh = "";
    private int zzi;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<N1, a> implements V3 {
        public a() {
            super(N1.zzc);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum b implements InterfaceC4730y3 {
        SDK(0),
        SGTM(1);

        private final int zzd;

        b(int i10) {
            this.zzd = i10;
        }

        public static b a(int i10) {
            if (i10 == 0) {
                return SDK;
            }
            if (i10 != 1) {
                return null;
            }
            return SGTM;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + b.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
        }
    }

    static {
        N1 n10 = new N1();
        zzc = n10;
        AbstractC4695t3.n(N1.class, n10);
    }

    public static void A(N1 n10) {
        n10.zzf = C4578c4.f53702e;
    }

    public static /* synthetic */ void B(N1 n10, String str) {
        str.getClass();
        n10.zze |= 2;
        n10.zzh = str;
    }

    public static a C() {
        return zzc.o();
    }

    public static a u(N1 n10) {
        a aVarO = zzc.o();
        aVarO.h(n10);
        return aVarO;
    }

    public static /* synthetic */ void w(N1 n10, int i10, O1 o10) {
        n10.J();
        n10.zzf.set(i10, o10);
    }

    public static /* synthetic */ void x(N1 n10, O1 o10) {
        n10.J();
        n10.zzf.add(o10);
    }

    public static /* synthetic */ void y(N1 n10, String str) {
        str.getClass();
        n10.zze |= 1;
        n10.zzg = str;
    }

    public static /* synthetic */ void z(N1 n10, ArrayList arrayList) {
        n10.J();
        Q2.g(arrayList, n10.zzf);
    }

    public final String E() {
        return this.zzg;
    }

    public final String F() {
        return this.zzh;
    }

    public final List<O1> G() {
        return this.zzf;
    }

    public final boolean H() {
        return (this.zze & 1) != 0;
    }

    public final boolean I() {
        return (this.zze & 2) != 0;
    }

    public final void J() {
        C3<O1> c10 = this.zzf;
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
                return new N1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zze", "zzf", O1.class, "zzg", "zzh", "zzi", W1.f53629a});
            case 4:
                return zzc;
            case 5:
                Z3<N1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (N1.class) {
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
        return this.zzf.size();
    }

    public final O1 v(int i10) {
        return this.zzf.get(i10);
    }
}
