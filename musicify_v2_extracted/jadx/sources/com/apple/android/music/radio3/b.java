package com.apple.android.music.radio3;

import E1.M;
import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room2.PathRoomFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b extends C5267k implements p<MediaEntity, Boolean, Unit> {
    @Override // p308oi.p
    public final Unit invoke(MediaEntity mediaEntity, Boolean bool) {
        MediaEntity p8 = mediaEntity;
        boolean zBooleanValue = bool.booleanValue();
        l.g(p8, "p0");
        RadioFragment radioFragment = (RadioFragment) this.receiver;
        int i10 = RadioFragment.f48273c;
        Context context = radioFragment.getContext();
        if (context != null) {
            Bundle bundle = new Bundle();
            bundle.putString(PathRoomFragment.INTENT_KEY_PATH, p8.getUrl());
            bundle.putBoolean(PathRoomFragment.INTENT_KEY_IS_EXPANDED_DISPLAY_STYLE, zBooleanValue);
            M9.p.p(M.g(radioFragment), R.id.action_compose_path_room, bundle, null, null, 12);
            com.apple.android.music.metrics.b.t(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "seeAll", p8.getUrl(), radioFragment.getViewController().y0(p8.getId(), 0, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON, "seeAll", null), null);
        }
        return Unit.f62964a;
    }
}
