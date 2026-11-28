package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.R1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17050R1 extends AbstractC17254t3<C17050R1, a> implements InterfaceC17080V3 {
    private static final C17050R1 zzc;
    private static volatile InterfaceC17108Z3<C17050R1> zzd;
    private int zze;
    private int zzf;
    private InterfaceC17296z3 zzg = C17011L3.f54991e;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.R1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17050R1, a> implements InterfaceC17080V3 {
        public a() {
            super(C17050R1.zzc);
        }
    }

    static {
        C17050R1 c17050r1 = new C17050R1();
        zzc = c17050r1;
        AbstractC17254t3.m21718n(C17050R1.class, c17050r1);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m21255v(C17050R1 c17050r1, int i10) {
        c17050r1.zze |= 1;
        c17050r1.zzf = i10;
    }

    /* JADX INFO: renamed from: w */
    public static void m21256w(C17050R1 c17050r1, List list) {
        InterfaceC16948C3 interfaceC16948C3 = c17050r1.zzg;
        if (!((AbstractC17058S2) interfaceC16948C3).f55040a) {
            c17050r1.zzg = ((C17011L3) interfaceC16948C3).mo20759l(interfaceC16948C3.size() << 1);
        }
        AbstractC17045Q2.m21243g(list, c17050r1.zzg);
    }

    /* JADX INFO: renamed from: y */
    public static a m21257y() {
        return zzc.m21719o();
    }

    /* JADX INFO: renamed from: A */
    public final List<Long> m21259A() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m21260B() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16953D1.f54864a[i10 - 1]) {
            case 1:
                return new C17050R1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17050R1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17050R1.class) {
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
    public final int m21261t() {
        return this.zzg.size();
    }

    /* JADX INFO: renamed from: u */
    public final long m21262u(int i10) {
        return ((C17011L3) this.zzg).m20986e(i10);
    }

    /* JADX INFO: renamed from: x */
    public final int m21263x() {
        return this.zzf;
    }
}
