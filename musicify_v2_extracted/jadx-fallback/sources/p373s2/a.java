package p373s2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p373s2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f75175a;

    public a() {
            r16 = this;
            r16.<init>()
            r0 = 30
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "robolectric-BrandX/ProductX/Device30:11"
            r2.<init>(r3, r1)
            r15 = 31
            java.lang.Integer r3 = java.lang.Integer.valueOf(r15)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "robolectric-BrandX/ProductX/Device31:12"
            r4.<init>(r5, r3)
            r3 = r4
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "OPPO/CPH2025EEA/OP4BA2L1:12"
            r4.<init>(r5, r1)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "OPPO/CPH2207EEA/OP4F0BL1:12"
            r5.<init>(r6, r1)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r7 = "OPPO/PENM00/OP4EC1:11"
            r6.<init>(r7, r1)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "OnePlus/OnePlus7TTMO/OnePlus7TTMO:11"
            r7.<init>(r8, r1)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r9 = "OnePlus/OnePlus8_BETA/OnePlus8:11"
            r8.<init>(r9, r1)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r10 = "Xiaomi/umi_global/umi:11"
            r9.<init>(r10, r1)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r11 = "realme/RMX2085/RMX2085L1:11"
            r10.<init>(r11, r1)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r12 = "samsung/c1qsqw/c1q:12"
            r11.<init>(r12, r1)
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r13 = "samsung/o1quew/o1q:12"
            r12.<init>(r13, r1)
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.String r14 = "samsung/r0quew/r0q:12"
            r13.<init>(r14, r1)
            kotlin.Pair r14 = new kotlin.Pair
            java.lang.String r0 = "samsung/r0sxxx/r0s:12"
            r14.<init>(r0, r1)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}
            java.util.HashMap r0 = p042bi.H.r(r0)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 0
            if (r1 < r15) goto L7f
            int r1 = J3.x0.a()
        L7c:
            r3 = 30
            goto L81
        L7f:
            r1 = r2
            goto L7c
        L81:
            if (r1 < r3) goto L87
            r0 = r16
            r2 = r1
            goto Lc8
        L87:
            java.lang.String r1 = android.os.Build.BRAND
            java.lang.String r3 = android.os.Build.PRODUCT
            java.lang.String r4 = android.os.Build.DEVICE
            java.lang.String r5 = android.os.Build.VERSION.RELEASE
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r1)
            r1 = 47
            r6.append(r1)
            r6.append(r3)
            r6.append(r1)
            r6.append(r4)
            r1 = 58
            r6.append(r1)
            r6.append(r5)
            java.lang.String r1 = r6.toString()
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto Lbd
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
        Lbd:
            int r0 = r0.intValue()
            r3 = 30
            if (r0 < r3) goto Lc6
            r2 = r0
        Lc6:
            r0 = r16
        Lc8:
            r0.f75175a = r2
            return
    }

    @Override // p373s2.b
    public final int a() {
            r0 = this;
            int r0 = r0.f75175a
            return r0
    }
}
