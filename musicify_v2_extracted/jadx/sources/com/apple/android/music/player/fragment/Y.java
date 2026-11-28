package com.apple.android.music.player.fragment;

import android.view.View;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import p202ja.C5143u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46723a;

    public Y(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46723a = playerLyricsViewFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        N8.e eVar;
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46723a;
        String str = PlayerLyricsViewFragment.f46527o1;
        playerLyricsViewFragment.E2(false);
        Boolean bool = Boolean.TRUE;
        C5143u0.f60956A = bool;
        C5143u0.f60961a.getClass();
        C5143u0.j().h(C5143u0.f60976q, bool);
        PlayerLyricsViewFragment playerLyricsViewFragment2 = this.f46723a;
        if (playerLyricsViewFragment2.f46560f1 == null || !(playerLyricsViewFragment2.getActivity() instanceof MainActivity)) {
            eVar = new N8.e("LyricsTimeSync", "", Boolean.FALSE, new N8.b());
        } else {
            PlayerLyricsViewFragment playerLyricsViewFragment3 = this.f46723a;
            eVar = playerLyricsViewFragment3.r2(playerLyricsViewFragment3.f46560f1.get());
        }
        N8.e eVar2 = eVar;
        ClickEvent.ClickTargetType targetType = ClickEvent.ClickTargetType.bubbleTip;
        ClickEvent.ClickActionType actionType = ClickEvent.ClickActionType.DISMISS;
        kotlin.jvm.internal.l.g(targetType, "targetType");
        kotlin.jvm.internal.l.g(actionType, "actionType");
        com.apple.android.music.metrics.c.h(eVar2, targetType, actionType, "Close", null, null, null, null, null, null, 896);
    }
}
