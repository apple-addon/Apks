package Gj;

import O.C1768p;
import android.content.Context;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.ReactionsFragment;
import com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.playback.queue.LocalPlaybackQueueManager;
import com.apple.android.music.player.L0;
import com.apple.android.music.profiles2.ArtistFragment;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import p338q8.AbstractC5940i5;
import p493y7.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5562b;

    public /* synthetic */ l(Object obj, int i10) {
        this.f5561a = i10;
        this.f5562b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Attributes attributes;
        Context context;
        MediaEntity value;
        Object obj2 = this.f5562b;
        switch (this.f5561a) {
            case 0:
                return ((k.b) obj2).e(((Integer) obj).intValue());
            case 1:
                p173i1.x xVar = (p173i1.x) obj;
                ((C1768p) obj2).b(Float.intBitsToFloat((int) (Oc.c.m(xVar, false) >> 32)));
                xVar.a();
                return Unit.f62964a;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj2;
                playlistEditFragment.A1().onEditTextFocusChanged(zBooleanValue);
                if (zBooleanValue) {
                    PlaylistEditFragment.C1(playlistEditFragment, ClickEvent.ClickTargetType.textBox, ClickEvent.ClickActionType.SELECT, "searchSheet", "textEntry", null, null, FcKind.MULTIPLY_RADIO_LIST);
                }
                return Unit.f62964a;
            case 3:
                H event = (H) obj;
                int i10 = AlbumPageFragment.f39671k;
                kotlin.jvm.internal.l.g(event, "event");
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj2;
                albumPageFragment.A1(event, albumPageFragment.getView(), albumPageFragment.y1().getData());
                return Unit.f62964a;
            case 4:
                MediaEntity mediaEntity = (MediaEntity) obj;
                AbstractC5940i5 abstractC5940i5 = ((ReactionsFragment) obj2).f40628a;
                String reaction = null;
                if (abstractC5940i5 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                if (mediaEntity != null && (attributes = mediaEntity.getAttributes()) != null) {
                    reaction = attributes.getReaction();
                }
                abstractC5940i5.f72584X.setSelectedEmoji(reaction);
                return Unit.f62964a;
            case 5:
                return EmojiRecentlyUsedDao_Impl.get$lambda$3("SELECT  emoji_code_point FROM emoji_recently_used WHERE emoji_code_point = ?", (String) obj2, (p295o5.a) obj);
            case 6:
                ((LibraryDetailsPageFragment) obj2).z1(((Integer) obj).intValue());
                return Unit.f62964a;
            case 7:
                return ((LocalPlaybackQueueManager) obj2).lambda$refreshAccountFlags$0((Boolean) obj);
            case 8:
                return ((ArrayList) obj2).get(((Integer) obj).intValue());
            default:
                MediaEntity it = (MediaEntity) obj;
                int i11 = ArtistFragment.f47871f;
                kotlin.jvm.internal.l.g(it, "it");
                ArtistFragment artistFragment = (ArtistFragment) obj2;
                if (!artistFragment.isFragmentFinishing() && (context = artistFragment.getContext()) != null && (value = artistFragment.y1().getDefaultPlayableContentFlow().getValue()) != null) {
                    Qb.a.f15781a.getClass();
                    if (Qb.a.h()) {
                        String metricPageId = artistFragment.getMetricPageId();
                        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                        HashMap map2 = new HashMap();
                        int contentType = value.getContentType();
                        N8.c.Companion.getClass();
                        map2.put("kind", N8.c.C0128c.a(contentType));
                        com.apple.android.music.metrics.b.t(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.PLAY, metricPageId, null, null, map2);
                        N8.f.a aVar = new N8.f.a();
                        aVar.f13262a = false;
                        aVar.f13263b = false;
                        aVar.f13264c = artistFragment.y1().getRecommendationId();
                        L0 l10 = L0.f45981a;
                        N8.f fVarA = aVar.a();
                        l10.getClass();
                        L0.B(value, context, fVarA);
                    } else {
                        artistFragment.showContextualUpsell(value);
                    }
                }
                return Unit.f62964a;
        }
    }
}
