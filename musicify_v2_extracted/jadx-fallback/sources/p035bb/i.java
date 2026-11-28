package p035bb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends androidx.lifecycle.e0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.os.Bundle f35613e;

    public i(android.os.Bundle r2) {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            r1.<init>(r0)
            r1.f35613e = r2
            return
    }

    @Override // androidx.lifecycle.e0.a, androidx.lifecycle.e0.d, androidx.lifecycle.e0.c
    public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r4) {
            r3 = this;
            r4 = 1
            android.os.Bundle r0 = r3.f35613e
            if (r0 == 0) goto L10
            java.lang.String r1 = "intent_key_open_share_play_dialog_path"
            boolean r1 = r0.containsKey(r1)
            if (r1 != r4) goto L10
            java.lang.Class<com.apple.android.music.shareplay.SharePlayJoinSessionModel> r4 = com.apple.android.music.shareplay.SharePlayJoinSessionModel.class
            goto L5b
        L10:
            if (r0 == 0) goto L1d
            java.lang.String r1 = "intent_key_edit_profile"
            boolean r1 = r0.containsKey(r1)
            if (r1 != r4) goto L1d
            java.lang.Class<com.apple.android.music.social.lightidentity.EditProfileModel> r4 = com.apple.android.music.social.lightidentity.EditProfileModel.class
            goto L5b
        L1d:
            java.lang.Class<com.apple.android.music.social.lightidentity.JoinSocialSessionModel> r4 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.class
            if (r0 == 0) goto L5b
            java.lang.String r1 = "collab_upsell_type"
            java.lang.String r0 = r0.getString(r1)
            if (r0 == 0) goto L5b
            int r1 = r0.hashCode()
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel> r2 = com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.class
            switch(r1) {
                case -1397811245: goto L53;
                case -1362400369: goto L47;
                case 1159299616: goto L3c;
                case 2092408404: goto L33;
                default: goto L32;
            }
        L32:
            goto L5b
        L33:
            java.lang.String r1 = "JOIN_UPSELL_CLOSEINVITATION"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L45
            goto L5b
        L3c:
            java.lang.String r1 = "JOIN_UPSELL_OPENINVITATION"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L45
            goto L5b
        L45:
            r4 = r2
            goto L5b
        L47:
            java.lang.String r1 = "APPROVE_COLLAB_REQUEST"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L50
            goto L5b
        L50:
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel> r4 = com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel.class
            goto L5b
        L53:
            java.lang.String r1 = "INVITATION_UPSELL"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L45
        L5b:
            androidx.lifecycle.b0 r3 = super.a(r4)
            return r3
    }
}
