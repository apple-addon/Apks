package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17148e4 implements InterfaceC17059S3 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17066T3 f55172a;

    /* JADX INFO: renamed from: b */
    public final String f55173b;

    /* JADX INFO: renamed from: c */
    public final Object[] f55174c;

    /* JADX INFO: renamed from: d */
    public final int f55175d;

    public C17148e4(InterfaceC17066T3 interfaceC17066T3, String str, Object[] objArr) {
        this.f55172a = interfaceC17066T3;
        this.f55173b = str;
        this.f55174c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f55175d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f55175d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17059S3
    /* JADX INFO: renamed from: a */
    public final InterfaceC17066T3 mo21286a() {
        return this.f55172a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17059S3
    /* JADX INFO: renamed from: b */
    public final EnumC17116a4 mo21287b() {
        int i10 = this.f55175d;
        if ((i10 & 1) != 0) {
            return EnumC17116a4.zza;
        }
        return (i10 & 4) == 4 ? EnumC17116a4.zzc : EnumC17116a4.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17059S3
    /* JADX INFO: renamed from: c */
    public final boolean mo21288c() {
        return (this.f55175d & 2) == 2;
    }
}
