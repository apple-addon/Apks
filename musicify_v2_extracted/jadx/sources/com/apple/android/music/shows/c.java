package com.apple.android.music.shows;

import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ShowsPageModule;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends Z6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ShowsPageModule f50021a;

    public c(ShowsPageModule showsPageModule) {
        this.f50021a = showsPageModule;
    }

    @Override // Z6.c, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f50021a.getItemAtIndex(i10);
    }

    @Override // Z6.c, Z6.f
    public final int getItemCount() {
        return this.f50021a.getItemCount();
    }
}
