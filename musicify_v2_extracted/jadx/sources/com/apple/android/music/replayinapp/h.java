package com.apple.android.music.replayinapp;

import E1.M;
import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h extends C5267k implements p308oi.p<String, String, Unit> {
    @Override // p308oi.p
    public final Unit invoke(String str, String str2) {
        String p8 = str;
        String str3 = str2;
        kotlin.jvm.internal.l.g(p8, "p0");
        ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) this.receiver;
        int i10 = ReplayInAppFragment.f48404e;
        replayInAppFragment.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("intent_key_media_playback_requires_user_gesture", false);
        bundle.putBoolean("intent_key_disable_screen_timeout", true);
        bundle.putString("metrics_page_url", p8);
        M9.p.p(M.g(replayInAppFragment), R.id.replay_fragment, bundle, null, null, 12);
        Context contextRequireContext = replayInAppFragment.requireContext();
        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.posterItem;
        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
        Context context = replayInAppFragment.getContext();
        com.apple.android.music.metrics.b.v(contextRequireContext, clickTargetType, clickActionType, context != null ? context.getString(R.string.replay_highlight_reel_target_id) : null, (ArrayList) replayInAppFragment.getViewController().y0(null, 0, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON, str3, null));
        return Unit.f62964a;
    }
}
