package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.I1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16988I1 extends AbstractC17254t3<C16988I1, a> implements InterfaceC17080V3 {
    private static final C16988I1 zzc;
    private static volatile InterfaceC17108Z3<C16988I1> zzd;
    private int zze;
    private int zzf;
    private long zzg;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.I1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C16988I1, a> implements InterfaceC17080V3 {
        public a() {
            super(C16988I1.zzc);
        }
    }

    static {
        C16988I1 c16988i1 = new C16988I1();
        zzc = c16988i1;
        AbstractC17254t3.m21718n(C16988I1.class, c16988i1);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m20840u(C16988I1 c16988i1, int i10) {
        c16988i1.zze |= 1;
        c16988i1.zzf = i10;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m20841v(C16988I1 c16988i1, long j10) {
        c16988i1.zze |= 2;
        c16988i1.zzg = j10;
    }

    /* JADX INFO: renamed from: x */
    public static a m20842x() {
        return zzc.m21719o();
    }

    /* JADX INFO: renamed from: A */
    public final boolean m20844A() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16953D1.f54864a[i10 - 1]) {
            case 1:
                return new C16988I1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C16988I1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C16988I1.class) {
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
    public final int m20845t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: w */
    public final long m20846w() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m20847z() {
        return (this.zze & 2) != 0;
    }
}
