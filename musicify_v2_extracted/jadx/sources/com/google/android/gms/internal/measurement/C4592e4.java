package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4592e4 implements S3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T3 f53728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f53730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53731d;

    public C4592e4(T3 t9, String str, Object[] objArr) {
        this.f53728a = t9;
        this.f53729b = str;
        this.f53730c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f53731d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f53731d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.S3
    public final T3 a() {
        return this.f53728a;
    }

    @Override // com.google.android.gms.internal.measurement.S3
    public final EnumC4564a4 b() {
        int i10 = this.f53731d;
        if ((i10 & 1) != 0) {
            return EnumC4564a4.zza;
        }
        return (i10 & 4) == 4 ? EnumC4564a4.zzc : EnumC4564a4.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.S3
    public final boolean c() {
        return (this.f53731d & 2) == 2;
    }
}
