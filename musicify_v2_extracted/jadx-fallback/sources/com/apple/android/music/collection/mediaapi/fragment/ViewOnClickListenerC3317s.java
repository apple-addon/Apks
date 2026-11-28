package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3317s implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39280b;

    public /* synthetic */ ViewOnClickListenerC3317s(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39279a = r2
            r0.f39280b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            java.lang.Object r4 = r3.f39280b
            int r3 = r3.f39279a
            switch(r3) {
                case 0: goto L11;
                default: goto L7;
            }
        L7:
            com.apple.android.music.player.viewmodel.EmojiBar r4 = (com.apple.android.music.player.viewmodel.EmojiBar) r4
            androidx.lifecycle.MutableLiveData<java.lang.String> r3 = r4.f47113h
            java.lang.String r4 = "MORE_EMOJIS_ICON"
            r3.postValue(r4)
            return
        L11:
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel$b r3 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.Companion
            r3.getClass()
            java.lang.String r3 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getKEY_UPSELL_API_RESULT$cp()
            com.apple.android.music.collection.mediaapi.fragment.ApproveCollabUpsellFragment r4 = (com.apple.android.music.collection.mediaapi.fragment.ApproveCollabUpsellFragment) r4
            android.os.Bundle r0 = r4.getArguments()
            kotlin.jvm.internal.l.d(r0)
            java.lang.String r1 = "action_approve_collaborator"
            r2 = 0
            r0.putBoolean(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel r1 = r4.f38658h
            if (r1 == 0) goto L32
            java.lang.String r1 = r1.getInviteeSocialProfileId()
            goto L33
        L32:
            r1 = 0
        L33:
            java.lang.String r2 = "key_profile_id"
            r0.putString(r2, r1)
            com.apple.android.music.utils.ExtensionsKt.w(r4)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            p221k8.V.d(r0, r4, r3)
            return
    }
}
