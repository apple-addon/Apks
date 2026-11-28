package com.apple.android.music.model;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ConnectPostData extends PageModule {
    public boolean hasRecommendations;
    public List<ConnectPost> posts;

    public ConnectPostData(List<ConnectPost> list) {
        this.posts = list;
    }

    @Override // com.apple.android.music.model.PageModule, p524Z6.InterfaceC8239f
    public int getItemCount() {
        return this.posts.size();
    }

    public boolean isHasRecommendations() {
        return this.hasRecommendations;
    }

    public void setHasRecommendations(boolean z10) {
        this.hasRecommendations = z10;
    }

    public ConnectPostData(ConnectPost connectPost) {
        this.posts = Arrays.asList(connectPost);
    }
}
