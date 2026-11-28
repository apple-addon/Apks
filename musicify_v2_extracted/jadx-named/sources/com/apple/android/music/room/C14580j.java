package com.apple.android.music.room;

import com.airbnb.epoxy.C10438o;
import com.airbnb.epoxy.InterfaceC10413c0;
import com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.room.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14580j implements InterfaceC10413c0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PaginatedPathRoomEpoxyController f49999a;

    public C14580j(PaginatedPathRoomEpoxyController paginatedPathRoomEpoxyController) {
        this.f49999a = paginatedPathRoomEpoxyController;
    }

    @Override // com.airbnb.epoxy.InterfaceC10413c0
    /* JADX INFO: renamed from: a */
    public final void mo14940a(C10438o result) {
        C19981l.m26525g(result, "result");
        PaginatedPathRoomEpoxyController paginatedPathRoomEpoxyController = this.f49999a;
        paginatedPathRoomEpoxyController.removeModelBuildListener(this);
        paginatedPathRoomEpoxyController.requestModelsVisibilityCheck();
    }
}
