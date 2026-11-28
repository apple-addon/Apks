package com.apple.android.music.download;

import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f43002a;

    public c(d dVar) {
        this.f43002a = dVar;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        boolean zM = com.apple.android.music.download.controller.a.m();
        d dVar = this.f43002a;
        return (zM || !com.apple.android.music.download.controller.a.l()) ? dVar.f43041c.getResources().getString(R.string.resume_all_downloads) : dVar.f43041c.getResources().getString(R.string.pause_all_downloads);
    }
}
