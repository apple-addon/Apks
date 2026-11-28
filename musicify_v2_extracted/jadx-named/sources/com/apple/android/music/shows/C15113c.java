package com.apple.android.music.shows;

import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ShowsPageModule;
import p524Z6.C8236c;

/* JADX INFO: renamed from: com.apple.android.music.shows.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15113c extends C8236c {

    /* JADX INFO: renamed from: a */
    public final ShowsPageModule f51392a;

    public C15113c(ShowsPageModule showsPageModule) {
        this.f51392a = showsPageModule;
    }

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f51392a.getItemAtIndex(i10);
    }

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return this.f51392a.getItemCount();
    }
}
