package com.apple.android.music.library.fragments;

import android.content.Context;
import com.apple.android.music.common.actionsheet.C11663e;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.EnumC13331b;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12728Q implements InterfaceC21233l<MediaEntity, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryPinsFragment f45184a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f45185b;

    public C12728Q(LibraryPinsFragment libraryPinsFragment, Context context) {
        this.f45184a = libraryPinsFragment;
        this.f45185b = context;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(MediaEntity mediaEntity) {
        MediaEntity unpinItem = mediaEntity;
        C19981l.m26525g(unpinItem, "unpinItem");
        int i10 = LibraryPinsFragment.f45101Q;
        this.f45184a.m16513A1(unpinItem);
        EnumC13331b.m16922u(this.f45185b, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.UNPIN, unpinItem.getId(), null, null, C11663e.m15923x0(unpinItem.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
        return Unit.f64582a;
    }
}
