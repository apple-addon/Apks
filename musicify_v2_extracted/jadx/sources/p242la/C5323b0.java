package p242la;

import F9.d;
import F9.g;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.L0;
import com.apple.android.music.profiles2.ArtistFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.v;
import p308oi.s;
import p318p7.a;

/* JADX INFO: renamed from: la.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5323b0 implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArtistFragment f63860a;

    public /* synthetic */ C5323b0(ArtistFragment artistFragment) {
        this.f63860a = artistFragment;
    }

    @Override // p308oi.s
    public final Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Context context;
        String key = (String) obj;
        String str = (String) obj2;
        List entities = (List) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        int iIntValue2 = ((Integer) obj5).intValue();
        int i10 = ArtistFragment.f47871f;
        l.g(key, "key");
        l.g(entities, "entities");
        ArtistFragment artistFragment = this.f63860a;
        if (!artistFragment.isFragmentFinishing()) {
            String recommendationId = artistFragment.y1().getRecommendationId();
            artistFragment.x1().f41698e = ArtistFragment.w1(str, iIntValue);
            if (!key.equals("TOP_SONGS")) {
                artistFragment.x1().f41699f = str != null ? d.a("sectionName", str) : null;
                Bundle bundleD = g.d(MediaEntity.KEY_RECOMMENDATION_ID, recommendationId);
                MediaEntity mediaEntity = (MediaEntity) v.e0(iIntValue2, entities);
                if (mediaEntity != null) {
                    artistFragment.v1().setTag(R.id.metrics_target_type, key.equals("FEATURED_CONTENT") ? ClickEvent.ClickTargetType.gridItem : null);
                    artistFragment.x1().j(mediaEntity, artistFragment.v1(), iIntValue2, bundleD);
                }
            } else if (!artistFragment.isAddMusicMode() && (context = artistFragment.getContext()) != null && iIntValue2 >= 0) {
                List list = entities;
                if (iIntValue2 < list.size()) {
                    a aVar = new a((MediaEntity[]) list.toArray(new MediaEntity[0]), null, null);
                    CollectionItemView itemAtIndex = aVar.getItemAtIndex(iIntValue2);
                    ArrayList arrayListL = artistFragment.x1().L(iIntValue2, itemAtIndex);
                    if (str == null || str.length() == 0) {
                        L0.v(aVar, itemAtIndex, context, recommendationId, arrayListL, new Pair[0]);
                    } else {
                        L0.v(aVar, itemAtIndex, context, recommendationId, arrayListL, new Pair("sectionName", str));
                    }
                }
            }
        }
        return Unit.f62964a;
    }
}
