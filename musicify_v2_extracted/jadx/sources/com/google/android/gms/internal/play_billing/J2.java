package com.google.android.gms.internal.play_billing;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J2 extends AbstractC4802p1 implements M1 {
    private static final J2 zzb;
    private int zzd;
    private int zzf;
    private B2 zzi;
    private boolean zzj;
    private boolean zzk;
    private d3 zzl;
    private String zze = "";
    private InterfaceC4817t1 zzg = C4806q1.f54159e;
    private InterfaceC4821u1 zzh = R1.f54024e;

    static {
        J2 j10 = new J2();
        zzb = j10;
        AbstractC4802p1.e(J2.class, j10);
    }

    public static H2 t() {
        return (H2) zzb.j();
    }

    public static void u(J2 j10, F2 f10) {
        f10.getClass();
        List list = j10.zzg;
        if (!((L0) list).f53973a) {
            int size = list.size();
            j10.zzg = ((C4806q1) list).p(size + size);
        }
        ((C4806q1) j10.zzg).f(f10.a());
    }

    public static /* synthetic */ void v(J2 j10, B2 b10) {
        j10.zzi = b10;
        j10.zzd |= 4;
    }

    public static /* synthetic */ void w(J2 j10) {
        j10.zzd |= 1;
        j10.zze = "ProxyBillingBroadcastReceiver";
    }

    public static /* synthetic */ void x(J2 j10, d3 d3Var) {
        j10.zzl = d3Var;
        j10.zzd |= 32;
    }

    public static /* synthetic */ void y(J2 j10, int i10) {
        j10.zzf = i10 - 1;
        j10.zzd |= 2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004\bဉ\u0005", new Object[]{"zzd", "zze", "zzf", I2.f53965a, "zzg", E2.f53947a, "zzh", Z2.class, "zzi", "zzj", "zzk", "zzl"});
        }
        if (i11 == 3) {
            return new J2();
        }
        if (i11 == 4) {
            return new H2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
