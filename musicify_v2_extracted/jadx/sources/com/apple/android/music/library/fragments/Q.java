package com.apple.android.music.library.fragments;

import android.content.Context;
import com.apple.android.music.common.actionsheet.C3413e;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q implements p308oi.l<MediaEntity, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryPinsFragment f43958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f43959b;

    public Q(LibraryPinsFragment libraryPinsFragment, Context context) {
        this.f43958a = libraryPinsFragment;
        this.f43959b = context;
    }

    @Override // p308oi.l
    public final Unit invoke(MediaEntity mediaEntity) {
        MediaEntity unpinItem = mediaEntity;
        kotlin.jvm.internal.l.g(unpinItem, "unpinItem");
        int i10 = LibraryPinsFragment.f43875Q;
        this.f43958a.A1(unpinItem);
        com.apple.android.music.metrics.b.u(this.f43959b, ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.UNPIN, unpinItem.getId(), null, null, C3413e.x0(unpinItem.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
        return Unit.f62964a;
    }
}
