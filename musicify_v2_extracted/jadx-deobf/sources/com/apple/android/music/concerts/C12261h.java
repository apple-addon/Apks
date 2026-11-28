package com.apple.android.music.concerts;

import android.content.Context;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.C13606L0;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p118F9.C1355a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.concerts.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12261h extends C19980k implements InterfaceC21233l<MediaEntity, Unit> {
    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(MediaEntity mediaEntity) {
        CollectionItemView collectionItemView;
        MediaEntity p8 = mediaEntity;
        C19981l.m26525g(p8, "p0");
        ConcertDetailsFragment concertDetailsFragment = (ConcertDetailsFragment) this.receiver;
        int i10 = ConcertDetailsFragment.f43928g;
        concertDetailsFragment.getClass();
        if (p8 instanceof RadioStation) {
            CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(p8, null, 1, null);
            collectionItemView = collectionItemView$default instanceof com.apple.android.music.model.RadioStation ? (com.apple.android.music.model.RadioStation) collectionItemView$default : null;
            if (collectionItemView != null) {
                collectionItemView.setRecommendationId(concertDetailsFragment.f43933e);
                Context contextRequireContext = concertDetailsFragment.requireContext();
                C19981l.m26524f(contextRequireContext, "requireContext(...)");
                C13606L0.m17212G(contextRequireContext, collectionItemView, false);
            }
        } else {
            CollectionItemView collectionItemView$default2 = MediaEntity.toCollectionItemView$default(p8, null, 1, null);
            collectionItemView = collectionItemView$default2 instanceof BaseCollectionItemView ? (BaseCollectionItemView) collectionItemView$default2 : null;
            if (collectionItemView != null) {
                collectionItemView.setRecommendationId(concertDetailsFragment.f43933e);
                C1355a c1355a = C1355a.f4117h;
                Context contextRequireContext2 = concertDetailsFragment.requireContext();
                C19981l.m26524f(contextRequireContext2, "requireContext(...)");
                C13606L0.m17242q(c1355a, contextRequireContext2, collectionItemView);
            }
        }
        return Unit.f64582a;
    }
}
