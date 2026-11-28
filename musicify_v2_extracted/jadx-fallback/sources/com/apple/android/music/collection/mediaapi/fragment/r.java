package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39273b;

    public /* synthetic */ r(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39272a = r2
            r0.f39273b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            java.lang.Object r0 = r3.f39273b
            int r3 = r3.f39272a
            switch(r3) {
                case 0: goto Ld;
                default: goto L7;
            }
        L7:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.c0(r0, r4)
            return
        Ld:
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel$b r3 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.Companion
            r3.getClass()
            java.lang.String r3 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getKEY_UPSELL_API_RESULT$cp()
            com.apple.android.music.collection.mediaapi.fragment.ApproveCollabUpsellFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.ApproveCollabUpsellFragment) r0
            android.os.Bundle r4 = r0.getArguments()
            kotlin.jvm.internal.l.d(r4)
            java.lang.String r1 = "action_approve_collaborator"
            r2 = 1
            r4.putBoolean(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel r1 = r0.f38658h
            if (r1 == 0) goto L2e
            java.lang.String r1 = r1.getInviteeSocialProfileId()
            goto L2f
        L2e:
            r1 = 0
        L2f:
            java.lang.String r2 = "key_profile_id"
            r4.putString(r2, r1)
            com.apple.android.music.utils.ExtensionsKt.w(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            p221k8.V.d(r4, r0, r3)
            return
    }
}
