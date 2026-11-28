package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ProfilePageData {
    public java.util.Map<java.lang.String, java.lang.Boolean> contentExtras;
    public com.apple.android.music.model.PageModule pageModule;
    public java.util.Map<java.lang.String, com.apple.android.music.model.SocialProfileStatus> profileFollowMap;

    public ProfilePageData(com.apple.android.music.model.PageModule r1, java.util.Map<java.lang.String, com.apple.android.music.model.SocialProfileStatus> r2, java.util.Map<java.lang.String, java.lang.Boolean> r3) {
            r0 = this;
            r0.<init>()
            r0.pageModule = r1
            r0.profileFollowMap = r2
            r0.contentExtras = r3
            return
    }
}
