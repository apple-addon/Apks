package com.apple.android.music.songcredits2;

import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p693ib.InterfaceC19134b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.songcredits2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15314b extends C19980k implements InterfaceC21237p<InterfaceC19134b.c, Integer, Unit> {
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC19134b.c cVar, Integer num) {
        InterfaceC19134b.c p8 = cVar;
        int iIntValue = num.intValue();
        C19981l.m26525g(p8, "p0");
        SongCreditsFragment songCreditsFragment = (SongCreditsFragment) this.receiver;
        int i10 = SongCreditsFragment.f51896d;
        songCreditsFragment.getClass();
        MediaEntity mediaEntity = p8.f61323b;
        if (mediaEntity != null) {
            HashMap map = new HashMap();
            map.put(Integer.valueOf(R.id.metrics_target_type), ClickEvent.ClickTargetType.button);
            map.put(Integer.valueOf(R.id.metrics_position_index), Integer.valueOf(iIntValue));
            map.put(Integer.valueOf(R.id.nav_controller_view_tag), new WeakReference(C0953M.m1666g(songCreditsFragment)));
            songCreditsFragment.getViewController().m16105D0(mediaEntity, map, iIntValue, null);
        }
        return Unit.f64582a;
    }
}
