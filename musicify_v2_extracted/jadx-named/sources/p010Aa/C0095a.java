package p010Aa;

import android.location.Location;
import bi.C10083v;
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
import hk.AbstractC18999e;
import java.util.ArrayList;
import java.util.SortedSet;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p086Dk.EnumC0910a;
import p089E1.C0953M;
import p195J3.C2495e;
import p262M9.C3671p;
import p292Nj.C4101g;
import p295O1.C4298l;
import p356R.C4907d;
import p457W.C7349r0;
import p457W.C7349r0.a;
import p457W.InterfaceC7298L;
import p469Wb.C7435A;
import p558b0.C9625O1;
import p558b0.C9641U0;
import p660gk.AbstractC18817l;
import p756m0.C20448q;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22399eg;
import p829q8.AbstractC22701w5;
import p843r2.C22902c;
import p984z0.C25549S;
import p984z0.C25641z0;
import p984z0.InterfaceC25617r0;
import p985z1.C25659Q;

/* JADX INFO: renamed from: Aa.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0095a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f332a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f333b;

    public /* synthetic */ C0095a(Object obj, int i10) {
        this.f332a = i10;
        this.f333b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        SongInfo.SongInfoNative songInfoNative;
        Object obj2 = this.f333b;
        switch (this.f332a) {
            case 0:
                return PathRoomFragment.RoomContent$lambda$6$lambda$5((PathRoomFragment) obj2, (C25549S) obj);
            case 1:
                return NotificationsSettingsViewModel.getPreferenceItems$lambda$8((NotificationsSettingsViewModel) obj2, ((Boolean) obj).booleanValue());
            case 2:
                ((AbstractC20556y0.a) obj).m27094h((AbstractC20556y0) obj2, 0, 0, 0.0f);
                return Unit.f64582a;
            case 3:
                C25659Q layoutResult = (C25659Q) obj;
                C19981l.m26525g(layoutResult, "layoutResult");
                ((InterfaceC25617r0) obj2).mo31949f(layoutResult.f88232b.f88320f);
                return Unit.f64582a;
            case 4:
                int iIntValue = ((Integer) obj).intValue();
                C7349r0 c7349r0 = (C7349r0) obj2;
                InterfaceC7298L interfaceC7298L = (InterfaceC7298L) c7349r0.f24889L.invoke();
                if (iIntValue < 0 || iIntValue >= interfaceC7298L.getItemCount()) {
                    StringBuilder sbM3981c = C2495e.m3981c(iIntValue, "Can't scroll to index ", ", it is out of bounds [0, ");
                    sbM3981c.append(interfaceC7298L.getItemCount());
                    sbM3981c.append(')');
                    C4907d.m7139a(sbM3981c.toString());
                }
                C4101g.m6221c(c7349r0.m6437f2(), null, null, c7349r0.new a(iIntValue, null), 3);
                return Boolean.TRUE;
            case 5:
                float f10 = (int) (((C4298l) obj).f14589a >> 32);
                C25641z0 c25641z0 = ((C7435A) obj2).f25181d;
                if (f10 != c25641z0.mo31756a()) {
                    c25641z0.mo31896o(f10);
                }
                return Unit.f64582a;
            case 6:
                InterfaceC20458A interfaceC20458A = (InterfaceC20458A) obj;
                C9625O1 c9625o1M14004d = ((C9641U0) obj2).m14004d();
                if (c9625o1M14004d != null) {
                    c9625o1M14004d.f34862c = interfaceC20458A;
                }
                return Unit.f64582a;
            case 7:
                return BaseActivityFragment.onViewCreated$lambda$4((BaseActivityFragment) obj2, (Integer) obj);
            case 8:
                SortedSet sortedSet = (SortedSet) obj;
                String str = ShareLyricsActionSheetFragment.f42162b0;
                ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = (ShareLyricsActionSheetFragment) obj2;
                SongInfo.SongInfoPtr value = shareLyricsActionSheetFragment.m15932h1().getSongInfoLiveResult().getValue();
                if (value != null && (songInfoNative = value.get()) != null) {
                    EnumC0910a availableTiming = songInfoNative.getAvailableTiming();
                    int i10 = availableTiming == null ? -1 : ShareLyricsActionSheetFragment.C11677f.f42186a[availableTiming.ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        ShareLyricsEpoxyController shareLyricsEpoxyController = shareLyricsActionSheetFragment.f42173V;
                        if (shareLyricsEpoxyController != null) {
                            shareLyricsEpoxyController.setData(songInfoNative, sortedSet);
                        }
                        AbstractC22701w5 abstractC22701w5 = shareLyricsActionSheetFragment.f42169M;
                        if (abstractC22701w5 == null) {
                            C19981l.m26531m("mBinding");
                            throw null;
                        }
                        abstractC22701w5.mo29073q0(sortedSet.size());
                        AbstractC22701w5 abstractC22701w6 = shareLyricsActionSheetFragment.f42169M;
                        if (abstractC22701w6 == null) {
                            C19981l.m26531m("mBinding");
                            throw null;
                        }
                        abstractC22701w6.mo29071o0(sortedSet.isEmpty() ? 0 : shareLyricsActionSheetFragment.m15932h1().sumCharacterCount((Integer) sortedSet.first(), (Integer) sortedSet.last()));
                    }
                }
                return Unit.f64582a;
            case 9:
                VocalAttenuationControl vocalAttenuationControl = ((PlayerLyricsViewFragment) obj2).f47837l0.f73226r0;
                AbstractC22399eg abstractC22399eg = vocalAttenuationControl.f43708e;
                if (abstractC22399eg.f73980Z.getVisibility() == 0 && abstractC22399eg.f73980Z.isActivated()) {
                    vocalAttenuationControl.m16192r(false);
                }
                return Unit.f64582a;
            case 10:
                Integer num = (Integer) obj;
                num.getClass();
                int i11 = SettingsFragment.f50859Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj2;
                C3671p.m5699p(C0953M.m1666g(settingsFragment), R.id.settings_list_preference, C22902c.m29230a(new Pair("title", Integer.valueOf(R.string.cache_title)), new Pair("default_value", 200), new Pair("selected_value", num), new Pair("preference_key", "key_streaming_cache_size"), new Pair("entries", settingsFragment.m19006t1().getPlaybackCacheOptions())), settingsFragment.f50872d, null, 8);
                return Unit.f64582a;
            case 11:
                return C0002c.m10d(((LyricsLineVector) obj2).get(((Long) obj).longValue()).get().getHtmlLineText(), "\n");
            case 12:
                return UIKitView.TrackLifecycle$lambda$10$lambda$9((UIKitView) obj2, false, (C25549S) obj);
            case 13:
                AbstractC18817l node = (AbstractC18817l) obj;
                C19981l.m26525g(node, "node");
                AbstractC18999e abstractC18999e = (AbstractC18999e) obj2;
                abstractC18999e.mo25173F(node, (String) C10083v.m14456l0((ArrayList) abstractC18999e.f6733a));
                return Unit.f64582a;
            case 14:
                return ConcertHubLocationViewModel.getCurrentLocation$lambda$3((ConcertHubLocationViewModel) obj2, (Location) obj);
            default:
                ((C20448q) obj2).m26964d();
                return Unit.f64582a;
        }
    }
}
