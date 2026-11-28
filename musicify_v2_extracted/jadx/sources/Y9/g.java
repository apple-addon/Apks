package Y9;

import Gj.A;
import J4.RunnableC1470u1;
import U.E;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.G;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.d0;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.common.I;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.actionsheet.CollabReactionsEpoxyController;
import com.apple.android.music.common.actionsheet.ReactionsViewModel;
import com.apple.android.music.common.views.EmojiKeyboard;
import com.apple.android.music.library2.C3652j;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.queue.PlaybackModeContainer;
import com.apple.android.music.player.fragment.A0;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.player.viewmodel.EmojiBar;
import com.apple.android.music.social.fragments.SocialEditProfileFragment;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p221k8.C5171a0;
import p221k8.Z;
import p338q8.AbstractC6074q4;
import p446w0.C6472p1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26882c;

    public /* synthetic */ g(Object obj, int i10, Object obj2) {
        this.f26880a = i10;
        this.f26881b = obj;
        this.f26882c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f26882c;
        Object obj3 = this.f26881b;
        switch (this.f26880a) {
            case 0:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                kotlin.jvm.internal.l.g(listener, "listener");
                listener.onPlaybackModeChanged((f) obj3, (PlaybackModeContainer) obj2);
                break;
            case 1:
                String str = (String) obj;
                String str2 = DialogHostFragment.f38410d;
                if (str != null && str.length() != 0 && A.F(str, "\"", false)) {
                    AbstractC6074q4 abstractC6074q4 = (AbstractC6074q4) obj3;
                    abstractC6074q4.f73251e0.post(new RunnableC1470u1((DialogHostFragment) obj2, abstractC6074q4, str));
                }
                break;
            case 2:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 8) {
                    I i10 = (I) obj3;
                    Bundle arguments = i10.getArguments();
                    Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt("position")) : null;
                    kotlin.jvm.internal.l.d(numValueOf);
                    i10.e1(numValueOf.intValue(), (CollabReactionsEpoxyController) obj2);
                }
                break;
            case 3:
                Integer num2 = (Integer) obj;
                d0 d0Var = (d0) obj2;
                Integer value = ((MainActivityViewModel) d0Var.getValue()).getLiveNavBarHeight().getValue();
                int iIntValue = value != null ? value.intValue() : 0;
                kotlin.jvm.internal.l.d(num2);
                int iIntValue2 = num2.intValue() + iIntValue;
                Integer value2 = ((MainActivityViewModel) d0Var.getValue()).getLiveMiniPlayerHeight().getValue();
                ExtensionsKt.x((MediatorLiveData) obj3, Integer.valueOf(iIntValue2 + (value2 != null ? value2.intValue() : 0)));
                break;
            case 4:
                String str3 = (String) obj;
                String str4 = PlayerSongViewFragment.f46687t0;
                PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) obj3;
                EmojiBar emojiBar = (EmojiBar) obj2;
                if (kotlin.jvm.internal.l.c(str3, "MORE_EMOJIS_ICON")) {
                    EmojiKeyboard emojiKeyboard = playerSongViewFragment.f46706r0;
                    if (emojiKeyboard != null) {
                        emojiKeyboard.f42289c = null;
                    }
                    ReactionsViewModel reactionsViewModelR1 = playerSongViewFragment.R1();
                    G childFragmentManager = playerSongViewFragment.getChildFragmentManager();
                    kotlin.jvm.internal.l.f(childFragmentManager, "getChildFragmentManager(...)");
                    EmojiKeyboard emojiKeyboardShowEmojiKeyboard = reactionsViewModelR1.showEmojiKeyboard(childFragmentManager);
                    emojiKeyboardShowEmojiKeyboard.f42289c = new A0(playerSongViewFragment);
                    playerSongViewFragment.f46706r0 = emojiKeyboardShowEmojiKeyboard;
                    playerSongViewFragment.getChildFragmentManager().h0("result_emojikeyboard", playerSongViewFragment.getViewLifecycleOwner(), new C3652j(playerSongViewFragment, emojiBar));
                } else {
                    playerSongViewFragment.W1(emojiBar, str3);
                }
                break;
            case 5:
                p079db.c request = (p079db.c) obj;
                kotlin.jvm.internal.l.g(request, "request");
                ((SocialEditProfileFragment) obj3).g1().saveEditProfile(request, (Uri) ((InterfaceC7000t0) obj2).getValue());
                break;
            default:
                E LazyColumn = (E) obj;
                kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                C6472p1 c6472p1 = (C6472p1) obj2;
                E.f(LazyColumn, null, new H0.h(1492743233, new Z((InterfaceC7000t0) obj3, c6472p1), true), 3);
                E.f(LazyColumn, null, new H0.h(1029943544, new C5171a0(c6472p1), true), 3);
                break;
        }
        return Unit.f62964a;
    }
}
