package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17175i1 extends AbstractC17254t3<C17175i1, a> implements InterfaceC17080V3 {
    private static final C17175i1 zzc;
    private static volatile InterfaceC17108Z3<C17175i1> zzd;
    private int zze;
    private int zzf;
    private InterfaceC16948C3<C17203m1> zzg;
    private InterfaceC16948C3<C17182j1> zzh;
    private boolean zzi;
    private boolean zzj;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17175i1, a> implements InterfaceC17080V3 {
        public a() {
            super(C17175i1.zzc);
        }
    }

    static {
        C17175i1 c17175i1 = new C17175i1();
        zzc = c17175i1;
        AbstractC17254t3.m21718n(C17175i1.class, c17175i1);
    }

    public C17175i1() {
        C17132c4<Object> c17132c4 = C17132c4.f55146e;
        this.zzg = c17132c4;
        this.zzh = c17132c4;
    }

    /* JADX INFO: renamed from: v */
    public static void m21524v(C17175i1 c17175i1, int i10, C17182j1 c17182j1) {
        InterfaceC16948C3<C17182j1> interfaceC16948C3 = c17175i1.zzh;
        if (!interfaceC16948C3.mo20758c()) {
            c17175i1.zzh = interfaceC16948C3.mo20759l(interfaceC16948C3.size() << 1);
        }
        c17175i1.zzh.set(i10, c17182j1);
    }

    /* JADX INFO: renamed from: w */
    public static void m21525w(C17175i1 c17175i1, int i10, C17203m1 c17203m1) {
        InterfaceC16948C3<C17203m1> interfaceC16948C3 = c17175i1.zzg;
        if (!interfaceC16948C3.mo20758c()) {
            c17175i1.zzg = interfaceC16948C3.mo20759l(interfaceC16948C3.size() << 1);
        }
        c17175i1.zzg.set(i10, c17203m1);
    }

    /* JADX INFO: renamed from: B */
    public final List<C17182j1> m21526B() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: C */
    public final List<C17203m1> m21527C() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m21528D() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C17168h1.f55211a[i10 - 1]) {
            case 1:
                return new C17175i1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", C17203m1.class, "zzh", C17182j1.class, "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17175i1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17175i1.class) {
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
    public final int m21529t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: u */
    public final C17182j1 m21530u(int i10) {
        return this.zzh.get(i10);
    }

    /* JADX INFO: renamed from: x */
    public final int m21531x() {
        return this.zzh.size();
    }

    /* JADX INFO: renamed from: y */
    public final C17203m1 m21532y(int i10) {
        return this.zzg.get(i10);
    }

    /* JADX INFO: renamed from: z */
    public final int m21533z() {
        return this.zzg.size();
    }
}
