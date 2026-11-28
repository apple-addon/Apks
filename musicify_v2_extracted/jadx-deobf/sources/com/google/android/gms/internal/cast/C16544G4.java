package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.G4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16544G4 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16544G4 zzg;
    private int zzb;
    private InterfaceC16618P6 zzd;
    private InterfaceC16618P6 zze;
    private C16731d5 zzf;

    static {
        C16544G4 c16544g4 = new C16544G4();
        zzg = c16544g4;
        AbstractC16578K6.m20415j(C16544G4.class, c16544g4);
    }

    public C16544G4() {
        C16841p7 c16841p7 = C16841p7.f54684e;
        this.zzd = c16841p7;
        this.zze = c16841p7;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzb", "zzd", C16875t5.class, "zze", C16535F3.class, "zzf"});
        }
        if (i11 == 3) {
            return new C16544G4();
        }
        if (i11 == 4) {
            return new C16536F4(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
