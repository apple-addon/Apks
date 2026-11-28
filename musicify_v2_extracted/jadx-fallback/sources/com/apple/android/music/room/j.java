package com.apple.android.music.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements com.airbnb.epoxy.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController f48638a;

    public j(com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController r1) {
            r0 = this;
            r0.<init>()
            r0.f48638a = r1
            return
    }

    @Override // com.airbnb.epoxy.c0
    public final void a(com.airbnb.epoxy.C3238o r2) {
            r1 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController r2 = r1.f48638a
            r2.removeModelBuildListener(r1)
            r2.requestModelsVisibilityCheck()
            return
    }
}
