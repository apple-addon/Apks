package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17252t1 extends AbstractC17254t3<C17252t1, a> implements InterfaceC17080V3 {
    private static final C17252t1 zzc;
    private static volatile InterfaceC17108Z3<C17252t1> zzd;
    private int zze;
    private long zzf;
    private String zzg = "";
    private int zzh;
    private InterfaceC16948C3<C17280x1> zzi;
    private InterfaceC16948C3<C17245s1> zzj;
    private InterfaceC16948C3<C17175i1> zzk;
    private String zzl;
    private boolean zzm;
    private InterfaceC16948C3<C17138d2> zzn;
    private InterfaceC16948C3<C17238r1> zzo;
    private String zzp;
    private String zzq;
    private C17231q1 zzr;
    private C17266v1 zzs;
    private C17287y1 zzt;
    private C17273w1 zzu;
    private C17259u1 zzv;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17252t1, a> implements InterfaceC17080V3 {
        public a() {
            super(C17252t1.zzc);
        }
    }

    static {
        C17252t1 c17252t1 = new C17252t1();
        zzc = c17252t1;
        AbstractC17254t3.m21718n(C17252t1.class, c17252t1);
    }

    public C17252t1() {
        C17132c4<Object> c17132c4 = C17132c4.f55146e;
        this.zzi = c17132c4;
        this.zzj = c17132c4;
        this.zzk = c17132c4;
        this.zzl = "";
        this.zzn = c17132c4;
        this.zzo = c17132c4;
        this.zzp = "";
        this.zzq = "";
    }

    /* JADX INFO: renamed from: B */
    public static a m21692B() {
        return zzc.m21719o();
    }

    /* JADX INFO: renamed from: D */
    public static C17252t1 m21694D() {
        return zzc;
    }

    /* JADX INFO: renamed from: v */
    public static void m21695v(C17252t1 c17252t1) {
        c17252t1.zzk = C17132c4.f55146e;
    }

    /* JADX INFO: renamed from: w */
    public static void m21696w(C17252t1 c17252t1, int i10, C17245s1 c17245s1) {
        InterfaceC16948C3<C17245s1> interfaceC16948C3 = c17252t1.zzj;
        if (!interfaceC16948C3.mo20758c()) {
            c17252t1.zzj = interfaceC16948C3.mo20759l(interfaceC16948C3.size() << 1);
        }
        c17252t1.zzj.set(i10, c17245s1);
    }

    /* JADX INFO: renamed from: y */
    public static void m21697y(C17252t1 c17252t1) {
        c17252t1.zzn = C17132c4.f55146e;
    }

    /* JADX INFO: renamed from: A */
    public final C17231q1 m21698A() {
        C17231q1 c17231q1 = this.zzr;
        return c17231q1 == null ? C17231q1.m21630t() : c17231q1;
    }

    /* JADX INFO: renamed from: E */
    public final C17287y1 m21699E() {
        C17287y1 c17287y1 = this.zzt;
        return c17287y1 == null ? C17287y1.m21750u() : c17287y1;
    }

    /* JADX INFO: renamed from: F */
    public final String m21700F() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: G */
    public final String m21701G() {
        return this.zzp;
    }

    /* JADX INFO: renamed from: H */
    public final List<C17175i1> m21702H() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: I */
    public final InterfaceC16948C3 m21703I() {
        return this.zzo;
    }

    /* JADX INFO: renamed from: J */
    public final InterfaceC16948C3 m21704J() {
        return this.zzn;
    }

    /* JADX INFO: renamed from: K */
    public final InterfaceC16948C3 m21705K() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m21706L() {
        return (this.zze & 128) != 0;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m21707M() {
        return (this.zze & 2) != 0;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m21708N() {
        return (this.zze & 512) != 0;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m21709O() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16932A1.f54827a[i10 - 1]) {
            case 1:
                return new C17252t1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", C17280x1.class, "zzj", C17245s1.class, "zzk", C17175i1.class, "zzl", "zzm", "zzn", C17138d2.class, "zzo", C17238r1.class, "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17252t1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17252t1.class) {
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
    public final int m21710t() {
        return this.zzn.size();
    }

    /* JADX INFO: renamed from: u */
    public final C17245s1 m21711u(int i10) {
        return this.zzj.get(i10);
    }

    /* JADX INFO: renamed from: x */
    public final int m21712x() {
        return this.zzj.size();
    }

    /* JADX INFO: renamed from: z */
    public final long m21713z() {
        return this.zzf;
    }
}
