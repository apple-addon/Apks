package com.apple.android.music.room;

import com.airbnb.epoxy.C3238o;
import com.airbnb.epoxy.c0;
import com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaginatedPathRoomEpoxyController f48638a;

    public j(PaginatedPathRoomEpoxyController paginatedPathRoomEpoxyController) {
        this.f48638a = paginatedPathRoomEpoxyController;
    }

    @Override // com.airbnb.epoxy.c0
    public final void a(C3238o result) {
        kotlin.jvm.internal.l.g(result, "result");
        PaginatedPathRoomEpoxyController paginatedPathRoomEpoxyController = this.f48638a;
        paginatedPathRoomEpoxyController.removeModelBuildListener(this);
        paginatedPathRoomEpoxyController.requestModelsVisibilityCheck();
    }
}
