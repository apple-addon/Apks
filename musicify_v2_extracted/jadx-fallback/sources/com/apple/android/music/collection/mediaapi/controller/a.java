package com.apple.android.music.collection.mediaapi.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.apple.android.music.model.BaseCollectionItemView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.AlbumPageController f38568a;

    public a(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1) {
            r0 = this;
            r0.f38568a = r1
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getTitle() {
            r1 = this;
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1 = r1.f38568a
            e.i r1 = com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getContext$p(r1)
            r0 = 2132019682(0x7f1409e2, float:1.9677706E38)
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }
}
