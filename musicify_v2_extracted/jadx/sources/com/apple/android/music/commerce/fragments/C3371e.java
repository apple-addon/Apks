package com.apple.android.music.commerce.fragments;

import android.os.Bundle;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.listennow.RecommendationHelper;
import com.apple.android.music.mediaapi.models.Recommendation;
import kotlin.Pair;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3371e implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40240b;

    public /* synthetic */ C3371e(Object obj, int i10) {
        this.f40239a = i10;
        this.f40240b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        Recommendation recommendation;
        switch (this.f40239a) {
            case 0:
                Pair pair = (Pair) obj;
                ((GoogleWelcomeUpsellFragment) this.f40240b).g1(((Number) pair.getFirst()).intValue(), (Bundle) pair.getSecond());
                break;
            default:
                T0 t9 = (T0) obj;
                if (t9.f40702a == U0.SUCCESS && (recommendation = (Recommendation) t9.f40704c) != null && Recommendation.AttributeKind.RECENTLY_PLAYED.equals(recommendation.getRecommendationKind())) {
                    recommendation.getId();
                    ((RecommendationHelper) this.f40240b).f45195a = recommendation.getId();
                    break;
                }
                break;
        }
    }
}
