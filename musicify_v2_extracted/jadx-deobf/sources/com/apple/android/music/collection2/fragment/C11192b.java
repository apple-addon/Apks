package com.apple.android.music.collection2.fragment;

import android.content.Context;
import bi.C10056H;
import com.apple.android.music.connect.activity.C12290b;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.player.C13606L0;
import fk.C18583x;
import fk.C18585y;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import p118F9.C1355a;
import p118F9.C1361g;
import p282N8.InterfaceC3945q;
import p693ib.InterfaceC19134b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11192b implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40925a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40926b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40927c;

    public /* synthetic */ C11192b(Object obj, int i10, Object obj2) {
        this.f40925a = i10;
        this.f40926b = obj;
        this.f40927c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f40927c;
        Object obj2 = this.f40926b;
        switch (this.f40925a) {
            case 0:
                int i10 = AlbumPageFragment.f40849k;
                InterfaceC3945q interfaceC3945q = (InterfaceC3945q) ((InterfaceC25623t0) obj).getValue();
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj2;
                Album data = albumPageFragment.m15607y1().getData();
                if (data != null) {
                    if (albumPageFragment.m15607y1().isAddMusicMode().getValue().booleanValue()) {
                        albumPageFragment.m15607y1().playInAddMusicMode();
                    } else {
                        Context context = albumPageFragment.getContext();
                        if (context != null) {
                            C1355a filter = albumPageFragment.m15607y1().buildPlayFilter();
                            String recommendationId = albumPageFragment.m15607y1().getRecommendationId();
                            albumPageFragment.f40852c.getClass();
                            C19981l.m26525g(filter, "filter");
                            data.getTitle();
                            C13606L0.m17219N(data.toCollectionItemView((recommendationId == null || recommendationId.length() == 0) ? null : C1361g.m2291d(MediaEntity.KEY_RECOMMENDATION_ID, recommendationId)), filter, context, true, null);
                            C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.albumDetail, ClickEvent.ClickActionType.PLAY, albumPageFragment.getMetricPageId(), null, null, C10056H.m14324s(new Pair("kind", Relationship.ALBUM_RELATIONSHIP_KEY), new Pair("playType", "all")), null, EnumC13331b.ACTION_CONTEXT_BUTTON, null, 688);
                        }
                    }
                }
                return Unit.f64582a;
            case 1:
                C18585y c18585y = (C18585y) obj2;
                C18583x c18583x = c18585y.f59927b;
                if (c18583x == null) {
                    Enum[] enumArr = c18585y.f59926a;
                    c18583x = new C18583x((String) obj, enumArr.length);
                    for (Enum r10 : enumArr) {
                        c18583x.m24721j(r10.name(), false);
                    }
                }
                return c18583x;
            case 2:
                InterfaceC19134b.c cVar = (InterfaceC19134b.c) obj;
                ((C12290b) obj2).invoke(cVar.f61324c, cVar.f61322a);
                return Unit.f64582a;
            default:
                C19960B c19960b = (C19960B) obj2;
                boolean z10 = !c19960b.f64583a;
                c19960b.f64583a = z10;
                ((InterfaceC21233l) obj).invoke(Boolean.valueOf(z10));
                return Unit.f64582a;
        }
    }
}
