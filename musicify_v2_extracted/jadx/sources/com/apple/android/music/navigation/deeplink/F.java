package com.apple.android.music.navigation.deeplink;

import Ei.InterfaceC1069b;
import android.widget.PopupWindow;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import java.util.TreeSet;
import kotlin.Unit;
import p082de.AbstractC4927f;
import p202ja.C5120i0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f45578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f45579c;

    public /* synthetic */ F(Object obj, int i10, Object obj2) {
        this.f45577a = i10;
        this.f45578b = obj;
        this.f45579c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f45579c;
        Object obj3 = this.f45578b;
        switch (this.f45577a) {
            case 0:
                ((androidx.lifecycle.H) obj3).removeObserver((SongAlbumResolver$queryParentAlbum$2$observer$1) obj2);
                break;
            case 1:
                PlayerLyricsViewFragment playerLyricsViewFragment = (PlayerLyricsViewFragment) obj2;
                boolean zBooleanValue = playerLyricsViewFragment.f46569m1.getTranslationSelectedLiveResult().getValue().booleanValue();
                String str = PlayerLyricsViewFragment.f46527o1;
                C5120i0.n(!zBooleanValue);
                ((PopupWindow) obj3).dismiss();
                if (!C5120i0.f()) {
                    C5120i0.l();
                }
                playerLyricsViewFragment.f46566l0.f71514n0.f71145Y.performClick();
                TreeSet treeSetX = playerLyricsViewFragment.f46570n0.x();
                if (!treeSetX.isEmpty()) {
                    playerLyricsViewFragment.f46552X0.b(((Integer) treeSetX.first()).intValue(), ((Integer) treeSetX.last()).intValue());
                }
                break;
            default:
                InterfaceC1069b second = (InterfaceC1069b) obj;
                kotlin.jvm.internal.l.g(second, "second");
                ((AbstractC4927f) obj3).G0((InterfaceC1069b) obj2, second);
                break;
        }
        return Unit.f62964a;
    }

    public F(PlayerLyricsViewFragment playerLyricsViewFragment, PopupWindow popupWindow) {
        this.f45577a = 1;
        this.f45579c = playerLyricsViewFragment;
        this.f45578b = popupWindow;
    }
}
