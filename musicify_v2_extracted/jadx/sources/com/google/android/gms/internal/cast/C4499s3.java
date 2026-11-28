package com.google.android.gms.internal.cast;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4499s3 extends K6 implements j7 {
    private static final C4499s3 zzm;
    private int zzb;
    private H3 zzd;
    private long zze;
    private int zzf;
    private P6 zzg;
    private P6 zzh;
    private P6 zzi;
    private P6 zzj;
    private P6 zzk;
    private int zzl;

    static {
        C4499s3 c4499s3 = new C4499s3();
        zzm = c4499s3;
        K6.j(C4499s3.class, c4499s3);
    }

    public C4499s3() {
        p7 p7Var = p7.f53245e;
        this.zzg = p7Var;
        this.zzh = p7Var;
        this.zzi = p7Var;
        this.zzj = p7Var;
        this.zzk = p7Var;
    }

    public static C4491r3 p() {
        return (C4491r3) zzm.f();
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzm, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0005\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b\b\u001b\tင\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", E2.f52891a, "zzg", C4484q3.class, "zzh", C4452m3.class, "zzi", C4539x3.class, "zzj", C4523v3.class, "zzk", C4468o3.class, "zzl"});
        }
        if (i11 == 3) {
            return new C4499s3();
        }
        if (i11 == 4) {
            return new C4491r3(zzm);
        }
        if (i11 == 5) {
            return zzm;
        }
        throw null;
    }

    public final /* synthetic */ void q(H3 h3) {
        this.zzd = h3;
        this.zzb |= 1;
    }

    public final /* synthetic */ void r(long j10) {
        this.zzb |= 2;
        this.zze = j10;
    }

    public final void s(ArrayList arrayList) {
        P6 p8 = this.zzg;
        if (!p8.a()) {
            int size = p8.size();
            this.zzg = p8.m(size + size);
        }
        AbstractC4431j6.e(arrayList, this.zzg);
    }

    public final void t(ArrayList arrayList) {
        P6 p8 = this.zzh;
        if (!p8.a()) {
            int size = p8.size();
            this.zzh = p8.m(size + size);
        }
        AbstractC4431j6.e(arrayList, this.zzh);
    }

    public final void u(ArrayList arrayList) {
        P6 p8 = this.zzi;
        if (!p8.a()) {
            int size = p8.size();
            this.zzi = p8.m(size + size);
        }
        AbstractC4431j6.e(arrayList, this.zzi);
    }

    public final void v(ArrayList arrayList) {
        P6 p8 = this.zzj;
        if (!p8.a()) {
            int size = p8.size();
            this.zzj = p8.m(size + size);
        }
        AbstractC4431j6.e(arrayList, this.zzj);
    }

    public final void w(ArrayList arrayList) {
        P6 p8 = this.zzk;
        if (!p8.a()) {
            int size = p8.size();
            this.zzk = p8.m(size + size);
        }
        AbstractC4431j6.e(arrayList, this.zzk);
    }

    public final /* synthetic */ void x(int i10) {
        this.zzb |= 8;
        this.zzl = i10;
    }
}
