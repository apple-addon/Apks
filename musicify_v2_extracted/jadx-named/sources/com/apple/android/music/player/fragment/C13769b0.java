package com.apple.android.music.player.fragment;

import android.view.View;
import android.widget.PopupWindow;
import java.util.TreeSet;
import kotlin.Unit;
import p712ja.C19441i0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13769b0 implements InterfaceC21233l<View, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PopupWindow f48001a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlayerLyricsViewFragment f48002b;

    public C13769b0(PlayerLyricsViewFragment playerLyricsViewFragment, PopupWindow popupWindow) {
        this.f48002b = playerLyricsViewFragment;
        this.f48001a = popupWindow;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(View view) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f48002b;
        boolean zBooleanValue = playerLyricsViewFragment.f47840m1.getPronunciationSelectedLiveResult().getValue().booleanValue();
        String str = PlayerLyricsViewFragment.f47798o1;
        C19441i0.m25801m(!zBooleanValue);
        this.f48001a.dismiss();
        if (!C19441i0.m25794f()) {
            C19441i0.m25800l();
        }
        playerLyricsViewFragment.f47837l0.f73222n0.f72853Y.performClick();
        TreeSet treeSetMo17197x = playerLyricsViewFragment.f47841n0.mo17197x();
        if (!treeSetMo17197x.isEmpty()) {
            playerLyricsViewFragment.f47823X0.m17322b(((Integer) treeSetMo17197x.first()).intValue(), ((Integer) treeSetMo17197x.last()).intValue());
        }
        return Unit.f64582a;
    }
}
