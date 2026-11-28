package com.google.android.gms.internal.cast;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.s3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16864s3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16864s3 zzm;
    private int zzb;
    private C16551H3 zzd;
    private long zze;
    private int zzf;
    private InterfaceC16618P6 zzg;
    private InterfaceC16618P6 zzh;
    private InterfaceC16618P6 zzi;
    private InterfaceC16618P6 zzj;
    private InterfaceC16618P6 zzk;
    private int zzl;

    static {
        C16864s3 c16864s3 = new C16864s3();
        zzm = c16864s3;
        AbstractC16578K6.m20415j(C16864s3.class, c16864s3);
    }

    public C16864s3() {
        C16841p7 c16841p7 = C16841p7.f54684e;
        this.zzg = c16841p7;
        this.zzh = c16841p7;
        this.zzi = c16841p7;
        this.zzj = c16841p7;
        this.zzk = c16841p7;
    }

    /* JADX INFO: renamed from: p */
    public static C16855r3 m20650p() {
        return (C16855r3) zzm.m20420f();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzm, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0005\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b\b\u001b\tင\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", C16526E2.f54327a, "zzg", C16846q3.class, "zzh", C16810m3.class, "zzi", C16909x3.class, "zzj", C16891v3.class, "zzk", C16828o3.class, "zzl"});
        }
        if (i11 == 3) {
            return new C16864s3();
        }
        if (i11 == 4) {
            return new C16855r3(zzm);
        }
        if (i11 == 5) {
            return zzm;
        }
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m20651q(C16551H3 c16551h3) {
        this.zzd = c16551h3;
        this.zzb |= 1;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m20652r(long j10) {
        this.zzb |= 2;
        this.zze = j10;
    }

    /* JADX INFO: renamed from: s */
    public final void m20653s(ArrayList arrayList) {
        InterfaceC16618P6 interfaceC16618P6 = this.zzg;
        if (!interfaceC16618P6.mo20451a()) {
            int size = interfaceC16618P6.size();
            this.zzg = interfaceC16618P6.mo20384m(size + size);
        }
        AbstractC16786j6.m20574e(arrayList, this.zzg);
    }

    /* JADX INFO: renamed from: t */
    public final void m20654t(ArrayList arrayList) {
        InterfaceC16618P6 interfaceC16618P6 = this.zzh;
        if (!interfaceC16618P6.mo20451a()) {
            int size = interfaceC16618P6.size();
            this.zzh = interfaceC16618P6.mo20384m(size + size);
        }
        AbstractC16786j6.m20574e(arrayList, this.zzh);
    }

    /* JADX INFO: renamed from: u */
    public final void m20655u(ArrayList arrayList) {
        InterfaceC16618P6 interfaceC16618P6 = this.zzi;
        if (!interfaceC16618P6.mo20451a()) {
            int size = interfaceC16618P6.size();
            this.zzi = interfaceC16618P6.mo20384m(size + size);
        }
        AbstractC16786j6.m20574e(arrayList, this.zzi);
    }

    /* JADX INFO: renamed from: v */
    public final void m20656v(ArrayList arrayList) {
        InterfaceC16618P6 interfaceC16618P6 = this.zzj;
        if (!interfaceC16618P6.mo20451a()) {
            int size = interfaceC16618P6.size();
            this.zzj = interfaceC16618P6.mo20384m(size + size);
        }
        AbstractC16786j6.m20574e(arrayList, this.zzj);
    }

    /* JADX INFO: renamed from: w */
    public final void m20657w(ArrayList arrayList) {
        InterfaceC16618P6 interfaceC16618P6 = this.zzk;
        if (!interfaceC16618P6.mo20451a()) {
            int size = interfaceC16618P6.size();
            this.zzk = interfaceC16618P6.mo20384m(size + size);
        }
        AbstractC16786j6.m20574e(arrayList, this.zzk);
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ void m20658x(int i10) {
        this.zzb |= 8;
        this.zzl = i10;
    }
}
