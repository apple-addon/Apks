package com.apple.android.music.social.fragments;

import android.os.Bundle;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.ttml.javanative.model.LyricsWordVector;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f50266b;

    public /* synthetic */ p(Object obj, int i10) {
        this.f50265a = i10;
        this.f50266b = obj;
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4 = this.f50266b;
        switch (this.f50265a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                List<? extends MediaEntity> entities = (List) obj2;
                ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                kotlin.jvm.internal.l.g(entities, "entities");
                kotlin.jvm.internal.l.g(targetType, "targetType");
                Bundle bundle = new Bundle();
                bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                Unit unit = Unit.f62964a;
                int i10 = SocialProfileFragment.f50066g;
                ((SocialProfileFragment) obj4).onLockupClicked(iIntValue, entities, bundle);
                break;
            default:
                Long l = (Long) obj;
                l.getClass();
                LyricsWordVector bgWords = (LyricsWordVector) obj2;
                Long l10 = (Long) obj3;
                l10.getClass();
                kotlin.jvm.internal.l.g(bgWords, "bgWords");
                ((PlayerLyricsViewFragment.n) obj4).invoke(l, bgWords, l10);
                break;
        }
        return Unit.f62964a;
    }
}
