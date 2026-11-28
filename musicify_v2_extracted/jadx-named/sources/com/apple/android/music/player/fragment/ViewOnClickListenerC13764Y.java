package com.apple.android.music.player.fragment;

import android.view.View;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.C13332c;
import kotlin.jvm.internal.C19981l;
import p282N8.C3930b;
import p282N8.C3933e;
import p712ja.C19465u0;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC13764Y implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47995a;

    public ViewOnClickListenerC13764Y(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47995a = playerLyricsViewFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C3933e c3933e;
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f47995a;
        String str = PlayerLyricsViewFragment.f47798o1;
        playerLyricsViewFragment.m17365E2(false);
        Boolean bool = Boolean.TRUE;
        C19465u0.f62542A = bool;
        C19465u0.f62547a.getClass();
        C19465u0.m25828j().m25683h(C19465u0.f62563q, bool);
        PlayerLyricsViewFragment playerLyricsViewFragment2 = this.f47995a;
        if (playerLyricsViewFragment2.f47831f1 == null || !(playerLyricsViewFragment2.getActivity() instanceof MainActivity)) {
            c3933e = new C3933e("LyricsTimeSync", "", Boolean.FALSE, new C3930b());
        } else {
            PlayerLyricsViewFragment playerLyricsViewFragment3 = this.f47995a;
            c3933e = playerLyricsViewFragment3.m17380r2(playerLyricsViewFragment3.f47831f1.get());
        }
        C3933e c3933e2 = c3933e;
        ClickEvent.ClickTargetType targetType = ClickEvent.ClickTargetType.bubbleTip;
        ClickEvent.ClickActionType actionType = ClickEvent.ClickActionType.DISMISS;
        C19981l.m26525g(targetType, "targetType");
        C19981l.m26525g(actionType, "actionType");
        C13332c.m16937h(c3933e2, targetType, actionType, "Close", null, null, null, null, null, null, 896);
    }
}
