package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.N1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17023N1 extends AbstractC17254t3<C17023N1, a> implements InterfaceC17080V3 {
    private static final C17023N1 zzc;
    private static volatile InterfaceC17108Z3<C17023N1> zzd;
    private int zze;
    private InterfaceC16948C3<C17030O1> zzf = C17132c4.f55146e;
    private String zzg = "";
    private String zzh = "";
    private int zzi;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.N1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17023N1, a> implements InterfaceC17080V3 {
        public a() {
            super(C17023N1.zzc);
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.N1$b */
    /* JADX INFO: compiled from: MusicApp */
    public enum b implements InterfaceC17289y3 {
        SDK(0),
        SGTM(1);

        private final int zzd;

        b(int i10) {
            this.zzd = i10;
        }

        /* JADX INFO: renamed from: a */
        public static b m21010a(int i10) {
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
        C17023N1 c17023n1 = new C17023N1();
        zzc = c17023n1;
        AbstractC17254t3.m21718n(C17023N1.class, c17023n1);
    }

    /* JADX INFO: renamed from: A */
    public static void m20993A(C17023N1 c17023n1) {
        c17023n1.zzf = C17132c4.f55146e;
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m20994B(C17023N1 c17023n1, String str) {
        str.getClass();
        c17023n1.zze |= 2;
        c17023n1.zzh = str;
    }

    /* JADX INFO: renamed from: C */
    public static a m20995C() {
        return zzc.m21719o();
    }

    /* JADX INFO: renamed from: u */
    public static a m20997u(C17023N1 c17023n1) {
        a aVarM21719o = zzc.m21719o();
        aVarM21719o.m21724h(c17023n1);
        return aVarM21719o;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m20998w(C17023N1 c17023n1, int i10, C17030O1 c17030o1) {
        c17023n1.m21007J();
        c17023n1.zzf.set(i10, c17030o1);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m20999x(C17023N1 c17023n1, C17030O1 c17030o1) {
        c17023n1.m21007J();
        c17023n1.zzf.add(c17030o1);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m21000y(C17023N1 c17023n1, String str) {
        str.getClass();
        c17023n1.zze |= 1;
        c17023n1.zzg = str;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m21001z(C17023N1 c17023n1, ArrayList arrayList) {
        c17023n1.m21007J();
        AbstractC17045Q2.m21243g(arrayList, c17023n1.zzf);
    }

    /* JADX INFO: renamed from: E */
    public final String m21002E() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: F */
    public final String m21003F() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: G */
    public final List<C17030O1> m21004G() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m21005H() {
        return (this.zze & 1) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m21006I() {
        return (this.zze & 2) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final void m21007J() {
        InterfaceC16948C3<C17030O1> interfaceC16948C3 = this.zzf;
        if (interfaceC16948C3.mo20758c()) {
            return;
        }
        this.zzf = interfaceC16948C3.mo20759l(interfaceC16948C3.size() << 1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16953D1.f54864a[i10 - 1]) {
            case 1:
                return new C17023N1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zze", "zzf", C17030O1.class, "zzg", "zzh", "zzi", C17085W1.f55072a});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17023N1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17023N1.class) {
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
    public final int m21008t() {
        return this.zzf.size();
    }

    /* JADX INFO: renamed from: v */
    public final C17030O1 m21009v(int i10) {
        return this.zzf.get(i10);
    }
}
