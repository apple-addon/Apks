package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.P1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17037P1 extends AbstractC17254t3<C17037P1, a> implements InterfaceC17080V3 {
    private static final C17037P1 zzc;
    private static volatile InterfaceC17108Z3<C17037P1> zzd;
    private int zze;
    private int zzf = 1;
    private InterfaceC16948C3<C17002K1> zzg = C17132c4.f55146e;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.P1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17037P1, a> implements InterfaceC17080V3 {
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.P1$b */
    /* JADX INFO: compiled from: MusicApp */
    public enum b implements InterfaceC17289y3 {
        RADS(1),
        PROVISIONING(2);

        private final int zzd;

        b(int i10) {
            this.zzd = i10;
        }

        /* JADX INFO: renamed from: a */
        public static b m21222a(int i10) {
            if (i10 == 1) {
                return RADS;
            }
            if (i10 != 2) {
                return null;
            }
            return PROVISIONING;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + b.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
        }
    }

    static {
        C17037P1 c17037p1 = new C17037P1();
        zzc = c17037p1;
        AbstractC17254t3.m21718n(C17037P1.class, c17037p1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16953D1.f54864a[i10 - 1]) {
            case 1:
                return new C17037P1();
            case 2:
                return new a(zzc);
            case 3:
                return new C17148e4(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zze", "zzf", C17092X1.f55095a, "zzg", C17002K1.class});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17037P1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17037P1.class) {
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
}
