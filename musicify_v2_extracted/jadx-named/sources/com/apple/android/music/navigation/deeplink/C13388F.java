package com.apple.android.music.navigation.deeplink;

import android.widget.PopupWindow;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import de.AbstractC18125f;
import java.util.TreeSet;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1132b;
import p712ja.C19441i0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13388F implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46825a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f46826b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f46827c;

    public /* synthetic */ C13388F(Object obj, int i10, Object obj2) {
        this.f46825a = i10;
        this.f46826b = obj;
        this.f46827c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f46827c;
        Object obj3 = this.f46826b;
        switch (this.f46825a) {
            case 0:
                ((AbstractC9138H) obj3).removeObserver((SongAlbumResolver$queryParentAlbum$2$observer$1) obj2);
                break;
            case 1:
                PlayerLyricsViewFragment playerLyricsViewFragment = (PlayerLyricsViewFragment) obj2;
                boolean zBooleanValue = playerLyricsViewFragment.f47840m1.getTranslationSelectedLiveResult().getValue().booleanValue();
                String str = PlayerLyricsViewFragment.f47798o1;
                C19441i0.m25802n(!zBooleanValue);
                ((PopupWindow) obj3).dismiss();
                if (!C19441i0.m25794f()) {
                    C19441i0.m25800l();
                }
                playerLyricsViewFragment.f47837l0.f73222n0.f72853Y.performClick();
                TreeSet treeSetMo17197x = playerLyricsViewFragment.f47841n0.mo17197x();
                if (!treeSetMo17197x.isEmpty()) {
                    playerLyricsViewFragment.f47823X0.m17322b(((Integer) treeSetMo17197x.first()).intValue(), ((Integer) treeSetMo17197x.last()).intValue());
                }
                break;
            default:
                InterfaceC1132b second = (InterfaceC1132b) obj;
                C19981l.m26525g(second, "second");
                ((AbstractC18125f) obj3).mo3360G0((InterfaceC1132b) obj2, second);
                break;
        }
        return Unit.f64582a;
    }

    public C13388F(PlayerLyricsViewFragment playerLyricsViewFragment, PopupWindow popupWindow) {
        this.f46825a = 1;
        this.f46827c = playerLyricsViewFragment;
        this.f46826b = popupWindow;
    }
}
