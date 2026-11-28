package com.apple.android.music.concerts;

import android.os.Bundle;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p262M9.C3671p;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.concerts.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12262i extends C19980k implements InterfaceC21237p<String, String, Unit> {
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(String str, String str2) {
        String p8 = str;
        String p10 = str2;
        C19981l.m26525g(p8, "p0");
        C19981l.m26525g(p10, "p1");
        ConcertDetailsFragment concertDetailsFragment = (ConcertDetailsFragment) this.receiver;
        int i10 = ConcertDetailsFragment.f43928g;
        concertDetailsFragment.getClass();
        Bundle bundle = new Bundle();
        bundle.putString(PathRoomFragment.INTENT_KEY_PATH, p10);
        HashMap map = new HashMap();
        map.put("include[concerts]", C10083v.m14454j0(C10076o.m14390t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.VENUES_RELATIONSHIP_KEY), ",", null, null, null, 62));
        map.put("extend[concerts]", "tickets, eventDataProviders");
        bundle.putSerializable(PathRoomFragment.INTENT_KEY_QUERY_PARAMETERS, map);
        C3671p.m5699p(C0953M.m1666g(concertDetailsFragment), R.id.action_compose_path_room, bundle, null, null, 12);
        EnumC13331b.m16921t(concertDetailsFragment.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "seeAll", p10, concertDetailsFragment.getViewController().m16107y0(p8, 0, EnumC13331b.ACTION_CONTEXT_BUTTON, "seeAll", null), null);
        return Unit.f64582a;
    }
}
