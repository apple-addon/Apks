package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.E1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16960E1 extends AbstractC17254t3<C16960E1, a> implements InterfaceC17080V3 {
    private static final C16960E1 zzc;
    private static volatile InterfaceC17108Z3<C16960E1> zzd;
    private int zze;
    private long zzi;
    private long zzm;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.E1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C16960E1, a> implements InterfaceC17080V3 {
        public a() {
            super(C16960E1.zzc);
        }
    }

    static {
        C16960E1 c16960e1 = new C16960E1();
        zzc = c16960e1;
        AbstractC17254t3.m21718n(C16960E1.class, c16960e1);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m20763A(C16960E1 c16960e1, String str) {
        c16960e1.zze |= 2;
        c16960e1.zzg = str;
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m20764B(C16960E1 c16960e1) {
        c16960e1.zze &= -2;
        c16960e1.zzf = zzc.zzf;
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m20765C(C16960E1 c16960e1, String str) {
        c16960e1.zze |= 1;
        c16960e1.zzf = str;
    }

    /* JADX INFO: renamed from: D */
    public static a m20766D() {
        return zzc.m21719o();
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m20768F(C16960E1 c16960e1) {
        c16960e1.zze &= -65;
        c16960e1.zzl = zzc.zzl;
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ void m20769G(C16960E1 c16960e1, String str) {
        c16960e1.zze |= 64;
        c16960e1.zzl = str;
    }

    /* JADX INFO: renamed from: H */
    public static C16960E1 m20770H() {
        return zzc;
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m20771I(C16960E1 c16960e1) {
        c16960e1.zze &= -33;
        c16960e1.zzk = zzc.zzk;
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ void m20772J(C16960E1 c16960e1, String str) {
        c16960e1.zze |= 32;
        c16960e1.zzk = str;
    }

    /* JADX INFO: renamed from: L */
    public static /* synthetic */ void m20773L(C16960E1 c16960e1) {
        c16960e1.zze &= -17;
        c16960e1.zzj = zzc.zzj;
    }

    /* JADX INFO: renamed from: M */
    public static /* synthetic */ void m20774M(C16960E1 c16960e1, String str) {
        c16960e1.zze |= 16;
        c16960e1.zzj = str;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m20775u(C16960E1 c16960e1) {
        c16960e1.zze &= -5;
        c16960e1.zzh = zzc.zzh;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m20776v(C16960E1 c16960e1, long j10) {
        c16960e1.zze |= 8;
        c16960e1.zzi = j10;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m20777w(C16960E1 c16960e1, String str) {
        c16960e1.zze |= 4;
        c16960e1.zzh = str;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m20778y(C16960E1 c16960e1) {
        c16960e1.zze &= -3;
        c16960e1.zzg = zzc.zzg;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m20779z(C16960E1 c16960e1, long j10) {
        c16960e1.zze |= 128;
        c16960e1.zzm = j10;
    }

    /* JADX INFO: renamed from: K */
    public final String m20780K() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: N */
    public final String m20781N() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: O */
    public final String m20782O() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: P */
    public final String m20783P() {
        return this.zzl;
    }

    /* JADX INFO: renamed from: Q */
    public final String m20784Q() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: R */
    public final String m20785R() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m20786S() {
        return (this.zze & 4) != 0;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m20787T() {
        return (this.zze & 2) != 0;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m20788U() {
        return (this.zze & 1) != 0;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m20789V() {
        return (this.zze & 8) != 0;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m20790W() {
        return (this.zze & 128) != 0;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m20791X() {
        return (this.zze & 64) != 0;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m20792Y() {
        return (this.zze & 32) != 0;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m20793Z() {
        return (this.zze & 16) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16953D1.f54864a[i10 - 1]) {
            case 1:
                return new C16960E1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C16960E1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C16960E1.class) {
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
    public final long m20795t() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: x */
    public final long m20796x() {
        return this.zzm;
    }
}
