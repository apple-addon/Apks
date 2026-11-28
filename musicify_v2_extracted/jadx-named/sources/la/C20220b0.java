package la;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.profiles2.ArtistFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1358d;
import p118F9.C1361g;
import p803oi.InterfaceC21240s;
import p814p7.C21528a;

/* JADX INFO: renamed from: la.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C20220b0 implements InterfaceC21240s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArtistFragment f65494a;

    public /* synthetic */ C20220b0(ArtistFragment artistFragment) {
        this.f65494a = artistFragment;
    }

    @Override // p803oi.InterfaceC21240s
    /* JADX INFO: renamed from: k */
    public final Object mo3070k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Context context;
        String key = (String) obj;
        String str = (String) obj2;
        List entities = (List) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        int iIntValue2 = ((Integer) obj5).intValue();
        int i10 = ArtistFragment.f49161f;
        C19981l.m26525g(key, "key");
        C19981l.m26525g(entities, "entities");
        ArtistFragment artistFragment = this.f65494a;
        if (!artistFragment.isFragmentFinishing()) {
            String recommendationId = artistFragment.m17638y1().getRecommendationId();
            artistFragment.m17637x1().f42891e = ArtistFragment.m17633w1(str, iIntValue);
            if (!key.equals("TOP_SONGS")) {
                artistFragment.m17637x1().f42892f = str != null ? C1358d.m2285a("sectionName", str) : null;
                Bundle bundleM2291d = C1361g.m2291d(MediaEntity.KEY_RECOMMENDATION_ID, recommendationId);
                MediaEntity mediaEntity = (MediaEntity) C10083v.m14449e0(iIntValue2, entities);
                if (mediaEntity != null) {
                    artistFragment.m17636v1().setTag(R.id.metrics_target_type, key.equals("FEATURED_CONTENT") ? ClickEvent.ClickTargetType.gridItem : null);
                    artistFragment.m17637x1().mo2719j(mediaEntity, artistFragment.m17636v1(), iIntValue2, bundleM2291d);
                }
            } else if (!artistFragment.isAddMusicMode() && (context = artistFragment.getContext()) != null && iIntValue2 >= 0) {
                List list = entities;
                if (iIntValue2 < list.size()) {
                    C21528a c21528a = new C21528a((MediaEntity[]) list.toArray(new MediaEntity[0]), null, null);
                    CollectionItemView itemAtIndex = c21528a.getItemAtIndex(iIntValue2);
                    ArrayList arrayListMo2725L = artistFragment.m17637x1().mo2725L(iIntValue2, itemAtIndex);
                    if (str == null || str.length() == 0) {
                        C13606L0.m17247v(c21528a, itemAtIndex, context, recommendationId, arrayListMo2725L, new Pair[0]);
                    } else {
                        C13606L0.m17247v(c21528a, itemAtIndex, context, recommendationId, arrayListMo2725L, new Pair("sectionName", str));
                    }
                }
            }
        }
        return Unit.f64582a;
    }
}
