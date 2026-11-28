package p242la;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.profiles2.ArtistFragment;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.r;

/* JADX INFO: renamed from: la.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5326c0 implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArtistFragment f63880a;

    public /* synthetic */ C5326c0(ArtistFragment artistFragment) {
        this.f63880a = artistFragment;
    }

    @Override // p308oi.r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Integer) obj).intValue();
        Relationship relationship = (Relationship) obj2;
        MediaEntity entity = (MediaEntity) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        int i10 = ArtistFragment.f47871f;
        l.g(entity, "entity");
        ArtistFragment artistFragment = this.f63880a;
        if (!artistFragment.isFragmentFinishing() && !artistFragment.isAddMusicMode()) {
            artistFragment.x1().f41698e = ArtistFragment.w1(relationship != null ? relationship.getTitle() : null, iIntValue);
            Bundle bundle = new Bundle();
            bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, artistFragment.y1().getRecommendationId());
            artistFragment.x1().q(entity, artistFragment.v1(), iIntValue2, bundle);
        }
        return Unit.f62964a;
    }
}
