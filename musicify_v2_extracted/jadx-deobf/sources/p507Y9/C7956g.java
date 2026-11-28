package p507Y9;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.AbstractC8989G;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.common.C11506I;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.actionsheet.CollabReactionsEpoxyController;
import com.apple.android.music.common.actionsheet.ReactionsViewModel;
import com.apple.android.music.common.views.EmojiKeyboard;
import com.apple.android.music.library2.C12860j;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.queue.PlaybackModeContainer;
import com.apple.android.music.player.fragment.DialogInterfaceOnCancelListenerC13660A0;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.player.viewmodel.EmojiBar;
import com.apple.android.music.social.fragments.SocialEditProfileFragment;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p151H0.C1852h;
import p196J4.RunnableC2790u1;
import p418U.InterfaceC6502E;
import p602db.C18077c;
import p731k8.C19766Z;
import p731k8.C19770a0;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22598q4;
import p920w0.C24167p1;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Y9.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7956g implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27246a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f27247b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f27248c;

    public /* synthetic */ C7956g(Object obj, int i10, Object obj2) {
        this.f27246a = i10;
        this.f27247b = obj;
        this.f27248c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f27248c;
        Object obj3 = this.f27247b;
        switch (this.f27246a) {
            case 0:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                C19981l.m26525g(listener, "listener");
                listener.onPlaybackModeChanged((C7955f) obj3, (PlaybackModeContainer) obj2);
                break;
            case 1:
                String str = (String) obj;
                String str2 = DialogHostFragment.f39579d;
                if (str != null && str.length() != 0 && C1708A.m2849F(str, "\"", false)) {
                    AbstractC22598q4 abstractC22598q4 = (AbstractC22598q4) obj3;
                    abstractC22598q4.f74959e0.post(new RunnableC2790u1((DialogHostFragment) obj2, abstractC22598q4, str));
                }
                break;
            case 2:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 8) {
                    C11506I c11506i = (C11506I) obj3;
                    Bundle arguments = c11506i.getArguments();
                    Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt("position")) : null;
                    C19981l.m26522d(numValueOf);
                    c11506i.m15782e1(numValueOf.intValue(), (CollabReactionsEpoxyController) obj2);
                }
                break;
            case 3:
                Integer num2 = (Integer) obj;
                C9163d0 c9163d0 = (C9163d0) obj2;
                Integer value = ((MainActivityViewModel) c9163d0.getValue()).getLiveNavBarHeight().getValue();
                int iIntValue = value != null ? value.intValue() : 0;
                C19981l.m26522d(num2);
                int iIntValue2 = num2.intValue() + iIntValue;
                Integer value2 = ((MainActivityViewModel) c9163d0.getValue()).getLiveMiniPlayerHeight().getValue();
                ExtensionsKt.m19318x((MediatorLiveData) obj3, Integer.valueOf(iIntValue2 + (value2 != null ? value2.intValue() : 0)));
                break;
            case 4:
                String str3 = (String) obj;
                String str4 = PlayerSongViewFragment.f47959t0;
                PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) obj3;
                EmojiBar emojiBar = (EmojiBar) obj2;
                if (C19981l.m26521c(str3, "MORE_EMOJIS_ICON")) {
                    EmojiKeyboard emojiKeyboard = playerSongViewFragment.f47978r0;
                    if (emojiKeyboard != null) {
                        emojiKeyboard.f43487c = null;
                    }
                    ReactionsViewModel reactionsViewModelM17415R1 = playerSongViewFragment.m17415R1();
                    AbstractC8989G childFragmentManager = playerSongViewFragment.getChildFragmentManager();
                    C19981l.m26524f(childFragmentManager, "getChildFragmentManager(...)");
                    EmojiKeyboard emojiKeyboardShowEmojiKeyboard = reactionsViewModelM17415R1.showEmojiKeyboard(childFragmentManager);
                    emojiKeyboardShowEmojiKeyboard.f43487c = new DialogInterfaceOnCancelListenerC13660A0(playerSongViewFragment);
                    playerSongViewFragment.f47978r0 = emojiKeyboardShowEmojiKeyboard;
                    playerSongViewFragment.getChildFragmentManager().m12191h0("result_emojikeyboard", playerSongViewFragment.getViewLifecycleOwner(), new C12860j(playerSongViewFragment, emojiBar));
                } else {
                    playerSongViewFragment.m17420W1(emojiBar, str3);
                }
                break;
            case 5:
                C18077c request = (C18077c) obj;
                C19981l.m26525g(request, "request");
                ((SocialEditProfileFragment) obj3).m19136g1().saveEditProfile(request, (Uri) ((InterfaceC25623t0) obj2).getValue());
                break;
            default:
                InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                C24167p1 c24167p1 = (C24167p1) obj2;
                InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(1492743233, new C19766Z((InterfaceC25623t0) obj3, c24167p1), true), 3);
                InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(1029943544, new C19770a0(c24167p1), true), 3);
                break;
        }
        return Unit.f64582a;
    }
}
