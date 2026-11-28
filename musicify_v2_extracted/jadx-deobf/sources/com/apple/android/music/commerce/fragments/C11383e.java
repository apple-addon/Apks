package com.apple.android.music.commerce.fragments;

import android.os.Bundle;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.listennow.RecommendationHelper;
import com.apple.android.music.mediaapi.models.Recommendation;
import kotlin.Pair;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11383e implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41422a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f41423b;

    public /* synthetic */ C11383e(Object obj, int i10) {
        this.f41422a = i10;
        this.f41423b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        Recommendation recommendation;
        switch (this.f41422a) {
            case 0:
                Pair pair = (Pair) obj;
                ((GoogleWelcomeUpsellFragment) this.f41423b).mo15694g1(((Number) pair.getFirst()).intValue(), (Bundle) pair.getSecond());
                break;
            default:
                C11590T0 c11590t0 = (C11590T0) obj;
                if (c11590t0.f41890a == EnumC11592U0.SUCCESS && (recommendation = (Recommendation) c11590t0.f41892c) != null && Recommendation.AttributeKind.RECENTLY_PLAYED.equals(recommendation.getRecommendationKind())) {
                    recommendation.getId();
                    ((RecommendationHelper) this.f41423b).f46429a = recommendation.getId();
                    break;
                }
                break;
        }
    }
}
