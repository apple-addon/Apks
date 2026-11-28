package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4652n1 extends AbstractC4695t3<C4652n1, a> implements V3 {
    private static final C4652n1 zzc;
    private static volatile Z3<C4652n1> zzd;
    private int zze;
    private int zzf;
    private boolean zzh;
    private String zzg = "";
    private C3<String> zzi = C4578c4.f53702e;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<C4652n1, a> implements V3 {
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n1$b */
    /* JADX INFO: compiled from: MusicApp */
    public enum b implements InterfaceC4730y3 {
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
        C4652n1 c4652n1 = new C4652n1();
        zzc = c4652n1;
        AbstractC4695t3.n(C4652n1.class, c4652n1);
    }

    public static C4652n1 v() {
        return zzc;
    }

    public final boolean A() {
        return (this.zze & 2) != 0;
    }

    public final boolean B() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (C4610h1.f53767a[i10 - 1]) {
            case 1:
                return new C4652n1();
            case 2:
                return new a(zzc);
            case 3:
                return new C4592e4(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", C4666p1.f53840a, "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                Z3<C4652n1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (C4652n1.class) {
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
        return this.zzi.size();
    }

    public final b u() {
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

    public final String w() {
        return this.zzg;
    }

    public final List<String> x() {
        return this.zzi;
    }

    public final boolean y() {
        return this.zzh;
    }

    public final boolean z() {
        return (this.zze & 4) != 0;
    }
}
