package com.apple.android.music.search.fragments.viewpager;

import android.content.Context;
import android.view.View;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.Search2Hint;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.Map;
import p119Fa.C1375c;
import p119Fa.C1379g;
import p710j8.C19360w;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C14735r implements InterfaceC10411b0, InterfaceC10419e0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f50394a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f50395b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f50396c;

    public /* synthetic */ C14735r(MediaEntity mediaEntity, Object obj, Object obj2) {
        this.f50394a = mediaEntity;
        this.f50395b = obj;
        this.f50396c = obj2;
    }

    @Override // com.airbnb.epoxy.InterfaceC10419e0
    /* JADX INFO: renamed from: i */
    public void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
        Recommendation recommendation = (Recommendation) this.f50394a;
        CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(recommendation, null, 1, null);
        ArrayList<Map> arrayListMo2725L = ((C11950t0) ((InterfaceC11585S0) this.f50395b)).mo2725L(0, collectionItemView$default);
        for (Map map : arrayListMo2725L) {
            if (map.containsKey(Event.PAGE_DATA_SET_ID)) {
                map.remove(Event.PAGE_DATA_SET_ID);
            }
        }
        EnumC13331b.m16904K((Context) this.f50396c, collectionItemView$default, "seeAll", arrayListMo2725L);
        C19360w.m25662b(view, recommendation.getUrl());
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        SearchHintsEpoxyController.buildModels$lambda$11$lambda$9(this.f50394a, (SearchHintsEpoxyController) this.f50395b, (Search2Hint) this.f50396c, (C1379g) abstractC10469w, (C1375c) obj, i10);
    }
}
