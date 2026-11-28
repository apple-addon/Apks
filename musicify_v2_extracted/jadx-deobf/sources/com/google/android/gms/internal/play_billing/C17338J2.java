package com.google.android.gms.internal.play_billing;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.J2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17338J2 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17338J2 zzb;
    private int zzd;
    private int zzf;
    private C17306B2 zzi;
    private boolean zzj;
    private boolean zzk;
    private C17421d3 zzl;
    private String zze = "";
    private InterfaceC17498t1 zzg = C17484q1.f55604e;
    private InterfaceC17502u1 zzh = C17368R1.f55469e;

    static {
        C17338J2 c17338j2 = new C17338J2();
        zzb = c17338j2;
        AbstractC17479p1.m22127e(C17338J2.class, c17338j2);
    }

    /* JADX INFO: renamed from: t */
    public static C17330H2 m21827t() {
        return (C17330H2) zzb.m22135j();
    }

    /* JADX INFO: renamed from: u */
    public static void m21828u(C17338J2 c17338j2, EnumC17322F2 enumC17322F2) {
        enumC17322F2.getClass();
        List list = c17338j2.zzg;
        if (!((AbstractC17344L0) list).f55418a) {
            int size = list.size();
            c17338j2.zzg = ((C17484q1) list).mo21819p(size + size);
        }
        ((C17484q1) c17338j2.zzg).m22141f(enumC17322F2.mo21775a());
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m21829v(C17338J2 c17338j2, C17306B2 c17306b2) {
        c17338j2.zzi = c17306b2;
        c17338j2.zzd |= 4;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m21830w(C17338J2 c17338j2) {
        c17338j2.zzd |= 1;
        c17338j2.zze = "ProxyBillingBroadcastReceiver";
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m21831x(C17338J2 c17338j2, C17421d3 c17421d3) {
        c17338j2.zzl = c17421d3;
        c17338j2.zzd |= 32;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m21832y(C17338J2 c17338j2, int i10) {
        c17338j2.zzf = i10 - 1;
        c17338j2.zzd |= 2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004\bဉ\u0005", new Object[]{"zzd", "zze", "zzf", C17334I2.f55410a, "zzg", C17318E2.f55392a, "zzh", C17401Z2.class, "zzi", "zzj", "zzk", "zzl"});
        }
        if (i11 == 3) {
            return new C17338J2();
        }
        if (i11 == 4) {
            return new C17330H2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
