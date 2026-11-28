package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17287y1 extends AbstractC17254t3<C17287y1, a> implements InterfaceC17080V3 {
    private static final C17287y1 zzc;
    private static volatile InterfaceC17108Z3<C17287y1> zzd;
    private int zze;
    private int zzi;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzj = "";

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17287y1, a> implements InterfaceC17080V3 {
    }

    static {
        C17287y1 c17287y1 = new C17287y1();
        zzc = c17287y1;
        AbstractC17254t3.m21718n(C17287y1.class, c17287y1);
    }

    /* JADX INFO: renamed from: u */
    public static C17287y1 m21750u() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16932A1.f54827a[i10 - 1]) {
            case 1:
                return new C17287y1();
            case 2:
                return new a(zzc);
            case 3:
                return new C17148e4(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17287y1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17287y1.class) {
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
    public final int m21751t() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: v */
    public final String m21752v() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: w */
    public final String m21753w() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: x */
    public final String m21754x() {
        return this.zzf;
    }
}
