package com.apple.android.music.connect.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public class ConnectPostDetailViewModel extends androidx.lifecycle.AndroidViewModel {
    com.apple.android.music.model.ConnectPost connectPost;

    public ConnectPostDetailViewModel(android.app.Application r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public com.apple.android.music.model.ConnectPost getConnectPost() {
            r0 = this;
            com.apple.android.music.model.ConnectPost r0 = r0.connectPost
            return r0
    }

    public void setConnectPost(com.apple.android.music.model.ConnectPost r1) {
            r0 = this;
            r0.connectPost = r1
            return
    }
}
