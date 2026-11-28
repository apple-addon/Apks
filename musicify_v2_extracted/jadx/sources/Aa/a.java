package Aa;

import E1.M;
import J3.C1334e;
import Nj.C1699g;
import W.L;
import W.r0;
import W.r0.a;
import Wb.A;
import android.location.Location;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.concerts.ConcertHubLocationViewModel;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.settings2.model.NotificationsSettingsViewModel;
import com.apple.android.music.ttml.javanative.model.LyricsLineVector;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView;
import hk.AbstractC5023e;
import java.util.ArrayList;
import java.util.SortedSet;
import kotlin.Pair;
import kotlin.Unit;
import p024b0.O1;
import p024b0.U0;
import p042bi.v;
import p252m1.y0;
import p338q8.AbstractC6176w5;
import p338q8.eg;
import p506z0.C7012z0;
import p506z0.InterfaceC6996r0;
import p506z0.S;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f369b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f368a = i10;
        this.f369b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        SongInfo.SongInfoNative songInfoNative;
        Object obj2 = this.f369b;
        switch (this.f368a) {
            case 0:
                return PathRoomFragment.RoomContent$lambda$6$lambda$5((PathRoomFragment) obj2, (S) obj);
            case 1:
                return NotificationsSettingsViewModel.getPreferenceItems$lambda$8((NotificationsSettingsViewModel) obj2, ((Boolean) obj).booleanValue());
            case 2:
                ((y0.a) obj).h((y0) obj2, 0, 0, 0.0f);
                return Unit.f62964a;
            case 3:
                Q layoutResult = (Q) obj;
                kotlin.jvm.internal.l.g(layoutResult, "layoutResult");
                ((InterfaceC6996r0) obj2).f(layoutResult.f86314b.f86402f);
                return Unit.f62964a;
            case 4:
                int iIntValue = ((Integer) obj).intValue();
                r0 r0Var = (r0) obj2;
                L l = (L) r0Var.f24568L.invoke();
                if (iIntValue < 0 || iIntValue >= l.getItemCount()) {
                    StringBuilder sbC = C1334e.c(iIntValue, "Can't scroll to index ", ", it is out of bounds [0, ");
                    sbC.append(l.getItemCount());
                    sbC.append(')');
                    R.d.a(sbC.toString());
                }
                C1699g.c(r0Var.f2(), null, null, r0Var.new a(iIntValue, null), 3);
                return Boolean.TRUE;
            case 5:
                float f10 = (int) (((O1.l) obj).f14406a >> 32);
                C7012z0 c7012z0 = ((A) obj2).f24847d;
                if (f10 != c7012z0.a()) {
                    c7012z0.o(f10);
                }
                return Unit.f62964a;
            case 6:
                p252m1.A a10 = (p252m1.A) obj;
                O1 o1D = ((U0) obj2).d();
                if (o1D != null) {
                    o1D.f34335c = a10;
                }
                return Unit.f62964a;
            case 7:
                return BaseActivityFragment.onViewCreated$lambda$4((BaseActivityFragment) obj2, (Integer) obj);
            case 8:
                SortedSet sortedSet = (SortedSet) obj;
                String str = ShareLyricsActionSheetFragment.f40971b0;
                ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = (ShareLyricsActionSheetFragment) obj2;
                SongInfo.SongInfoPtr value = shareLyricsActionSheetFragment.h1().getSongInfoLiveResult().getValue();
                if (value != null && (songInfoNative = value.get()) != null) {
                    Dk.a availableTiming = songInfoNative.getAvailableTiming();
                    int i10 = availableTiming == null ? -1 : ShareLyricsActionSheetFragment.f.f40995a[availableTiming.ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        ShareLyricsEpoxyController shareLyricsEpoxyController = shareLyricsActionSheetFragment.f40982V;
                        if (shareLyricsEpoxyController != null) {
                            shareLyricsEpoxyController.setData(songInfoNative, sortedSet);
                        }
                        AbstractC6176w5 abstractC6176w5 = shareLyricsActionSheetFragment.f40978M;
                        if (abstractC6176w5 == null) {
                            kotlin.jvm.internal.l.m("mBinding");
                            throw null;
                        }
                        abstractC6176w5.q0(sortedSet.size());
                        AbstractC6176w5 abstractC6176w6 = shareLyricsActionSheetFragment.f40978M;
                        if (abstractC6176w6 == null) {
                            kotlin.jvm.internal.l.m("mBinding");
                            throw null;
                        }
                        abstractC6176w6.o0(sortedSet.isEmpty() ? 0 : shareLyricsActionSheetFragment.h1().sumCharacterCount((Integer) sortedSet.first(), (Integer) sortedSet.last()));
                    }
                }
                return Unit.f62964a;
            case 9:
                VocalAttenuationControl vocalAttenuationControl = ((PlayerLyricsViewFragment) obj2).f46566l0.f71518r0;
                eg egVar = vocalAttenuationControl.f42506e;
                if (egVar.f72272Z.getVisibility() == 0 && egVar.f72272Z.isActivated()) {
                    vocalAttenuationControl.r(false);
                }
                return Unit.f62964a;
            case 10:
                Integer num = (Integer) obj;
                num.getClass();
                int i11 = SettingsFragment.f49489Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj2;
                M9.p.p(M.g(settingsFragment), R.id.settings_list_preference, p352r2.c.a(new Pair("title", Integer.valueOf(R.string.cache_title)), new Pair("default_value", 200), new Pair("selected_value", num), new Pair("preference_key", "key_streaming_cache_size"), new Pair("entries", settingsFragment.t1().getPlaybackCacheOptions())), settingsFragment.f49502d, null, 8);
                return Unit.f62964a;
            case 11:
                return A.c.d(((LyricsLineVector) obj2).get(((Long) obj).longValue()).get().getHtmlLineText(), "\n");
            case 12:
                return UIKitView.TrackLifecycle$lambda$10$lambda$9((UIKitView) obj2, false, (S) obj);
            case 13:
                gk.l node = (gk.l) obj;
                kotlin.jvm.internal.l.g(node, "node");
                AbstractC5023e abstractC5023e = (AbstractC5023e) obj2;
                abstractC5023e.F(node, (String) v.l0((ArrayList) abstractC5023e.f6668a));
                return Unit.f62964a;
            case 14:
                return ConcertHubLocationViewModel.getCurrentLocation$lambda$3((ConcertHubLocationViewModel) obj2, (Location) obj);
            default:
                ((p251m0.q) obj2).d();
                return Unit.f62964a;
        }
    }
}
