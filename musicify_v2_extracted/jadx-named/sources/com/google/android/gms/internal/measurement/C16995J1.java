package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.J1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16995J1 extends AbstractC17254t3<C16995J1, a> implements InterfaceC17080V3 {
    private static final C16995J1 zzc;
    private static volatile InterfaceC17108Z3<C16995J1> zzd;
    private int zze;
    private InterfaceC16948C3<C17009L1> zzf = C17132c4.f55146e;
    private String zzg = "";
    private long zzh;
    private long zzi;
    private int zzj;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.J1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C16995J1, a> implements InterfaceC17080V3 {
        public a() {
            super(C16995J1.zzc);
        }

        /* JADX INFO: renamed from: m */
        public final void m20872m(C17009L1.a aVar) {
            m21727k();
            C16995J1.m20860z((C16995J1) this.f55330b, (C17009L1) aVar.m21725i());
        }

        /* JADX INFO: renamed from: n */
        public final void m20873n(C17009L1 c17009l1) {
            m21727k();
            C16995J1.m20860z((C16995J1) this.f55330b, c17009l1);
        }

        /* JADX INFO: renamed from: o */
        public final long m20874o() {
            return ((C16995J1) this.f55330b).m20862E();
        }

        /* JADX INFO: renamed from: p */
        public final C17009L1 m20875p(int i10) {
            return ((C16995J1) this.f55330b).m20871u(i10);
        }

        /* JADX INFO: renamed from: q */
        public final long m20876q() {
            return ((C16995J1) this.f55330b).m20863F();
        }

        /* JADX INFO: renamed from: r */
        public final String m20877r() {
            return ((C16995J1) this.f55330b).m20864I();
        }

        /* JADX INFO: renamed from: s */
        public final List<C17009L1> m20878s() {
            return Collections.unmodifiableList(((C16995J1) this.f55330b).m20865J());
        }
    }

    static {
        C16995J1 c16995j1 = new C16995J1();
        zzc = c16995j1;
        AbstractC17254t3.m21718n(C16995J1.class, c16995j1);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m20851A(C16995J1 c16995j1, Iterable iterable) {
        c16995j1.m20869N();
        AbstractC17045Q2.m21243g(iterable, c16995j1.zzf);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m20852B(C16995J1 c16995j1, String str) {
        str.getClass();
        c16995j1.zze |= 1;
        c16995j1.zzg = str;
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m20853D(long j10, C16995J1 c16995j1) {
        c16995j1.zze |= 2;
        c16995j1.zzh = j10;
    }

    /* JADX INFO: renamed from: G */
    public static a m20854G() {
        return zzc.m21719o();
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m20856v(int i10, C16995J1 c16995j1) {
        c16995j1.m20869N();
        c16995j1.zzf.remove(i10);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m20857w(long j10, C16995J1 c16995j1) {
        c16995j1.zze |= 4;
        c16995j1.zzi = j10;
    }

    /* JADX INFO: renamed from: x */
    public static void m20858x(C16995J1 c16995j1) {
        c16995j1.zzf = C17132c4.f55146e;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m20859y(C16995J1 c16995j1, int i10, C17009L1 c17009l1) {
        c16995j1.m20869N();
        c16995j1.zzf.set(i10, c17009l1);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m20860z(C16995J1 c16995j1, C17009L1 c17009l1) {
        c17009l1.getClass();
        c16995j1.m20869N();
        c16995j1.zzf.add(c17009l1);
    }

    /* JADX INFO: renamed from: C */
    public final int m20861C() {
        return this.zzf.size();
    }

    /* JADX INFO: renamed from: E */
    public final long m20862E() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: F */
    public final long m20863F() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: I */
    public final String m20864I() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: J */
    public final InterfaceC16948C3 m20865J() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m20866K() {
        return (this.zze & 8) != 0;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m20867L() {
        return (this.zze & 4) != 0;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m20868M() {
        return (this.zze & 2) != 0;
    }

    /* JADX INFO: renamed from: N */
    public final void m20869N() {
        InterfaceC16948C3<C17009L1> interfaceC16948C3 = this.zzf;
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
                return new C16995J1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", C17009L1.class, "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C16995J1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C16995J1.class) {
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
    public final int m20870t() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: u */
    public final C17009L1 m20871u(int i10) {
        return this.zzf.get(i10);
    }
}
