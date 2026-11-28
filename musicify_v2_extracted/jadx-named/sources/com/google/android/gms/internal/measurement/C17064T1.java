package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.T1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17064T1 extends AbstractC17254t3<C17064T1, a> implements InterfaceC17080V3 {
    private static final C17064T1 zzc;
    private static volatile InterfaceC17108Z3<C17064T1> zzd;
    private int zze;
    private long zzf;
    private String zzg = "";
    private String zzh = "";
    private long zzi;
    private float zzj;
    private double zzk;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.T1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17064T1, a> implements InterfaceC17080V3 {
        public a() {
            super(C17064T1.zzc);
        }
    }

    static {
        C17064T1 c17064t1 = new C17064T1();
        zzc = c17064t1;
        AbstractC17254t3.m21718n(C17064T1.class, c17064t1);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m21292A(C17064T1 c17064t1, long j10) {
        c17064t1.zze |= 1;
        c17064t1.zzf = j10;
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m21293B(C17064T1 c17064t1, String str) {
        str.getClass();
        c17064t1.zze |= 4;
        c17064t1.zzh = str;
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m21294D(C17064T1 c17064t1) {
        c17064t1.zze &= -5;
        c17064t1.zzh = zzc.zzh;
    }

    /* JADX INFO: renamed from: F */
    public static a m21295F() {
        return zzc.m21719o();
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m21297u(C17064T1 c17064t1, double d10) {
        c17064t1.zze |= 32;
        c17064t1.zzk = d10;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m21298v(C17064T1 c17064t1, long j10) {
        c17064t1.zze |= 8;
        c17064t1.zzi = j10;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m21299w(C17064T1 c17064t1, String str) {
        str.getClass();
        c17064t1.zze |= 2;
        c17064t1.zzg = str;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m21300x(C17064T1 c17064t1) {
        c17064t1.zze &= -33;
        c17064t1.zzk = 0.0d;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m21301z(C17064T1 c17064t1) {
        c17064t1.zze &= -9;
        c17064t1.zzi = 0L;
    }

    /* JADX INFO: renamed from: C */
    public final long m21302C() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: E */
    public final long m21303E() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: H */
    public final String m21304H() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: I */
    public final String m21305I() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m21306J() {
        return (this.zze & 32) != 0;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m21307K() {
        return (this.zze & 16) != 0;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m21308L() {
        return (this.zze & 8) != 0;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m21309M() {
        return (this.zze & 1) != 0;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m21310N() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16953D1.f54864a[i10 - 1]) {
            case 1:
                return new C17064T1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17064T1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17064T1.class) {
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
    public final double m21311t() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: y */
    public final float m21312y() {
        return this.zzj;
    }
}
