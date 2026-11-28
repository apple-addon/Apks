package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4673q1 extends AbstractC4695t3<C4673q1, b> implements V3 {
    private static final C4673q1 zzc;
    private static volatile Z3<C4673q1> zzd;
    private int zze;
    private C3<a> zzf;
    private C3<c> zzg;
    private C3<f> zzh;
    private boolean zzi;
    private C3<a> zzj;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3<a, C0630a> implements V3 {
        private static final a zzc;
        private static volatile Z3<a> zzd;
        private int zze;
        private int zzf;
        private int zzg;

        /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0630a extends AbstractC4695t3.b<a, C0630a> implements V3 {
        }

        static {
            a aVar = new a();
            zzc = aVar;
            AbstractC4695t3.n(a.class, aVar);
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
        public final Object l(int i10) {
            Z3 aVar;
            switch (A1.f53386a[i10 - 1]) {
                case 1:
                    return new a();
                case 2:
                    return new C0630a(zzc);
                case 3:
                    return new C4592e4(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", C1.f53410a, "zzg", B1.f53388a});
                case 4:
                    return zzc;
                case 5:
                    Z3<a> z10 = zzd;
                    if (z10 != null) {
                        return z10;
                    }
                    synchronized (a.class) {
                        try {
                            aVar = zzd;
                            if (aVar == null) {
                                aVar = new AbstractC4695t3.a(5);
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

        public final d t() {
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

        public final e u() {
            e eVarA = e.a(this.zzf);
            return eVarA == null ? e.CONSENT_TYPE_UNSPECIFIED : eVarA;
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4695t3.b<C4673q1, b> implements V3 {
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC4695t3<c, a> implements V3 {
        private static final c zzc;
        private static volatile Z3<c> zzd;
        private int zze;
        private int zzf;
        private int zzg;

        /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC4695t3.b<c, a> implements V3 {
        }

        static {
            c cVar = new c();
            zzc = cVar;
            AbstractC4695t3.n(c.class, cVar);
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
        public final Object l(int i10) {
            Z3 aVar;
            switch (A1.f53386a[i10 - 1]) {
                case 1:
                    return new c();
                case 2:
                    return new a(zzc);
                case 3:
                    C1 c10 = C1.f53410a;
                    return new C4592e4(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", c10, "zzg", c10});
                case 4:
                    return zzc;
                case 5:
                    Z3<c> z10 = zzd;
                    if (z10 != null) {
                        return z10;
                    }
                    synchronized (c.class) {
                        try {
                            aVar = zzd;
                            if (aVar == null) {
                                aVar = new AbstractC4695t3.a(5);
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

        public final e t() {
            e eVarA = e.a(this.zzg);
            return eVarA == null ? e.CONSENT_TYPE_UNSPECIFIED : eVarA;
        }

        public final e u() {
            e eVarA = e.a(this.zzf);
            return eVarA == null ? e.CONSENT_TYPE_UNSPECIFIED : eVarA;
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$d */
    /* JADX INFO: compiled from: MusicApp */
    public enum d implements InterfaceC4730y3 {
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
    public enum e implements InterfaceC4730y3 {
        CONSENT_TYPE_UNSPECIFIED(0),
        AD_STORAGE(1),
        ANALYTICS_STORAGE(2),
        AD_USER_DATA(3),
        AD_PERSONALIZATION(4);

        private final int zzg;

        e(int i10) {
            this.zzg = i10;
        }

        public static e a(int i10) {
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
    public static final class f extends AbstractC4695t3<f, a> implements V3 {
        private static final f zzc;
        private static volatile Z3<f> zzd;
        private int zze;
        private String zzf = "";
        private String zzg = "";

        /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC4695t3.b<f, a> implements V3 {
        }

        static {
            f fVar = new f();
            zzc = fVar;
            AbstractC4695t3.n(f.class, fVar);
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
        public final Object l(int i10) {
            Z3 aVar;
            switch (A1.f53386a[i10 - 1]) {
                case 1:
                    return new f();
                case 2:
                    return new a(zzc);
                case 3:
                    return new C4592e4(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
                case 4:
                    return zzc;
                case 5:
                    Z3<f> z10 = zzd;
                    if (z10 != null) {
                        return z10;
                    }
                    synchronized (f.class) {
                        try {
                            aVar = zzd;
                            if (aVar == null) {
                                aVar = new AbstractC4695t3.a(5);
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

        public final String t() {
            return this.zzf;
        }
    }

    static {
        C4673q1 c4673q1 = new C4673q1();
        zzc = c4673q1;
        AbstractC4695t3.n(C4673q1.class, c4673q1);
    }

    public C4673q1() {
        C4578c4<Object> c4578c4 = C4578c4.f53702e;
        this.zzf = c4578c4;
        this.zzg = c4578c4;
        this.zzh = c4578c4;
        this.zzj = c4578c4;
    }

    public static C4673q1 t() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (A1.f53386a[i10 - 1]) {
            case 1:
                return new C4673q1();
            case 2:
                return new b(zzc);
            case 3:
                return new C4592e4(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zze", "zzf", a.class, "zzg", c.class, "zzh", f.class, "zzi", "zzj", a.class});
            case 4:
                return zzc;
            case 5:
                Z3<C4673q1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (C4673q1.class) {
                    try {
                        aVar = zzd;
                        if (aVar == null) {
                            aVar = new AbstractC4695t3.a(5);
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

    public final C3 u() {
        return this.zzh;
    }

    public final List<a> v() {
        return this.zzf;
    }

    public final List<c> w() {
        return this.zzg;
    }

    public final List<a> x() {
        return this.zzj;
    }

    public final boolean y() {
        return this.zzi;
    }

    public final boolean z() {
        return (this.zze & 1) != 0;
    }
}
