package com.apple.android.music.social.fragments;

import android.os.Bundle;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.ttml.javanative.model.LyricsWordVector;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15209p implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f51636a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f51637b;

    public /* synthetic */ C15209p(Object obj, int i10) {
        this.f51636a = i10;
        this.f51637b = obj;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4 = this.f51637b;
        switch (this.f51636a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                List<? extends MediaEntity> entities = (List) obj2;
                ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                C19981l.m26525g(entities, "entities");
                C19981l.m26525g(targetType, "targetType");
                Bundle bundle = new Bundle();
                bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                Unit unit = Unit.f64582a;
                int i10 = SocialProfileFragment.f51437g;
                ((SocialProfileFragment) obj4).onLockupClicked(iIntValue, entities, bundle);
                break;
            default:
                Long l = (Long) obj;
                l.getClass();
                LyricsWordVector bgWords = (LyricsWordVector) obj2;
                Long l10 = (Long) obj3;
                l10.getClass();
                C19981l.m26525g(bgWords, "bgWords");
                ((PlayerLyricsViewFragment.C13720n) obj4).invoke(l, bgWords, l10);
                break;
        }
        return Unit.f64582a;
    }
}
