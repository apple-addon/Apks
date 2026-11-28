package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.S1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17372S1 implements InterfaceC17341K1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17345L1 f55472a;

    /* JADX INFO: renamed from: b */
    public final String f55473b;

    /* JADX INFO: renamed from: c */
    public final Object[] f55474c;

    /* JADX INFO: renamed from: d */
    public final int f55475d;

    public C17372S1(InterfaceC17345L1 interfaceC17345L1, String str, Object[] objArr) {
        this.f55472a = interfaceC17345L1;
        this.f55473b = str;
        this.f55474c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f55475d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f55475d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17341K1
    /* JADX INFO: renamed from: a */
    public final InterfaceC17345L1 mo21835a() {
        return this.f55472a;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17341K1
    /* JADX INFO: renamed from: b */
    public final boolean mo21836b() {
        return (this.f55475d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17341K1
    /* JADX INFO: renamed from: c */
    public final int mo21837c() {
        int i10 = this.f55475d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }
}
