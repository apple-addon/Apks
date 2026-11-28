package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.q7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16850q7 implements InterfaceC16760g7 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16778i7 f54693a;

    /* JADX INFO: renamed from: b */
    public final String f54694b;

    /* JADX INFO: renamed from: c */
    public final Object[] f54695c;

    /* JADX INFO: renamed from: d */
    public final int f54696d;

    public C16850q7(InterfaceC16778i7 interfaceC16778i7, String str, Object[] objArr) {
        this.f54693a = interfaceC16778i7;
        this.f54694b = str;
        this.f54695c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f54696d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f54696d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16760g7
    /* JADX INFO: renamed from: a */
    public final boolean mo20491a() {
        return (this.f54696d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16760g7
    /* JADX INFO: renamed from: b */
    public final InterfaceC16778i7 mo20492b() {
        return this.f54693a;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16760g7
    /* JADX INFO: renamed from: c */
    public final int mo20493c() {
        int i10 = this.f54696d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }
}
