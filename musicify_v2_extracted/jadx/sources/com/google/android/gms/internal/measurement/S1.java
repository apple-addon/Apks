package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S1 extends AbstractC4695t3<S1, a> implements V3 {
    private static final S1 zzc;
    private static volatile Z3<S1> zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<S1, a> implements V3 {
        public a() {
            super(S1.zzc);
        }

        public final void m(b bVar) {
            k();
            S1.u((S1) this.f53885b, bVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum b implements InterfaceC4730y3 {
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

        public static b e(int i10) {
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

        public final int a() {
            return this.zzn;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + b.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzn + " name=" + name() + '>';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum c implements InterfaceC4730y3 {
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

        public static c e(int i10) {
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

        public final int a() {
            return this.zzh;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + c.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzh + " name=" + name() + '>';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum d implements InterfaceC4730y3 {
        UPLOAD_TYPE_UNKNOWN(0),
        GA_UPLOAD(1),
        SDK_CLIENT_UPLOAD(2),
        PACKAGE_SERVICE_UPLOAD(3),
        SDK_SERVICE_UPLOAD(4);

        private final int zzg;

        d(int i10) {
            this.zzg = i10;
        }

        public static d e(int i10) {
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

        public final int a() {
            return this.zzg;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + d.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
        }
    }

    static {
        S1 s10 = new S1();
        zzc = s10;
        AbstractC4695t3.n(S1.class, s10);
    }

    public static S1 B() {
        return zzc;
    }

    public static a t() {
        return zzc.o();
    }

    public static /* synthetic */ void u(S1 s10, b bVar) {
        s10.zzg = bVar.a();
        s10.zze |= 2;
    }

    public static /* synthetic */ void v(S1 s10, c cVar) {
        s10.zzh = cVar.a();
        s10.zze |= 4;
    }

    public static /* synthetic */ void w(S1 s10, d dVar) {
        s10.zzf = dVar.a();
        s10.zze |= 1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (D1.f53423a[i10 - 1]) {
            case 1:
                return new S1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zze", "zzf", C4562a2.f53681a, "zzg", Y1.f53661a, "zzh", Z1.f53667a});
            case 4:
                return zzc;
            case 5:
                Z3<S1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (S1.class) {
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

    public final b x() {
        b bVarE = b.e(this.zzg);
        return bVarE == null ? b.CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN : bVarE;
    }

    public final c y() {
        c cVarE = c.e(this.zzh);
        return cVarE == null ? c.SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN : cVarE;
    }

    public final d z() {
        d dVarE = d.e(this.zzf);
        return dVarE == null ? d.UPLOAD_TYPE_UNKNOWN : dVarE;
    }
}
