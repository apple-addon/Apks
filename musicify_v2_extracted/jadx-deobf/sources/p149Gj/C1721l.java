package p149Gj;

import android.content.Context;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.ReactionsFragment;
import com.apple.android.music.data.emoji.p584db.dao.EmojiRecentlyUsedDao_Impl;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.playback.queue.LocalPlaybackQueueManager;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.profiles2.ArtistFragment;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p282N8.C3931c;
import p282N8.C3934f;
import p293O.C4239p;
import p306Oc.C4446c;
import p347Qb.C4777a;
import p683i1.C19081x;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22460i5;
import p970y7.InterfaceC25297H;

/* JADX INFO: renamed from: Gj.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1721l implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5607a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5608b;

    public /* synthetic */ C1721l(Object obj, int i10) {
        this.f5607a = i10;
        this.f5608b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Attributes attributes;
        Context context;
        MediaEntity value;
        Object obj2 = this.f5608b;
        switch (this.f5607a) {
            case 0:
                return ((C1720k.b) obj2).m2933e(((Integer) obj).intValue());
            case 1:
                C19081x c19081x = (C19081x) obj;
                ((C4239p) obj2).m6413b(Float.intBitsToFloat((int) (C4446c.m6775m(c19081x, false) >> 32)));
                c19081x.m25297a();
                return Unit.f64582a;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj2;
                playlistEditFragment.m15517A1().onEditTextFocusChanged(zBooleanValue);
                if (zBooleanValue) {
                    PlaylistEditFragment.m15514C1(playlistEditFragment, ClickEvent.ClickTargetType.textBox, ClickEvent.ClickActionType.SELECT, "searchSheet", "textEntry", null, null, FcKind.MULTIPLY_RADIO_LIST);
                }
                return Unit.f64582a;
            case 3:
                InterfaceC25297H event = (InterfaceC25297H) obj;
                int i10 = AlbumPageFragment.f40849k;
                C19981l.m26525g(event, "event");
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj2;
                albumPageFragment.m15599A1(event, albumPageFragment.getView(), albumPageFragment.m15607y1().getData());
                return Unit.f64582a;
            case 4:
                MediaEntity mediaEntity = (MediaEntity) obj;
                AbstractC22460i5 abstractC22460i5 = ((ReactionsFragment) obj2).f41815a;
                String reaction = null;
                if (abstractC22460i5 == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                if (mediaEntity != null && (attributes = mediaEntity.getAttributes()) != null) {
                    reaction = attributes.getReaction();
                }
                abstractC22460i5.f74292X.setSelectedEmoji(reaction);
                return Unit.f64582a;
            case 5:
                return EmojiRecentlyUsedDao_Impl.get$lambda$3("SELECT  emoji_code_point FROM emoji_recently_used WHERE emoji_code_point = ?", (String) obj2, (InterfaceC21050a) obj);
            case 6:
                ((LibraryDetailsPageFragment) obj2).mo16494z1(((Integer) obj).intValue());
                return Unit.f64582a;
            case 7:
                return ((LocalPlaybackQueueManager) obj2).lambda$refreshAccountFlags$0((Boolean) obj);
            case 8:
                return ((ArrayList) obj2).get(((Integer) obj).intValue());
            default:
                MediaEntity it = (MediaEntity) obj;
                int i11 = ArtistFragment.f49161f;
                C19981l.m26525g(it, "it");
                ArtistFragment artistFragment = (ArtistFragment) obj2;
                if (!artistFragment.isFragmentFinishing() && (context = artistFragment.getContext()) != null && (value = artistFragment.m17638y1().getDefaultPlayableContentFlow().getValue()) != null) {
                    C4777a.f15977a.getClass();
                    if (C4777a.m7054h()) {
                        String metricPageId = artistFragment.getMetricPageId();
                        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                        HashMap map2 = new HashMap();
                        int contentType = value.getContentType();
                        C3931c.Companion.getClass();
                        map2.put("kind", C3931c.c.m6024a(contentType));
                        EnumC13331b.m16921t(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.PLAY, metricPageId, null, null, map2);
                        C3934f.a aVar = new C3934f.a();
                        aVar.f13431a = false;
                        aVar.f13432b = false;
                        aVar.f13433c = artistFragment.m17638y1().getRecommendationId();
                        C13606L0 c13606l0 = C13606L0.f47246a;
                        C3934f c3934fM6042a = aVar.m6042a();
                        c13606l0.getClass();
                        C13606L0.m17207B(value, context, c3934fM6042a);
                    } else {
                        artistFragment.showContextualUpsell(value);
                    }
                }
                return Unit.f64582a;
        }
    }
}
