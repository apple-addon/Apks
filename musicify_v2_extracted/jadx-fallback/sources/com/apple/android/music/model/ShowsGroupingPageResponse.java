package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ShowsGroupingPageResponse extends com.apple.android.music.model.GroupingPageResponse {
    public ShowsGroupingPageResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.GroupingPageResponse, com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Collection<java.lang.String> getItemIds() {
            r3 = this;
            java.util.Collection r0 = super.getItemIds()
            com.apple.android.music.model.GroupingPageData r1 = r3.getPageData()
            java.lang.String r1 = r1.getId()
            if (r1 == 0) goto L11
            r0.add(r1)
        L11:
            com.apple.android.music.model.GroupingPageData r1 = r3.getPageData()
            java.util.List r1 = r1.getMusicArtists()
            if (r1 == 0) goto L24
            int r2 = r1.size()
            if (r2 <= 0) goto L24
            r0.addAll(r1)
        L24:
            com.apple.android.music.model.GroupingPageData r1 = r3.getPageData()
            java.util.List r1 = r1.getOtherEpisodes()
            if (r1 == 0) goto L37
            int r2 = r1.size()
            if (r2 <= 0) goto L37
            r0.addAll(r1)
        L37:
            com.apple.android.music.model.GroupingPageData r3 = r3.getPageData()
            java.util.List r3 = r3.getXmerchAdamIds()
            if (r3 == 0) goto L4a
            int r1 = r3.size()
            if (r1 <= 0) goto L4a
            r0.addAll(r3)
        L4a:
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForEpisodeInfo() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForMoviesInfo() {
            r0 = this;
            r0 = 1
            return r0
    }
}
