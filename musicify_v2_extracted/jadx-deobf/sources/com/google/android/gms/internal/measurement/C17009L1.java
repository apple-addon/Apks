package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.L1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17009L1 extends AbstractC17254t3<C17009L1, a> implements InterfaceC17080V3 {
    private static final C17009L1 zzc;
    private static volatile InterfaceC17108Z3<C17009L1> zzd;
    private int zze;
    private long zzh;
    private float zzi;
    private double zzj;
    private String zzf = "";
    private String zzg = "";
    private InterfaceC16948C3<C17009L1> zzk = C17132c4.f55146e;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.L1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17009L1, a> implements InterfaceC17080V3 {
        public a() {
            super(C17009L1.zzc);
        }

        /* JADX INFO: renamed from: m */
        public final void m20982m(long j10) {
            m21727k();
            C17009L1.m20965v((C17009L1) this.f55330b, j10);
        }

        /* JADX INFO: renamed from: n */
        public final void m20983n(String str) {
            m21727k();
            C17009L1.m20967x((C17009L1) this.f55330b, str);
        }

        /* JADX INFO: renamed from: o */
        public final void m20984o(String str) {
            m21727k();
            C17009L1.m20959C((C17009L1) this.f55330b, str);
        }
    }

    static {
        C17009L1 c17009l1 = new C17009L1();
        zzc = c17009l1;
        AbstractC17254t3.m21718n(C17009L1.class, c17009l1);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m20958B(C17009L1 c17009l1) {
        c17009l1.zze &= -5;
        c17009l1.zzh = 0L;
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m20959C(C17009L1 c17009l1, String str) {
        str.getClass();
        c17009l1.zze |= 2;
        c17009l1.zzg = str;
    }

    /* JADX INFO: renamed from: E */
    public static void m20960E(C17009L1 c17009l1) {
        c17009l1.zzk = C17132c4.f55146e;
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ void m20961G(C17009L1 c17009l1) {
        c17009l1.zze &= -3;
        c17009l1.zzg = zzc.zzg;
    }

    /* JADX INFO: renamed from: H */
    public static a m20962H() {
        return zzc.m21719o();
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m20964u(C17009L1 c17009l1, double d10) {
        c17009l1.zze |= 16;
        c17009l1.zzj = d10;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m20965v(C17009L1 c17009l1, long j10) {
        c17009l1.zze |= 4;
        c17009l1.zzh = j10;
    }

    /* JADX INFO: renamed from: w */
    public static void m20966w(C17009L1 c17009l1, C17009L1 c17009l2) {
        InterfaceC16948C3<C17009L1> interfaceC16948C3 = c17009l1.zzk;
        if (!interfaceC16948C3.mo20758c()) {
            c17009l1.zzk = interfaceC16948C3.mo20759l(interfaceC16948C3.size() << 1);
        }
        c17009l1.zzk.add(c17009l2);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m20967x(C17009L1 c17009l1, String str) {
        str.getClass();
        c17009l1.zze |= 1;
        c17009l1.zzf = str;
    }

    /* JADX INFO: renamed from: y */
    public static void m20968y(C17009L1 c17009l1, ArrayList arrayList) {
        InterfaceC16948C3<C17009L1> interfaceC16948C3 = c17009l1.zzk;
        if (!interfaceC16948C3.mo20758c()) {
            c17009l1.zzk = interfaceC16948C3.mo20759l(interfaceC16948C3.size() << 1);
        }
        AbstractC17045Q2.m21243g(arrayList, c17009l1.zzk);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m20969z(C17009L1 c17009l1) {
        c17009l1.zze &= -17;
        c17009l1.zzj = 0.0d;
    }

    /* JADX INFO: renamed from: A */
    public final float m20970A() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: D */
    public final int m20971D() {
        return this.zzk.size();
    }

    /* JADX INFO: renamed from: F */
    public final long m20972F() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: J */
    public final String m20973J() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: K */
    public final String m20974K() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: L */
    public final List<C17009L1> m20975L() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m20976M() {
        return (this.zze & 16) != 0;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m20977N() {
        return (this.zze & 8) != 0;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m20978O() {
        return (this.zze & 4) != 0;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m20979P() {
        return (this.zze & 1) != 0;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m20980Q() {
        return (this.zze & 2) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16953D1.f54864a[i10 - 1]) {
            case 1:
                return new C17009L1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", C17009L1.class});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17009L1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17009L1.class) {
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
    public final double m20981t() {
        return this.zzj;
    }
}
