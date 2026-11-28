package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q7 implements g7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7 f53254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f53256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53257d;

    public q7(i7 i7Var, String str, Object[] objArr) {
        this.f53254a = i7Var;
        this.f53255b = str;
        this.f53256c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f53257d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f53257d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.g7
    public final boolean a() {
        return (this.f53257d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.cast.g7
    public final i7 b() {
        return this.f53254a;
    }

    @Override // com.google.android.gms.internal.cast.g7
    public final int c() {
        int i10 = this.f53257d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }
}
