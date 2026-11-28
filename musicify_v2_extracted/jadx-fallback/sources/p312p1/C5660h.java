package p312p1;

/* JADX INFO: renamed from: p1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5660h implements p312p1.InterfaceC5658g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.accessibility.AccessibilityManager f67918a;

    public C5660h(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "accessibility"
            java.lang.Object r2 = r2.getSystemService(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"
            kotlin.jvm.internal.l.e(r2, r0)
            android.view.accessibility.AccessibilityManager r2 = (android.view.accessibility.AccessibilityManager) r2
            r1.f67918a = r2
            return
    }

    @Override // p312p1.InterfaceC5658g
    public final long a(long r3, boolean r5) {
            r2 = this;
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L8
            return r3
        L8:
            if (r5 == 0) goto Lc
            r5 = 7
            goto Ld
        Lc:
            r5 = 3
        Ld:
            int r3 = (int) r3
            android.view.accessibility.AccessibilityManager r2 = r2.f67918a
            int r2 = r2.getRecommendedTimeoutMillis(r3, r5)
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r3) goto L1f
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            return r2
        L1f:
            long r2 = (long) r2
            return r2
    }
}
