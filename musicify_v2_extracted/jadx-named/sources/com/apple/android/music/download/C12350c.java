package com.apple.android.music.download;

import com.apple.android.music.R;
import com.apple.android.music.download.controller.C12357a;

/* JADX INFO: renamed from: com.apple.android.music.download.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12350c extends C12358d.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12358d f44212a;

    public C12350c(C12358d c12358d) {
        this.f44212a = c12358d;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        boolean zM16317m = C12357a.m16317m();
        C12358d c12358d = this.f44212a;
        return (zM16317m || !C12357a.m16316l()) ? c12358d.f44252c.getResources().getString(R.string.resume_all_downloads) : c12358d.f44252c.getResources().getString(R.string.pause_all_downloads);
    }
}
