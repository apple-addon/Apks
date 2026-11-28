package p032Ba;

import android.content.Context;
import android.view.View;
import bi.C10056H;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.player.C13606L0;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20227d;
import p118F9.C1355a;
import p118F9.C1361g;
import p169Hj.C2038d;
import p201J9.InterfaceC2854a;
import p282N8.InterfaceC3945q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0335u implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1175a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1176b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1177c;

    public /* synthetic */ C0335u(Object obj, int i10, Object obj2) {
        this.f1175a = i10;
        this.f1176b = obj;
        this.f1177c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws Exception {
        Context context;
        Object obj = this.f1176b;
        Object obj2 = this.f1177c;
        switch (this.f1175a) {
            case 0:
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) obj;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                } else {
                    C2038d.m3383b((View) obj2).m6721f();
                }
                break;
            case 1:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                InterfaceC2854a playlistEditSession = playlistEditFragment.m15517A1().getPlaylistEditSession();
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj2;
                if (playlistEditSession == null || !playlistEditSession.mo3664B()) {
                    interfaceC25623t0.setValue(Boolean.FALSE);
                    playlistEditFragment.onBackPressed();
                } else {
                    interfaceC25623t0.setValue(Boolean.TRUE);
                }
                break;
            case 2:
                int i10 = AlbumPageFragment.f40849k;
                InterfaceC3945q interfaceC3945q = (InterfaceC3945q) ((InterfaceC25623t0) obj2).getValue();
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj;
                Album data = albumPageFragment.m15607y1().getData();
                if (data != null && !albumPageFragment.m15607y1().isAddMusicMode().getValue().booleanValue() && (context = albumPageFragment.getContext()) != null) {
                    C1355a filter = albumPageFragment.m15607y1().buildPlayFilter();
                    String recommendationId = albumPageFragment.m15607y1().getRecommendationId();
                    albumPageFragment.f40852c.getClass();
                    C19981l.m26525g(filter, "filter");
                    data.getTitle();
                    C13606L0.m17216K(data.toCollectionItemView((recommendationId == null || recommendationId.length() == 0) ? null : C1361g.m2291d(MediaEntity.KEY_RECOMMENDATION_ID, recommendationId)), filter, context, true, null);
                    C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.albumDetail, ClickEvent.ClickActionType.PLAY, albumPageFragment.getMetricPageId(), null, null, C10056H.m14324s(new Pair("kind", Relationship.ALBUM_RELATIONSHIP_KEY), new Pair("playType", "shuffleAll")), null, EnumC13331b.ACTION_CONTEXT_BUTTON, null, 688);
                }
                break;
            case 3:
                ((C20227d) obj).f65529d.invoke((MediaEntity) obj2);
                break;
            default:
                ((InterfaceC21233l) obj).invoke(((MusicSummaries) obj2).unwrapEntity());
                break;
        }
        return Unit.f64582a;
    }
}
