package com.apple.android.music.search.fragments.viewpager;

import android.content.Context;
import android.view.View;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.e0;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.S0;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.Search2Hint;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements b0, e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f49027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f49028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f49029c;

    public /* synthetic */ r(MediaEntity mediaEntity, Object obj, Object obj2) {
        this.f49027a = mediaEntity;
        this.f49028b = obj;
        this.f49029c = obj2;
    }

    @Override // com.airbnb.epoxy.e0
    public void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
        Recommendation recommendation = (Recommendation) this.f49027a;
        CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(recommendation, null, 1, null);
        ArrayList<Map> arrayListL = ((C3492t0) ((S0) this.f49028b)).L(0, collectionItemView$default);
        for (Map map : arrayListL) {
            if (map.containsKey(Event.PAGE_DATA_SET_ID)) {
                map.remove(Event.PAGE_DATA_SET_ID);
            }
        }
        com.apple.android.music.metrics.b.K((Context) this.f49029c, collectionItemView$default, "seeAll", arrayListL);
        p200j8.w.b(view, recommendation.getUrl());
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        SearchHintsEpoxyController.buildModels$lambda$11$lambda$9(this.f49027a, (SearchHintsEpoxyController) this.f49028b, (Search2Hint) this.f49029c, (Fa.g) abstractC3245w, (Fa.c) obj, i10);
    }
}
