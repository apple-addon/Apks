package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ConnectPostData extends com.apple.android.music.model.PageModule {
    public boolean hasRecommendations;
    public java.util.List<com.apple.android.music.model.ConnectPost> posts;

    public ConnectPostData(com.apple.android.music.model.ConnectPost r1) {
            r0 = this;
            r0.<init>()
            com.apple.android.music.model.ConnectPost[] r1 = new com.apple.android.music.model.ConnectPost[]{r1}
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.posts = r1
            return
    }

    public ConnectPostData(java.util.List<com.apple.android.music.model.ConnectPost> r1) {
            r0 = this;
            r0.<init>()
            r0.posts = r1
            return
    }

    @Override // com.apple.android.music.model.PageModule, Z6.f
    public int getItemCount() {
            r0 = this;
            java.util.List<com.apple.android.music.model.ConnectPost> r0 = r0.posts
            int r0 = r0.size()
            return r0
    }

    public boolean isHasRecommendations() {
            r0 = this;
            boolean r0 = r0.hasRecommendations
            return r0
    }

    public void setHasRecommendations(boolean r1) {
            r0 = this;
            r0.hasRecommendations = r1
            return
    }
}
