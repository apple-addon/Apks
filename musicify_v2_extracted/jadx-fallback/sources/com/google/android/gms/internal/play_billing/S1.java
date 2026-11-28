package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S1 implements com.google.android.gms.internal.play_billing.K1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.L1 f54027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f54028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object[] f54029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54030d;

    public S1(com.google.android.gms.internal.play_billing.L1 r4, java.lang.String r5, java.lang.Object[] r6) {
            r3 = this;
            r3.<init>()
            r3.f54027a = r4
            r3.f54028b = r5
            r3.f54029c = r6
            r4 = 0
            char r4 = r5.charAt(r4)
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r4 >= r6) goto L16
            r3.f54030d = r4
            return
        L16:
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r0 = 13
            r1 = 1
        L1b:
            int r2 = r1 + 1
            char r1 = r5.charAt(r1)
            if (r1 < r6) goto L2b
            r1 = r1 & 8191(0x1fff, float:1.1478E-41)
            int r1 = r1 << r0
            r4 = r4 | r1
            int r0 = r0 + 13
            r1 = r2
            goto L1b
        L2b:
            int r5 = r1 << r0
            r4 = r4 | r5
            r3.f54030d = r4
            return
    }

    @Override // com.google.android.gms.internal.play_billing.K1
    public final com.google.android.gms.internal.play_billing.L1 a() {
            r0 = this;
            com.google.android.gms.internal.play_billing.L1 r0 = r0.f54027a
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.K1
    public final boolean b() {
            r1 = this;
            int r1 = r1.f54030d
            r0 = 2
            r1 = r1 & r0
            if (r1 != r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.K1
    public final int c() {
            r1 = this;
            int r1 = r1.f54030d
            r0 = r1 & 1
            if (r0 == 0) goto L8
            r1 = 1
            return r1
        L8:
            r0 = 4
            r1 = r1 & r0
            if (r1 != r0) goto Le
            r1 = 3
            return r1
        Le:
            r1 = 2
            return r1
    }
}
