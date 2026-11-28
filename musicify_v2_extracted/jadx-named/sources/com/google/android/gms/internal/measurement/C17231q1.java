package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17231q1 extends AbstractC17254t3<C17231q1, b> implements InterfaceC17080V3 {
    private static final C17231q1 zzc;
    private static volatile InterfaceC17108Z3<C17231q1> zzd;
    private int zze;
    private InterfaceC16948C3<a> zzf;
    private InterfaceC16948C3<c> zzg;
    private InterfaceC16948C3<f> zzh;
    private boolean zzi;
    private InterfaceC16948C3<a> zzj;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3<a, C26199a> implements InterfaceC17080V3 {
        private static final a zzc;
        private static volatile InterfaceC17108Z3<a> zzd;
        private int zze;
        private int zzf;
        private int zzg;

        /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26199a extends AbstractC17254t3.b<a, C26199a> implements InterfaceC17080V3 {
        }

        static {
            a aVar = new a();
            zzc = aVar;
            AbstractC17254t3.m21718n(a.class, aVar);
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
        /* JADX INFO: renamed from: l */
        public final Object mo20794l(int i10) {
            InterfaceC17108Z3 aVar;
            switch (C16932A1.f54827a[i10 - 1]) {
                case 1:
                    return new a();
                case 2:
                    return new C26199a(zzc);
                case 3:
                    return new C17148e4(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", C16946C1.f54851a, "zzg", C16939B1.f54829a});
                case 4:
                    return zzc;
                case 5:
                    InterfaceC17108Z3<a> interfaceC17108Z3 = zzd;
                    if (interfaceC17108Z3 != null) {
                        return interfaceC17108Z3;
                    }
                    synchronized (a.class) {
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
        public final d m21637t() {
            d dVar;
            int i10 = this.zzg;
            if (i10 == 0) {
                dVar = d.CONSENT_STATUS_UNSPECIFIED;
            } else if (i10 != 1) {
                dVar = i10 != 2 ? null : d.DENIED;
            } else {
                dVar = d.GRANTED;
            }
            return dVar == null ? d.CONSENT_STATUS_UNSPECIFIED : dVar;
        }

        /* JADX INFO: renamed from: u */
        public final e m21638u() {
            e eVarM21641a = e.m21641a(this.zzf);
            return eVarM21641a == null ? e.CONSENT_TYPE_UNSPECIFIED : eVarM21641a;
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17254t3.b<C17231q1, b> implements InterfaceC17080V3 {
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC17254t3<c, a> implements InterfaceC17080V3 {
        private static final c zzc;
        private static volatile InterfaceC17108Z3<c> zzd;
        private int zze;
        private int zzf;
        private int zzg;

        /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC17254t3.b<c, a> implements InterfaceC17080V3 {
        }

        static {
            c cVar = new c();
            zzc = cVar;
            AbstractC17254t3.m21718n(c.class, cVar);
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
        /* JADX INFO: renamed from: l */
        public final Object mo20794l(int i10) {
            InterfaceC17108Z3 aVar;
            switch (C16932A1.f54827a[i10 - 1]) {
                case 1:
                    return new c();
                case 2:
                    return new a(zzc);
                case 3:
                    C16946C1 c16946c1 = C16946C1.f54851a;
                    return new C17148e4(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", c16946c1, "zzg", c16946c1});
                case 4:
                    return zzc;
                case 5:
                    InterfaceC17108Z3<c> interfaceC17108Z3 = zzd;
                    if (interfaceC17108Z3 != null) {
                        return interfaceC17108Z3;
                    }
                    synchronized (c.class) {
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
        public final e m21639t() {
            e eVarM21641a = e.m21641a(this.zzg);
            return eVarM21641a == null ? e.CONSENT_TYPE_UNSPECIFIED : eVarM21641a;
        }

        /* JADX INFO: renamed from: u */
        public final e m21640u() {
            e eVarM21641a = e.m21641a(this.zzf);
            return eVarM21641a == null ? e.CONSENT_TYPE_UNSPECIFIED : eVarM21641a;
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$d */
    /* JADX INFO: compiled from: MusicApp */
    public enum d implements InterfaceC17289y3 {
        CONSENT_STATUS_UNSPECIFIED(0),
        GRANTED(1),
        DENIED(2);

        private final int zze;

        d(int i10) {
            this.zze = i10;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + d.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$e */
    /* JADX INFO: compiled from: MusicApp */
    public enum e implements InterfaceC17289y3 {
        CONSENT_TYPE_UNSPECIFIED(0),
        AD_STORAGE(1),
        ANALYTICS_STORAGE(2),
        AD_USER_DATA(3),
        AD_PERSONALIZATION(4);

        private final int zzg;

        e(int i10) {
            this.zzg = i10;
        }

        /* JADX INFO: renamed from: a */
        public static e m21641a(int i10) {
            if (i10 == 0) {
                return CONSENT_TYPE_UNSPECIFIED;
            }
            if (i10 == 1) {
                return AD_STORAGE;
            }
            if (i10 == 2) {
                return ANALYTICS_STORAGE;
            }
            if (i10 == 3) {
                return AD_USER_DATA;
            }
            if (i10 != 4) {
                return null;
            }
            return AD_PERSONALIZATION;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + e.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC17254t3<f, a> implements InterfaceC17080V3 {
        private static final f zzc;
        private static volatile InterfaceC17108Z3<f> zzd;
        private int zze;
        private String zzf = "";
        private String zzg = "";

        /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC17254t3.b<f, a> implements InterfaceC17080V3 {
        }

        static {
            f fVar = new f();
            zzc = fVar;
            AbstractC17254t3.m21718n(f.class, fVar);
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
        /* JADX INFO: renamed from: l */
        public final Object mo20794l(int i10) {
            InterfaceC17108Z3 aVar;
            switch (C16932A1.f54827a[i10 - 1]) {
                case 1:
                    return new f();
                case 2:
                    return new a(zzc);
                case 3:
                    return new C17148e4(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
                case 4:
                    return zzc;
                case 5:
                    InterfaceC17108Z3<f> interfaceC17108Z3 = zzd;
                    if (interfaceC17108Z3 != null) {
                        return interfaceC17108Z3;
                    }
                    synchronized (f.class) {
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
        public final String m21642t() {
            return this.zzf;
        }
    }

    static {
        C17231q1 c17231q1 = new C17231q1();
        zzc = c17231q1;
        AbstractC17254t3.m21718n(C17231q1.class, c17231q1);
    }

    public C17231q1() {
        C17132c4<Object> c17132c4 = C17132c4.f55146e;
        this.zzf = c17132c4;
        this.zzg = c17132c4;
        this.zzh = c17132c4;
        this.zzj = c17132c4;
    }

    /* JADX INFO: renamed from: t */
    public static C17231q1 m21630t() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16932A1.f54827a[i10 - 1]) {
            case 1:
                return new C17231q1();
            case 2:
                return new b(zzc);
            case 3:
                return new C17148e4(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zze", "zzf", a.class, "zzg", c.class, "zzh", f.class, "zzi", "zzj", a.class});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17231q1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17231q1.class) {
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

    /* JADX INFO: renamed from: u */
    public final InterfaceC16948C3 m21631u() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: v */
    public final List<a> m21632v() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: w */
    public final List<c> m21633w() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: x */
    public final List<a> m21634x() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m21635y() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m21636z() {
        return (this.zze & 1) != 0;
    }
}
