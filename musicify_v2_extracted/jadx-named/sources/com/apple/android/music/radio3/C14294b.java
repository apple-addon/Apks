package com.apple.android.music.radio3;

import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.room2.PathRoomFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p262M9.C3671p;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.radio3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C14294b extends C19980k implements InterfaceC21237p<MediaEntity, Boolean, Unit> {
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(MediaEntity mediaEntity, Boolean bool) {
        MediaEntity p8 = mediaEntity;
        boolean zBooleanValue = bool.booleanValue();
        C19981l.m26525g(p8, "p0");
        RadioFragment radioFragment = (RadioFragment) this.receiver;
        int i10 = RadioFragment.f49574c;
        Context context = radioFragment.getContext();
        if (context != null) {
            Bundle bundle = new Bundle();
            bundle.putString(PathRoomFragment.INTENT_KEY_PATH, p8.getUrl());
            bundle.putBoolean(PathRoomFragment.INTENT_KEY_IS_EXPANDED_DISPLAY_STYLE, zBooleanValue);
            C3671p.m5699p(C0953M.m1666g(radioFragment), R.id.action_compose_path_room, bundle, null, null, 12);
            EnumC13331b.m16921t(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "seeAll", p8.getUrl(), radioFragment.getViewController().m16107y0(p8.getId(), 0, EnumC13331b.ACTION_CONTEXT_BUTTON, "seeAll", null), null);
        }
        return Unit.f64582a;
    }
}
