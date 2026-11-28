package Ba;

import android.content.Context;
import android.view.View;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.player.L0;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import p242la.C5328d;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ba.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0977u implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1195c;

    public /* synthetic */ C0977u(Object obj, int i10, Object obj2) {
        this.f1193a = i10;
        this.f1194b = obj;
        this.f1195c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() throws Exception {
        Context context;
        Object obj = this.f1194b;
        Object obj2 = this.f1195c;
        switch (this.f1193a) {
            case 0:
                p308oi.a aVar = (p308oi.a) obj;
                if (aVar != null) {
                    aVar.invoke();
                } else {
                    Hj.d.b((View) obj2).f();
                }
                break;
            case 1:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                J9.a playlistEditSession = playlistEditFragment.A1().getPlaylistEditSession();
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj2;
                if (playlistEditSession == null || !playlistEditSession.B()) {
                    interfaceC7000t0.setValue(Boolean.FALSE);
                    playlistEditFragment.onBackPressed();
                } else {
                    interfaceC7000t0.setValue(Boolean.TRUE);
                }
                break;
            case 2:
                int i10 = AlbumPageFragment.f39671k;
                N8.q qVar = (N8.q) ((InterfaceC7000t0) obj2).getValue();
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj;
                Album data = albumPageFragment.y1().getData();
                if (data != null && !albumPageFragment.y1().isAddMusicMode().getValue().booleanValue() && (context = albumPageFragment.getContext()) != null) {
                    F9.a filter = albumPageFragment.y1().buildPlayFilter();
                    String recommendationId = albumPageFragment.y1().getRecommendationId();
                    albumPageFragment.f39674c.getClass();
                    kotlin.jvm.internal.l.g(filter, "filter");
                    data.getTitle();
                    L0.K(data.toCollectionItemView((recommendationId == null || recommendationId.length() == 0) ? null : F9.g.d(MediaEntity.KEY_RECOMMENDATION_ID, recommendationId)), filter, context, true, null);
                    com.apple.android.music.metrics.c.h(qVar, ClickEvent.ClickTargetType.albumDetail, ClickEvent.ClickActionType.PLAY, albumPageFragment.getMetricPageId(), null, null, p042bi.H.s(new Pair("kind", Relationship.ALBUM_RELATIONSHIP_KEY), new Pair("playType", "shuffleAll")), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON, null, 688);
                }
                break;
            case 3:
                ((C5328d) obj).f63895d.invoke((MediaEntity) obj2);
                break;
            default:
                ((p308oi.l) obj).invoke(((MusicSummaries) obj2).unwrapEntity());
                break;
        }
        return Unit.f62964a;
    }
}
