package com.apple.android.music.commerce.fragments;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3371e implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40240b;

    public /* synthetic */ C3371e(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f40239a = r2
            r0.f40240b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f40239a
            switch(r0) {
                case 0: goto L2d;
                default: goto L5;
            }
        L5:
            com.apple.android.music.common.T0 r3 = (com.apple.android.music.common.T0) r3
            com.apple.android.music.common.U0 r0 = r3.f40702a
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
            if (r0 != r1) goto L2c
            T r3 = r3.f40704c
            com.apple.android.music.mediaapi.models.Recommendation r3 = (com.apple.android.music.mediaapi.models.Recommendation) r3
            if (r3 == 0) goto L2c
            java.lang.String r0 = "recently-played"
            java.lang.String r1 = r3.getRecommendationKind()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2c
            r3.getId()
            java.lang.String r3 = r3.getId()
            java.lang.Object r2 = r2.f40240b
            com.apple.android.music.listennow.RecommendationHelper r2 = (com.apple.android.music.listennow.RecommendationHelper) r2
            r2.f45195a = r3
        L2c:
            return
        L2d:
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r0 = r3.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Object r3 = r3.getSecond()
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.lang.Object r2 = r2.f40240b
            com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r2 = (com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment) r2
            r2.g1(r0, r3)
            return
    }
}
