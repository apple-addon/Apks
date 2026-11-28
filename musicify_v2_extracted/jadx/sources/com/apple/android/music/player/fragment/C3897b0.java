package com.apple.android.music.player.fragment;

import android.view.View;
import android.widget.PopupWindow;
import java.util.TreeSet;
import kotlin.Unit;
import p202ja.C5120i0;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3897b0 implements p308oi.l<View, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PopupWindow f46729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46730b;

    public C3897b0(PlayerLyricsViewFragment playerLyricsViewFragment, PopupWindow popupWindow) {
        this.f46730b = playerLyricsViewFragment;
        this.f46729a = popupWindow;
    }

    @Override // p308oi.l
    public final Unit invoke(View view) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46730b;
        boolean zBooleanValue = playerLyricsViewFragment.f46569m1.getPronunciationSelectedLiveResult().getValue().booleanValue();
        String str = PlayerLyricsViewFragment.f46527o1;
        C5120i0.m(!zBooleanValue);
        this.f46729a.dismiss();
        if (!C5120i0.f()) {
            C5120i0.l();
        }
        playerLyricsViewFragment.f46566l0.f71514n0.f71145Y.performClick();
        TreeSet treeSetX = playerLyricsViewFragment.f46570n0.x();
        if (!treeSetX.isEmpty()) {
            playerLyricsViewFragment.f46552X0.b(((Integer) treeSetX.first()).intValue(), ((Integer) treeSetX.last()).intValue());
        }
        return Unit.f62964a;
    }
}
