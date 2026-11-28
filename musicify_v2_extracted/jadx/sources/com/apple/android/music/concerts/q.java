package com.apple.android.music.concerts;

import E1.M;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q extends C5267k implements p308oi.p<String, String, Unit> {
    @Override // p308oi.p
    public final Unit invoke(String str, String str2) {
        String p8 = str;
        String p10 = str2;
        kotlin.jvm.internal.l.g(p8, "p0");
        kotlin.jvm.internal.l.g(p10, "p1");
        ConcertHubFragment concertHubFragment = (ConcertHubFragment) this.receiver;
        int i10 = ConcertHubFragment.f42745d;
        concertHubFragment.getClass();
        Bundle bundle = new Bundle();
        bundle.putString(PathRoomFragment.INTENT_KEY_PATH, p10);
        HashMap map = new HashMap();
        String dateRangeParam = concertHubFragment.t1().getDateRangeParam();
        if (dateRangeParam != null) {
            map.put("filter[date]", dateRangeParam);
        }
        String genresParam = concertHubFragment.t1().getGenresParam();
        if (genresParam != null) {
            map.put("filter[genre]", genresParam);
        }
        bundle.putSerializable(PathRoomFragment.INTENT_KEY_QUERY_PARAMETERS, map);
        M9.p.p(M.g(concertHubFragment), R.id.concert_hub_room, bundle, null, null, 12);
        com.apple.android.music.metrics.b.t(concertHubFragment.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "seeAll", p10, concertHubFragment.getViewController().y0(p8, 0, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON, "seeAll", null), null);
        return Unit.f62964a;
    }
}
