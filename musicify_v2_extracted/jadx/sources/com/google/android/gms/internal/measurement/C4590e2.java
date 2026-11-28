package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4590e2 extends AbstractC4695t3<C4590e2, b> implements V3 {
    private static final C4590e2 zzc;
    private static volatile Z3<C4590e2> zzd;
    private int zze;
    private int zzf;
    private C3<C4590e2> zzg = C4578c4.f53702e;
    private String zzh = "";
    private String zzi = "";
    private boolean zzj;
    private double zzk;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e2$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum a implements InterfaceC4730y3 {
        UNKNOWN(0),
        STRING(1),
        NUMBER(2),
        BOOLEAN(3),
        STATEMENT(4);

        private final int zzg;

        a(int i10) {
            this.zzg = i10;
        }

        public static a a(int i10) {
            if (i10 == 0) {
                return UNKNOWN;
            }
            if (i10 == 1) {
                return STRING;
            }
            if (i10 == 2) {
                return NUMBER;
            }
            if (i10 == 3) {
                return BOOLEAN;
            }
            if (i10 != 4) {
                return null;
            }
            return STATEMENT;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + a.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e2$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4695t3.b<C4590e2, b> implements V3 {
    }

    static {
        C4590e2 c4590e2 = new C4590e2();
        zzc = c4590e2;
        AbstractC4695t3.n(C4590e2.class, c4590e2);
    }

    public final boolean A() {
        return (this.zze & 16) != 0;
    }

    public final boolean B() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (C4597f2.f53739a[i10 - 1]) {
            case 1:
                return new C4590e2();
            case 2:
                return new b(zzc);
            case 3:
                return new C4592e4(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", C4604g2.f53753a, "zzg", C4590e2.class, "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                Z3<C4590e2> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (C4590e2.class) {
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
        return this.zzk;
    }

    public final a u() {
        a aVarA = a.a(this.zzf);
        return aVarA == null ? a.UNKNOWN : aVarA;
    }

    public final String v() {
        return this.zzh;
    }

    public final String w() {
        return this.zzi;
    }

    public final List<C4590e2> x() {
        return this.zzg;
    }

    public final boolean y() {
        return this.zzj;
    }

    public final boolean z() {
        return (this.zze & 8) != 0;
    }
}
