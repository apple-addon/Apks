package com.apple.android.music.replayinapp;

import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p262M9.C3671p;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C14515h extends C19980k implements InterfaceC21237p<String, String, Unit> {
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(String str, String str2) {
        String p8 = str;
        String str3 = str2;
        C19981l.m26525g(p8, "p0");
        ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) this.receiver;
        int i10 = ReplayInAppFragment.f49762e;
        replayInAppFragment.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("intent_key_media_playback_requires_user_gesture", false);
        bundle.putBoolean("intent_key_disable_screen_timeout", true);
        bundle.putString("metrics_page_url", p8);
        C3671p.m5699p(C0953M.m1666g(replayInAppFragment), R.id.replay_fragment, bundle, null, null, 12);
        Context contextRequireContext = replayInAppFragment.requireContext();
        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.posterItem;
        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
        Context context = replayInAppFragment.getContext();
        EnumC13331b.m16923v(contextRequireContext, clickTargetType, clickActionType, context != null ? context.getString(R.string.replay_highlight_reel_target_id) : null, (ArrayList) replayInAppFragment.getViewController().m16107y0(null, 0, EnumC13331b.ACTION_CONTEXT_BUTTON, str3, null));
        return Unit.f64582a;
    }
}
