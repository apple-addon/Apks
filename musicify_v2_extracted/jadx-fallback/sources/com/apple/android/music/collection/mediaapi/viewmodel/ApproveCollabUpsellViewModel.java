package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u0004\u0018\u00010\u0004*\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0012\u001a\u00020\u00042\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u0015J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010%\u001a\u0004\b'\u0010\u0015\"\u0004\b(\u0010\bR$\u0010)\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\bR$\u0010,\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010%\u001a\u0004\b-\u0010\u0015\"\u0004\b.\u0010\bR\"\u0010/\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010%\u001a\u0004\b0\u0010\u0015\"\u0004\b1\u0010\bR\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\"\u00105\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u0010#\"\u0004\b8\u00109R$\u0010;\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020!0A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;", "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;", "<init>", "()V", "", "url", "", "getInviteeSocialProfile", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "resolveInviteeUrl", "(Landroid/os/Bundle;)Ljava/lang/String;", "bundle", "", "", "parseArguments", "(Landroid/os/Bundle;)Ljava/util/Map;", "dataInfo", "getUpsellTitle", "(Ljava/util/Map;)Ljava/lang/String;", "getUpsellMessage", "()Ljava/lang/String;", "getUpsellButtonLabel", "getUpsellWarningMessage", "getLoaderDisplayText", "", "getUpsellTopImage", "()I", "socialProfileName", "socialProfileId", "proceedWithSession", "(Ljava/lang/String;Ljava/lang/String;)V", "getUpsellHeader", "", "checkForSelfIdentity", "()Z", "TAG", "Ljava/lang/String;", "getTAG", "getUrl", "setUrl", "title", "getTitle", "setTitle", "message", "getMessage", "setMessage", "inviteeSocialProfileId", "getInviteeSocialProfileId", "setInviteeSocialProfileId", "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;", "upsellType", "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;", "hasProfile", "Z", "getHasProfile", "setHasProfile", "(Z)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "collaborator", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getCollaborator", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setCollaborator", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroidx/lifecycle/MutableLiveData;", "refreshLiveData", "Landroidx/lifecycle/MutableLiveData;", "getRefreshLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApproveCollabUpsellViewModel extends com.apple.android.music.social.lightidentity.JoinSocialSessionModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel.a Companion = null;
    private static final java.util.List<java.lang.String> URL_ARGUMENT_KEYS = null;
    private final java.lang.String TAG;
    private com.apple.android.music.mediaapi.models.MediaEntity collaborator;
    private boolean hasProfile;
    private java.lang.String inviteeSocialProfileId;
    private java.lang.String message;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> refreshLiveData;
    private java.lang.String title;
    private com.apple.android.music.collection.mediaapi.viewmodel.f upsellType;
    private java.lang.String url;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel$getInviteeSocialProfile$1", f = "ApproveCollabUpsellViewModel.kt", l = {36}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel f39390b;

        public b(com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel.b> r2) {
                r0 = this;
                r0.f39390b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel$b r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel$b
                com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel r0 = r0.f39390b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel$b r0 = (com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39389a
                com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel r2 = r4.f39390b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L2d
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                Xa.h$a r5 = Xa.h.f26124a
                java.lang.String r1 = r2.getInviteeSocialProfileId()
                java.util.List r1 = Bd.c.l(r1)
                r4.f39389a = r3
                java.io.Serializable r5 = r5.a(r1, r4)
                if (r5 != r0) goto L2d
                return r0
            L2d:
                java.util.Map r5 = (java.util.Map) r5
                java.lang.String r4 = r2.getInviteeSocialProfileId()
                java.lang.Object r4 = r5.get(r4)
                boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.SocialProfile
                if (r5 == 0) goto L3e
                com.apple.android.music.mediaapi.models.SocialProfile r4 = (com.apple.android.music.mediaapi.models.SocialProfile) r4
                goto L3f
            L3e:
                r4 = 0
            L3f:
                r2.setSocialProfile(r4)
                r2.getTAG()
                com.apple.android.music.mediaapi.models.SocialProfile r4 = r2.getSocialProfile()
                if (r4 == 0) goto L4e
                r4.getTitle()
            L4e:
                com.apple.android.music.mediaapi.models.SocialProfile r4 = r2.getSocialProfile()
                if (r4 == 0) goto L63
                com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
                if (r4 == 0) goto L63
                com.apple.android.music.mediaapi.models.internals.Artwork r4 = r4.getArtwork()
                if (r4 == 0) goto L63
                r4.getUrl()
            L63:
                androidx.lifecycle.MutableLiveData r4 = r2.getRefreshLiveData()
                java.lang.Boolean r5 = java.lang.Boolean.TRUE
                r4.postValue(r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel$a r0 = new com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel$a
            r0.<init>()
            com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel.Companion = r0
            java.lang.String r0 = "url"
            java.lang.String r1 = "content_uri"
            java.lang.String r2 = "notificationUrl"
            java.lang.String r3 = "collab_url"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r0, r1}
            java.util.List r0 = p042bi.o.t(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel.URL_ARGUMENT_KEYS = r0
            return
    }

    public ApproveCollabUpsellViewModel() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "ApproveCollabUpsellViewModel"
            r1.TAG = r0
            java.lang.String r0 = ""
            r1.inviteeSocialProfileId = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.refreshLiveData = r0
            return
    }

    private final void getInviteeSocialProfile(java.lang.String r3) {
            r2 = this;
            if (r3 == 0) goto L26
            android.net.Uri r3 = android.net.Uri.parse(r3)
            java.lang.String r0 = "p"
            java.lang.String r3 = r3.getQueryParameter(r0)
            if (r3 != 0) goto L10
            java.lang.String r3 = ""
        L10:
            r2.inviteeSocialProfileId = r3
            int r3 = r3.length()
            if (r3 <= 0) goto L26
            u3.a r3 = androidx.lifecycle.c0.a(r2)
            com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel$b r0 = new com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel$b
            r1 = 0
            r0.<init>(r2, r1)
            r2 = 3
            Nj.C1699g.c(r3, r1, r1, r0, r2)
        L26:
            return
    }

    private final java.lang.String resolveInviteeUrl(android.os.Bundle r5) {
            r4 = this;
            java.util.List<java.lang.String> r4 = com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel.URL_ARGUMENT_KEYS
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L8:
            boolean r0 = r4.hasNext()
            r1 = 0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r4.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r5.getString(r0)
            if (r0 == 0) goto L28
            android.net.Uri r2 = android.net.Uri.parse(r0)
            java.lang.String r3 = "p"
            java.lang.String r2 = r2.getQueryParameter(r3)
            if (r2 == 0) goto L28
            r1 = r0
        L28:
            if (r1 == 0) goto L8
        L2a:
            return r1
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public boolean checkForSelfIdentity() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getCollaborator() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.collaborator
            return r0
    }

    public final boolean getHasProfile() {
            r0 = this;
            boolean r0 = r0.hasProfile
            return r0
    }

    public final java.lang.String getInviteeSocialProfileId() {
            r0 = this;
            java.lang.String r0 = r0.inviteeSocialProfileId
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getLoaderDisplayText() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    public final java.lang.String getMessage() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getRefreshLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.refreshLiveData
            return r0
    }

    public final java.lang.String getTAG() {
            r0 = this;
            java.lang.String r0 = r0.TAG
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellButtonLabel() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellHeader() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellMessage() {
            r1 = this;
            java.lang.String r1 = r1.message
            if (r1 != 0) goto Lf
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            r1 = 2132017955(0x7f140323, float:1.9674203E38)
            java.lang.String r0 = "getString(...)"
            java.lang.String r1 = J3.r.e(r1, r0)
        Lf:
            return r1
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellTitle(java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.String r2 = r1.title
            if (r2 != 0) goto L29
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.mediaapi.models.SocialProfile r1 = r1.getSocialProfile()
            if (r1 == 0) goto L16
            java.lang.String r1 = r1.getTitle()
            if (r1 != 0) goto L18
        L16:
            java.lang.String r1 = ""
        L18:
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r0 = 2132017957(0x7f140325, float:1.9674207E38)
            java.lang.String r1 = r2.getString(r0, r1)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
        L29:
            return r2
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public int getUpsellTopImage() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellWarningMessage() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.util.Map<java.lang.String, java.lang.Object> parseArguments(android.os.Bundle r3) {
            r2 = this;
            if (r3 == 0) goto L10
            java.lang.String r0 = "collab_upsell_type"
            java.lang.String r0 = r3.getString(r0)
            if (r0 == 0) goto L10
            com.apple.android.music.collection.mediaapi.viewmodel.f r0 = com.apple.android.music.collection.mediaapi.viewmodel.f.valueOf(r0)
            r2.upsellType = r0
        L10:
            r0 = 0
            if (r3 == 0) goto L1a
            java.lang.String r1 = "notificationTitle"
            java.lang.String r1 = r3.getString(r1)
            goto L1b
        L1a:
            r1 = r0
        L1b:
            r2.title = r1
            if (r3 == 0) goto L26
            java.lang.String r1 = "notificationText"
            java.lang.String r1 = r3.getString(r1)
            goto L27
        L26:
            r1 = r0
        L27:
            r2.message = r1
            if (r3 == 0) goto L30
            java.lang.String r3 = r2.resolveInviteeUrl(r3)
            goto L31
        L30:
            r3 = r0
        L31:
            r2.url = r3
            r2.getInviteeSocialProfile(r3)
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public void proceedWithSession(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            return
    }

    public final void setCollaborator(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.collaborator = r1
            return
    }

    public final void setHasProfile(boolean r1) {
            r0 = this;
            r0.hasProfile = r1
            return
    }

    public final void setInviteeSocialProfileId(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.inviteeSocialProfileId = r2
            return
    }

    public final void setMessage(java.lang.String r1) {
            r0 = this;
            r0.message = r1
            return
    }

    public final void setTitle(java.lang.String r1) {
            r0 = this;
            r0.title = r1
            return
    }

    public final void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }
}
