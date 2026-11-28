package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17044Q1 extends AbstractC17254t3<C17044Q1, a> implements InterfaceC17080V3 {
    private static final C17044Q1 zzc;
    private static volatile InterfaceC17108Z3<C17044Q1> zzd;
    private InterfaceC17296z3 zze;
    private InterfaceC17296z3 zzf;
    private InterfaceC16948C3<C16988I1> zzg;
    private InterfaceC16948C3<C17050R1> zzh;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Q1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17044Q1, a> implements InterfaceC17080V3 {
        public a() {
            super(C17044Q1.zzc);
        }
    }

    static {
        C17044Q1 c17044q1 = new C17044Q1();
        zzc = c17044q1;
        AbstractC17254t3.m21718n(C17044Q1.class, c17044q1);
    }

    public C17044Q1() {
        C17011L3 c17011l3 = C17011L3.f54991e;
        this.zze = c17011l3;
        this.zzf = c17011l3;
        C17132c4<Object> c17132c4 = C17132c4.f55146e;
        this.zzg = c17132c4;
        this.zzh = c17132c4;
    }

    /* JADX INFO: renamed from: A */
    public static void m21224A(C17044Q1 c17044q1) {
        c17044q1.zzh = C17132c4.f55146e;
    }

    /* JADX INFO: renamed from: B */
    public static void m21225B(C17044Q1 c17044q1, List list) {
        InterfaceC16948C3<C17050R1> interfaceC16948C3 = c17044q1.zzh;
        if (!interfaceC16948C3.mo20758c()) {
            c17044q1.zzh = interfaceC16948C3.mo20759l(interfaceC16948C3.size() << 1);
        }
        AbstractC17045Q2.m21243g(list, c17044q1.zzh);
    }

    /* JADX INFO: renamed from: D */
    public static void m21226D(C17044Q1 c17044q1) {
        c17044q1.zze = C17011L3.f54991e;
    }

    /* JADX INFO: renamed from: E */
    public static void m21227E(C17044Q1 c17044q1, List list) {
        InterfaceC16948C3 interfaceC16948C3 = c17044q1.zze;
        if (!((AbstractC17058S2) interfaceC16948C3).f55040a) {
            c17044q1.zze = ((C17011L3) interfaceC16948C3).mo20759l(interfaceC16948C3.size() << 1);
        }
        AbstractC17045Q2.m21243g(list, c17044q1.zze);
    }

    /* JADX INFO: renamed from: F */
    public static a m21228F() {
        return zzc.m21719o();
    }

    /* JADX INFO: renamed from: H */
    public static C17044Q1 m21230H() {
        return zzc;
    }

    /* JADX INFO: renamed from: u */
    public static void m21231u(C17044Q1 c17044q1) {
        c17044q1.zzg = C17132c4.f55146e;
    }

    /* JADX INFO: renamed from: v */
    public static void m21232v(C17044Q1 c17044q1, ArrayList arrayList) {
        InterfaceC16948C3<C16988I1> interfaceC16948C3 = c17044q1.zzg;
        if (!interfaceC16948C3.mo20758c()) {
            c17044q1.zzg = interfaceC16948C3.mo20759l(interfaceC16948C3.size() << 1);
        }
        AbstractC17045Q2.m21243g(arrayList, c17044q1.zzg);
    }

    /* JADX INFO: renamed from: x */
    public static void m21233x(C17044Q1 c17044q1) {
        c17044q1.zzf = C17011L3.f54991e;
    }

    /* JADX INFO: renamed from: y */
    public static void m21234y(C17044Q1 c17044q1, List list) {
        InterfaceC16948C3 interfaceC16948C3 = c17044q1.zzf;
        if (!((AbstractC17058S2) interfaceC16948C3).f55040a) {
            c17044q1.zzf = ((C17011L3) interfaceC16948C3).mo20759l(interfaceC16948C3.size() << 1);
        }
        AbstractC17045Q2.m21243g(list, c17044q1.zzf);
    }

    /* JADX INFO: renamed from: C */
    public final int m21235C() {
        return this.zze.size();
    }

    /* JADX INFO: renamed from: I */
    public final InterfaceC16948C3 m21236I() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: J */
    public final List<Long> m21237J() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: K */
    public final InterfaceC16948C3 m21238K() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: L */
    public final List<Long> m21239L() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16953D1.f54864a[i10 - 1]) {
            case 1:
                return new C17044Q1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", C16988I1.class, "zzh", C17050R1.class});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17044Q1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17044Q1.class) {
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
    public final int m21240t() {
        return this.zzg.size();
    }

    /* JADX INFO: renamed from: w */
    public final int m21241w() {
        return this.zzf.size();
    }

    /* JADX INFO: renamed from: z */
    public final int m21242z() {
        return this.zzh.size();
    }
}
