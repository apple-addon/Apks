package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S1 implements K1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L1 f54027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f54028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f54029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54030d;

    public S1(L1 l10, String str, Object[] objArr) {
        this.f54027a = l10;
        this.f54028b = str;
        this.f54029c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f54030d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f54030d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.K1
    public final L1 a() {
        return this.f54027a;
    }

    @Override // com.google.android.gms.internal.play_billing.K1
    public final boolean b() {
        return (this.f54030d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.play_billing.K1
    public final int c() {
        int i10 = this.f54030d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }
}
