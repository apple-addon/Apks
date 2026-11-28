package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17210n1 extends AbstractC17254t3<C17210n1, a> implements InterfaceC17080V3 {
    private static final C17210n1 zzc;
    private static volatile InterfaceC17108Z3<C17210n1> zzd;
    private int zze;
    private int zzf;
    private boolean zzh;
    private String zzg = "";
    private InterfaceC16948C3<String> zzi = C17132c4.f55146e;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17210n1, a> implements InterfaceC17080V3 {
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n1$b */
    /* JADX INFO: compiled from: MusicApp */
    public enum b implements InterfaceC17289y3 {
        UNKNOWN_MATCH_TYPE(0),
        REGEXP(1),
        BEGINS_WITH(2),
        ENDS_WITH(3),
        PARTIAL(4),
        EXACT(5),
        IN_LIST(6);

        private final int zzi;

        b(int i10) {
            this.zzi = i10;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + b.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzi + " name=" + name() + '>';
        }
    }

    static {
        C17210n1 c17210n1 = new C17210n1();
        zzc = c17210n1;
        AbstractC17254t3.m21718n(C17210n1.class, c17210n1);
    }

    /* JADX INFO: renamed from: v */
    public static C17210n1 m21612v() {
        return zzc;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m21613A() {
        return (this.zze & 2) != 0;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m21614B() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C17168h1.f55211a[i10 - 1]) {
            case 1:
                return new C17210n1();
            case 2:
                return new a(zzc);
            case 3:
                return new C17148e4(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", C17224p1.f55284a, "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17210n1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17210n1.class) {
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
    public final int m21615t() {
        return this.zzi.size();
    }

    /* JADX INFO: renamed from: u */
    public final b m21616u() {
        b bVar;
        switch (this.zzf) {
            case 0:
                bVar = b.UNKNOWN_MATCH_TYPE;
                break;
            case 1:
                bVar = b.REGEXP;
                break;
            case 2:
                bVar = b.BEGINS_WITH;
                break;
            case 3:
                bVar = b.ENDS_WITH;
                break;
            case 4:
                bVar = b.PARTIAL;
                break;
            case 5:
                bVar = b.EXACT;
                break;
            case 6:
                bVar = b.IN_LIST;
                break;
            default:
                bVar = null;
                break;
        }
        return bVar == null ? b.UNKNOWN_MATCH_TYPE : bVar;
    }

    /* JADX INFO: renamed from: w */
    public final String m21617w() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: x */
    public final List<String> m21618x() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m21619y() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m21620z() {
        return (this.zze & 4) != 0;
    }
}
