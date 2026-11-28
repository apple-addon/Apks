package com.apple.android.music.shows;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends Z6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.model.ShowsPageModule f50021a;

    public c(com.apple.android.music.model.ShowsPageModule r1) {
            r0 = this;
            r0.<init>()
            r0.f50021a = r1
            return
    }

    @Override // Z6.c, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            com.apple.android.music.model.ShowsPageModule r0 = r0.f50021a
            com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r1)
            return r0
    }

    @Override // Z6.c, Z6.f
    public final int getItemCount() {
            r0 = this;
            com.apple.android.music.model.ShowsPageModule r0 = r0.f50021a
            int r0 = r0.getItemCount()
            return r0
    }
}
