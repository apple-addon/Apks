package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4700u1 extends AbstractC4695t3<C4700u1, a> implements V3 {
    private static final C4700u1 zzc;
    private static volatile Z3<C4700u1> zzd;
    private C3<String> zze = C4578c4.f53702e;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<C4700u1, a> implements V3 {
    }

    static {
        C4700u1 c4700u1 = new C4700u1();
        zzc = c4700u1;
        AbstractC4695t3.n(C4700u1.class, c4700u1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (A1.f53386a[i10 - 1]) {
            case 1:
                return new C4700u1();
            case 2:
                return new a(zzc);
            case 3:
                return new C4592e4(zzc, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zze"});
            case 4:
                return zzc;
            case 5:
                Z3<C4700u1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (C4700u1.class) {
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
}
