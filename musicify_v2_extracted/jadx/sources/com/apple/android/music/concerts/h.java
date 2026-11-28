package com.apple.android.music.concerts;

import android.content.Context;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.L0;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h extends C5267k implements p308oi.l<MediaEntity, Unit> {
    @Override // p308oi.l
    public final Unit invoke(MediaEntity mediaEntity) {
        CollectionItemView collectionItemView;
        MediaEntity p8 = mediaEntity;
        kotlin.jvm.internal.l.g(p8, "p0");
        ConcertDetailsFragment concertDetailsFragment = (ConcertDetailsFragment) this.receiver;
        int i10 = ConcertDetailsFragment.f42721g;
        concertDetailsFragment.getClass();
        if (p8 instanceof RadioStation) {
            CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(p8, null, 1, null);
            collectionItemView = collectionItemView$default instanceof com.apple.android.music.model.RadioStation ? (com.apple.android.music.model.RadioStation) collectionItemView$default : null;
            if (collectionItemView != null) {
                collectionItemView.setRecommendationId(concertDetailsFragment.f42726e);
                Context contextRequireContext = concertDetailsFragment.requireContext();
                kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                L0.G(contextRequireContext, collectionItemView, false);
            }
        } else {
            CollectionItemView collectionItemView$default2 = MediaEntity.toCollectionItemView$default(p8, null, 1, null);
            collectionItemView = collectionItemView$default2 instanceof BaseCollectionItemView ? (BaseCollectionItemView) collectionItemView$default2 : null;
            if (collectionItemView != null) {
                collectionItemView.setRecommendationId(concertDetailsFragment.f42726e);
                F9.a aVar = F9.a.f4102h;
                Context contextRequireContext2 = concertDetailsFragment.requireContext();
                kotlin.jvm.internal.l.f(contextRequireContext2, "requireContext(...)");
                L0.q(aVar, contextRequireContext2, collectionItemView);
            }
        }
        return Unit.f62964a;
    }
}
