package la;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.profiles2.ArtistFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: la.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C20224c0 implements InterfaceC21239r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArtistFragment f65514a;

    public /* synthetic */ C20224c0(ArtistFragment artistFragment) {
        this.f65514a = artistFragment;
    }

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Integer) obj).intValue();
        Relationship relationship = (Relationship) obj2;
        MediaEntity entity = (MediaEntity) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        int i10 = ArtistFragment.f49161f;
        C19981l.m26525g(entity, "entity");
        ArtistFragment artistFragment = this.f65514a;
        if (!artistFragment.isFragmentFinishing() && !artistFragment.isAddMusicMode()) {
            artistFragment.m17637x1().f42891e = ArtistFragment.m17633w1(relationship != null ? relationship.getTitle() : null, iIntValue);
            Bundle bundle = new Bundle();
            bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, artistFragment.m17638y1().getRecommendationId());
            artistFragment.m17637x1().mo2721q(entity, artistFragment.m17636v1(), iIntValue2, bundle);
        }
        return Unit.f64582a;
    }
}
