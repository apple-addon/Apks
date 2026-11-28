package com.apple.android.music.replayinapp;

import E1.M;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.replayinapp.data.ReplayRoomData;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p456wa.t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f extends C5267k implements p308oi.l<ReplayRoomData, Unit> {
    @Override // p308oi.l
    public final Unit invoke(ReplayRoomData replayRoomData) {
        ReplayRoomData p8 = replayRoomData;
        kotlin.jvm.internal.l.g(p8, "p0");
        ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) this.receiver;
        int i10 = ReplayInAppFragment.f48404e;
        replayInAppFragment.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable("intent_key_room_data", p8);
        bundle.putString(PathRoomFragment.INTENT_KEY_PATH, p8.getPath());
        HashMap map = new HashMap();
        map.putAll(t0.f82181c);
        map.put("with", "attributes,meta");
        bundle.putSerializable(PathRoomFragment.INTENT_KEY_QUERY_PARAMETERS, map);
        M9.p.p(M.g(replayInAppFragment), R.id.replay_room_fragment, bundle, null, null, 12);
        com.apple.android.music.metrics.b.t(replayInAppFragment.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "seeAll", p8.getPath(), replayInAppFragment.getViewController().y0(p8.getViewId(), 0, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON, "seeAll", null), null);
        return Unit.f62964a;
    }
}
