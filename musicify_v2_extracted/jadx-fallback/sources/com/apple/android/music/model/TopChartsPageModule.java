package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TopChartsPageModule extends com.apple.android.music.model.PageModule {
    private java.lang.String shortTitle;

    public TopChartsPageModule() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.String getShortTitle() {
            r0 = this;
            java.lang.String r0 = r0.shortTitle
            return r0
    }

    @Override // com.apple.android.music.model.PageModule, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r1 = this;
            java.lang.String r0 = r1.shortTitle
            if (r0 == 0) goto Ld
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld
            java.lang.String r1 = r1.shortTitle
            return r1
        Ld:
            java.lang.String r1 = super.getTitle()
            return r1
    }

    public void setShortTitle(java.lang.String r1) {
            r0 = this;
            r0.shortTitle = r1
            return
    }
}
