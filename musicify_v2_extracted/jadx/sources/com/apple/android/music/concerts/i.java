package com.apple.android.music.concerts;

import E1.M;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i extends C5267k implements p308oi.p<String, String, Unit> {
    @Override // p308oi.p
    public final Unit invoke(String str, String str2) {
        String p8 = str;
        String p10 = str2;
        kotlin.jvm.internal.l.g(p8, "p0");
        kotlin.jvm.internal.l.g(p10, "p1");
        ConcertDetailsFragment concertDetailsFragment = (ConcertDetailsFragment) this.receiver;
        int i10 = ConcertDetailsFragment.f42721g;
        concertDetailsFragment.getClass();
        Bundle bundle = new Bundle();
        bundle.putString(PathRoomFragment.INTENT_KEY_PATH, p10);
        HashMap map = new HashMap();
        map.put("include[concerts]", p042bi.v.j0(p042bi.o.t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.VENUES_RELATIONSHIP_KEY), ",", null, null, null, 62));
        map.put("extend[concerts]", "tickets, eventDataProviders");
        bundle.putSerializable(PathRoomFragment.INTENT_KEY_QUERY_PARAMETERS, map);
        M9.p.p(M.g(concertDetailsFragment), R.id.action_compose_path_room, bundle, null, null, 12);
        com.apple.android.music.metrics.b.t(concertDetailsFragment.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "seeAll", p10, concertDetailsFragment.getViewController().y0(p8, 0, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON, "seeAll", null), null);
        return Unit.f62964a;
    }
}
