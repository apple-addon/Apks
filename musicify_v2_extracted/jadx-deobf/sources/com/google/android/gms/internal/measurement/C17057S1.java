package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.S1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17057S1 extends AbstractC17254t3<C17057S1, a> implements InterfaceC17080V3 {
    private static final C17057S1 zzc;
    private static volatile InterfaceC17108Z3<C17057S1> zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.S1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17057S1, a> implements InterfaceC17080V3 {
        public a() {
            super(C17057S1.zzc);
        }

        /* JADX INFO: renamed from: m */
        public final void m21278m(b bVar) {
            m21727k();
            C17057S1.m21272u((C17057S1) this.f55330b, bVar);
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.S1$b */
    /* JADX INFO: compiled from: MusicApp */
    public enum b implements InterfaceC17289y3 {
        CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN(0),
        CLIENT_UPLOAD_ELIGIBLE(1),
        MEASUREMENT_SERVICE_NOT_ENABLED(2),
        ANDROID_TOO_OLD(3),
        NON_PLAY_MODE(4),
        SDK_TOO_OLD(5),
        MISSING_JOB_SCHEDULER(6),
        NOT_ENABLED_IN_MANIFEST(7),
        CLIENT_FLAG_OFF(8),
        SERVICE_FLAG_OFF(20),
        PINNED_TO_SERVICE_UPLOAD(21),
        MISSING_SGTM_SERVER_URL(22);

        private final int zzn;

        b(int i10) {
            this.zzn = i10;
        }

        /* JADX INFO: renamed from: e */
        public static b m21279e(int i10) {
            switch (i10) {
                case 0:
                    return CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN;
                case 1:
                    return CLIENT_UPLOAD_ELIGIBLE;
                case 2:
                    return MEASUREMENT_SERVICE_NOT_ENABLED;
                case 3:
                    return ANDROID_TOO_OLD;
                case 4:
                    return NON_PLAY_MODE;
                case 5:
                    return SDK_TOO_OLD;
                case 6:
                    return MISSING_JOB_SCHEDULER;
                case 7:
                    return NOT_ENABLED_IN_MANIFEST;
                case 8:
                    return CLIENT_FLAG_OFF;
                default:
                    switch (i10) {
                        case 20:
                            return SERVICE_FLAG_OFF;
                        case 21:
                            return PINNED_TO_SERVICE_UPLOAD;
                        case 22:
                            return MISSING_SGTM_SERVER_URL;
                        default:
                            return null;
                    }
            }
        }

        /* JADX INFO: renamed from: a */
        public final int m21280a() {
            return this.zzn;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + b.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzn + " name=" + name() + '>';
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.S1$c */
    /* JADX INFO: compiled from: MusicApp */
    public enum c implements InterfaceC17289y3 {
        SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN(0),
        SERVICE_UPLOAD_ELIGIBLE(1),
        NOT_IN_ROLLOUT(2),
        MISSING_SGTM_SETTINGS(3),
        MISSING_SGTM_PROXY_INFO(4),
        NON_PLAY_MISSING_SGTM_SERVER_URL(5);

        private final int zzh;

        c(int i10) {
            this.zzh = i10;
        }

        /* JADX INFO: renamed from: e */
        public static c m21281e(int i10) {
            if (i10 == 0) {
                return SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN;
            }
            if (i10 == 1) {
                return SERVICE_UPLOAD_ELIGIBLE;
            }
            if (i10 == 2) {
                return NOT_IN_ROLLOUT;
            }
            if (i10 == 3) {
                return MISSING_SGTM_SETTINGS;
            }
            if (i10 == 4) {
                return MISSING_SGTM_PROXY_INFO;
            }
            if (i10 != 5) {
                return null;
            }
            return NON_PLAY_MISSING_SGTM_SERVER_URL;
        }

        /* JADX INFO: renamed from: a */
        public final int m21282a() {
            return this.zzh;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + c.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzh + " name=" + name() + '>';
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.S1$d */
    /* JADX INFO: compiled from: MusicApp */
    public enum d implements InterfaceC17289y3 {
        UPLOAD_TYPE_UNKNOWN(0),
        GA_UPLOAD(1),
        SDK_CLIENT_UPLOAD(2),
        PACKAGE_SERVICE_UPLOAD(3),
        SDK_SERVICE_UPLOAD(4);

        private final int zzg;

        d(int i10) {
            this.zzg = i10;
        }

        /* JADX INFO: renamed from: e */
        public static d m21283e(int i10) {
            if (i10 == 0) {
                return UPLOAD_TYPE_UNKNOWN;
            }
            if (i10 == 1) {
                return GA_UPLOAD;
            }
            if (i10 == 2) {
                return SDK_CLIENT_UPLOAD;
            }
            if (i10 == 3) {
                return PACKAGE_SERVICE_UPLOAD;
            }
            if (i10 != 4) {
                return null;
            }
            return SDK_SERVICE_UPLOAD;
        }

        /* JADX INFO: renamed from: a */
        public final int m21284a() {
            return this.zzg;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + d.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
        }
    }

    static {
        C17057S1 c17057s1 = new C17057S1();
        zzc = c17057s1;
        AbstractC17254t3.m21718n(C17057S1.class, c17057s1);
    }

    /* JADX INFO: renamed from: B */
    public static C17057S1 m21270B() {
        return zzc;
    }

    /* JADX INFO: renamed from: t */
    public static a m21271t() {
        return zzc.m21719o();
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m21272u(C17057S1 c17057s1, b bVar) {
        c17057s1.zzg = bVar.m21280a();
        c17057s1.zze |= 2;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m21273v(C17057S1 c17057s1, c cVar) {
        c17057s1.zzh = cVar.m21282a();
        c17057s1.zze |= 4;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m21274w(C17057S1 c17057s1, d dVar) {
        c17057s1.zzf = dVar.m21284a();
        c17057s1.zze |= 1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16953D1.f54864a[i10 - 1]) {
            case 1:
                return new C17057S1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zze", "zzf", C17114a2.f55125a, "zzg", C17099Y1.f55105a, "zzh", C17106Z1.f55111a});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17057S1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17057S1.class) {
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

    /* JADX INFO: renamed from: x */
    public final b m21275x() {
        b bVarM21279e = b.m21279e(this.zzg);
        return bVarM21279e == null ? b.CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN : bVarM21279e;
    }

    /* JADX INFO: renamed from: y */
    public final c m21276y() {
        c cVarM21281e = c.m21281e(this.zzh);
        return cVarM21281e == null ? c.SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN : cVarM21281e;
    }

    /* JADX INFO: renamed from: z */
    public final d m21277z() {
        d dVarM21283e = d.m21283e(this.zzf);
        return dVarM21283e == null ? d.UPLOAD_TYPE_UNKNOWN : dVarM21283e;
    }
}
