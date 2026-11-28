package com.apple.android.music.songcredits2;

import E1.M;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b extends C5267k implements p<ib.b.c, Integer, Unit> {
    @Override // p308oi.p
    public final Unit invoke(ib.b.c cVar, Integer num) {
        ib.b.c p8 = cVar;
        int iIntValue = num.intValue();
        l.g(p8, "p0");
        SongCreditsFragment songCreditsFragment = (SongCreditsFragment) this.receiver;
        int i10 = SongCreditsFragment.f50525d;
        songCreditsFragment.getClass();
        MediaEntity mediaEntity = p8.f59755b;
        if (mediaEntity != null) {
            HashMap map = new HashMap();
            map.put(Integer.valueOf(R.id.metrics_target_type), ClickEvent.ClickTargetType.button);
            map.put(Integer.valueOf(R.id.metrics_position_index), Integer.valueOf(iIntValue));
            map.put(Integer.valueOf(R.id.nav_controller_view_tag), new WeakReference(M.g(songCreditsFragment)));
            songCreditsFragment.getViewController().D0(mediaEntity, map, iIntValue, null);
        }
        return Unit.f62964a;
    }
}
