package com.apple.android.music.replayinapp;

import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.replayinapp.data.ReplayRoomData;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p262M9.C3671p;
import p803oi.InterfaceC21233l;
import p930wa.C24634t0;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C14513f extends C19980k implements InterfaceC21233l<ReplayRoomData, Unit> {
    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(ReplayRoomData replayRoomData) {
        ReplayRoomData p8 = replayRoomData;
        C19981l.m26525g(p8, "p0");
        ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) this.receiver;
        int i10 = ReplayInAppFragment.f49762e;
        replayInAppFragment.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable("intent_key_room_data", p8);
        bundle.putString(PathRoomFragment.INTENT_KEY_PATH, p8.getPath());
        HashMap map = new HashMap();
        map.putAll(C24634t0.f84025c);
        map.put("with", "attributes,meta");
        bundle.putSerializable(PathRoomFragment.INTENT_KEY_QUERY_PARAMETERS, map);
        C3671p.m5699p(C0953M.m1666g(replayInAppFragment), R.id.replay_room_fragment, bundle, null, null, 12);
        EnumC13331b.m16921t(replayInAppFragment.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "seeAll", p8.getPath(), replayInAppFragment.getViewController().m16107y0(p8.getViewId(), 0, EnumC13331b.ACTION_CONTEXT_BUTTON, "seeAll", null), null);
        return Unit.f64582a;
    }
}
