package com.apple.android.music.collection2.fragment;

import android.content.Context;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.player.L0;
import fk.C4980x;
import fk.C4981y;
import kotlin.Pair;
import kotlin.Unit;
import p042bi.H;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3350b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39747c;

    public /* synthetic */ C3350b(Object obj, int i10, Object obj2) {
        this.f39745a = i10;
        this.f39746b = obj;
        this.f39747c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f39747c;
        Object obj2 = this.f39746b;
        switch (this.f39745a) {
            case 0:
                int i10 = AlbumPageFragment.f39671k;
                N8.q qVar = (N8.q) ((InterfaceC7000t0) obj).getValue();
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj2;
                Album data = albumPageFragment.y1().getData();
                if (data != null) {
                    if (albumPageFragment.y1().isAddMusicMode().getValue().booleanValue()) {
                        albumPageFragment.y1().playInAddMusicMode();
                    } else {
                        Context context = albumPageFragment.getContext();
                        if (context != null) {
                            F9.a filter = albumPageFragment.y1().buildPlayFilter();
                            String recommendationId = albumPageFragment.y1().getRecommendationId();
                            albumPageFragment.f39674c.getClass();
                            kotlin.jvm.internal.l.g(filter, "filter");
                            data.getTitle();
                            L0.N(data.toCollectionItemView((recommendationId == null || recommendationId.length() == 0) ? null : F9.g.d(MediaEntity.KEY_RECOMMENDATION_ID, recommendationId)), filter, context, true, null);
                            com.apple.android.music.metrics.c.h(qVar, ClickEvent.ClickTargetType.albumDetail, ClickEvent.ClickActionType.PLAY, albumPageFragment.getMetricPageId(), null, null, H.s(new Pair("kind", Relationship.ALBUM_RELATIONSHIP_KEY), new Pair("playType", "all")), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON, null, 688);
                        }
                    }
                }
                return Unit.f62964a;
            case 1:
                C4981y c4981y = (C4981y) obj2;
                C4980x c4980x = c4981y.f58376b;
                if (c4980x == null) {
                    Enum[] enumArr = c4981y.f58375a;
                    c4980x = new C4980x((String) obj, enumArr.length);
                    for (Enum r10 : enumArr) {
                        c4980x.j(r10.name(), false);
                    }
                }
                return c4980x;
            case 2:
                ib.b.c cVar = (ib.b.c) obj;
                ((com.apple.android.music.connect.activity.b) obj2).invoke(cVar.f59756c, cVar.f59754a);
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.B b10 = (kotlin.jvm.internal.B) obj2;
                boolean z10 = !b10.f62965a;
                b10.f62965a = z10;
                ((p308oi.l) obj).invoke(Boolean.valueOf(z10));
                return Unit.f62964a;
        }
    }
}
