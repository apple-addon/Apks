package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17146e2 extends AbstractC17254t3<C17146e2, b> implements InterfaceC17080V3 {
    private static final C17146e2 zzc;
    private static volatile InterfaceC17108Z3<C17146e2> zzd;
    private int zze;
    private int zzf;
    private InterfaceC16948C3<C17146e2> zzg = C17132c4.f55146e;
    private String zzh = "";
    private String zzi = "";
    private boolean zzj;
    private double zzk;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e2$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum a implements InterfaceC17289y3 {
        UNKNOWN(0),
        STRING(1),
        NUMBER(2),
        BOOLEAN(3),
        STATEMENT(4);

        private final int zzg;

        a(int i10) {
            this.zzg = i10;
        }

        /* JADX INFO: renamed from: a */
        public static a m21419a(int i10) {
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
    public static final class b extends AbstractC17254t3.b<C17146e2, b> implements InterfaceC17080V3 {
    }

    static {
        C17146e2 c17146e2 = new C17146e2();
        zzc = c17146e2;
        AbstractC17254t3.m21718n(C17146e2.class, c17146e2);
    }

    /* JADX INFO: renamed from: A */
    public final boolean m21410A() {
        return (this.zze & 16) != 0;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m21411B() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C17154f2.f55183a[i10 - 1]) {
            case 1:
                return new C17146e2();
            case 2:
                return new b(zzc);
            case 3:
                return new C17148e4(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", C17162g2.f55197a, "zzg", C17146e2.class, "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17146e2> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17146e2.class) {
                    try {
                        aVar = zzd;
                        if (aVar == null) {
                            aVar = new AbstractC17254t3.a(5);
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

    /* JADX INFO: renamed from: t */
    public final double m21412t() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: u */
    public final a m21413u() {
        a aVarM21419a = a.m21419a(this.zzf);
        return aVarM21419a == null ? a.UNKNOWN : aVarM21419a;
    }

    /* JADX INFO: renamed from: v */
    public final String m21414v() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: w */
    public final String m21415w() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: x */
    public final List<C17146e2> m21416x() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m21417y() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m21418z() {
        return (this.zze & 8) != 0;
    }
}
