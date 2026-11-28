package com.apple.android.music.shareplay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ%\u0010\f\u001a\u00020\u00072\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\u00172\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u000fJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u000fR$\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/apple/android/music/shareplay/SharePlayJoinSessionModel;", "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", "", "", "parseArguments", "(Landroid/os/Bundle;)Ljava/util/Map;", "dataInfo", "getUpsellTitle", "(Ljava/util/Map;)Ljava/lang/String;", "getUpsellMessage", "()Ljava/lang/String;", "getUpsellButtonLabel", "getUpsellWarningMessage", "", "getUpsellTopImage", "()I", "socialProfileName", "socialProfileId", "", "proceedWithSession", "(Ljava/lang/String;Ljava/lang/String;)V", "getUpsellHeader", "getLoaderDisplayText", "hostInfo", "Ljava/util/Map;", "entryUrl", "Ljava/lang/String;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharePlayJoinSessionModel extends com.apple.android.music.social.lightidentity.JoinSocialSessionModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.shareplay.SharePlayJoinSessionModel.a Companion = null;
    private static final java.lang.String TAG = "SharePlayJoinSessionModel";
    private java.lang.String entryUrl;
    private java.util.Map<java.lang.String, ? extends java.lang.Object> hostInfo;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.shareplay.SharePlayJoinSessionModel$a r0 = new com.apple.android.music.shareplay.SharePlayJoinSessionModel$a
            r0.<init>()
            com.apple.android.music.shareplay.SharePlayJoinSessionModel.Companion = r0
            return
    }

    public SharePlayJoinSessionModel() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.shareplay.SharePlayJoinSessionModel.TAG
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getLoaderDisplayText() {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            r1 = 2132019638(0x7f1409b6, float:1.9677617E38)
            java.lang.String r0 = "getString(...)"
            java.lang.String r1 = J3.r.e(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellButtonLabel() {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            r1 = 2132019643(0x7f1409bb, float:1.9677627E38)
            java.lang.String r0 = "getString(...)"
            java.lang.String r1 = J3.r.e(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellHeader() {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            r1 = 2132019646(0x7f1409be, float:1.9677633E38)
            java.lang.String r0 = "getString(...)"
            java.lang.String r1 = J3.r.e(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellMessage() {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            r1 = 2132019644(0x7f1409bc, float:1.9677629E38)
            java.lang.String r0 = "getString(...)"
            java.lang.String r1 = J3.r.e(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellTitle(java.util.Map<java.lang.String, ? extends java.lang.Object> r7) {
            r6 = this;
            java.lang.String r6 = ""
            if (r7 == 0) goto L96
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto Lc
            goto L96
        Lc:
            java.lang.String r0 = "HOST_DISPLAY_NAME"
            java.lang.Object r0 = r7.get(r0)
            r1 = 0
            if (r0 == 0) goto L1a
            java.lang.String r0 = r0.toString()
            goto L1b
        L1a:
            r0 = r1
        L1b:
            if (r0 != 0) goto L1e
            r0 = r6
        L1e:
            java.lang.String r2 = "ROUTE_TYPE"
            java.lang.Object r7 = r7.get(r2)
            if (r7 == 0) goto L2a
            java.lang.String r1 = r7.toString()
        L2a:
            if (r1 != 0) goto L2d
            r1 = r6
        L2d:
            com.apple.android.music.AppleMusicApplication r7 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r7 = com.apple.android.music.AppleMusicApplication.a.a()
            r2 = 2132019649(0x7f1409c1, float:1.9677639E38)
            xc.a r1 = p477xc.a.valueOf(r1)     // Catch: java.lang.Exception -> L89
            int r1 = r1.a()     // Catch: java.lang.Exception -> L89
            android.content.res.Resources r3 = r7.getResources()     // Catch: java.lang.Exception -> L89
            r4 = 2130903085(0x7f03002d, float:1.7412978E38)
            int[] r3 = r3.getIntArray(r4)     // Catch: java.lang.Exception -> L89
            java.lang.String r4 = "getIntArray(...)"
            kotlin.jvm.internal.l.f(r3, r4)     // Catch: java.lang.Exception -> L89
            android.content.res.Resources r4 = r7.getResources()     // Catch: java.lang.Exception -> L89
            r5 = 2130903084(0x7f03002c, float:1.7412976E38)
            java.lang.String[] r4 = r4.getStringArray(r5)     // Catch: java.lang.Exception -> L89
            java.lang.String r5 = "getStringArray(...)"
            kotlin.jvm.internal.l.f(r4, r5)     // Catch: java.lang.Exception -> L89
            int r1 = p042bi.n.X(r1, r3)     // Catch: java.lang.Exception -> L89
            r1 = r4[r1]     // Catch: java.lang.Exception -> L89
            if (r1 != 0) goto L67
            goto L68
        L67:
            r6 = r1
        L68:
            int r1 = r6.length()     // Catch: java.lang.Exception -> L89
            if (r1 <= 0) goto L7d
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r6}     // Catch: java.lang.Exception -> L89
            r1 = 2132019648(0x7f1409c0, float:1.9677637E38)
            java.lang.String r6 = r7.getString(r1, r6)     // Catch: java.lang.Exception -> L89
            kotlin.jvm.internal.l.d(r6)     // Catch: java.lang.Exception -> L89
            return r6
        L7d:
            java.lang.Object[] r6 = new java.lang.Object[]{r0}     // Catch: java.lang.Exception -> L89
            java.lang.String r6 = r7.getString(r2, r6)     // Catch: java.lang.Exception -> L89
            kotlin.jvm.internal.l.d(r6)     // Catch: java.lang.Exception -> L89
            return r6
        L89:
            java.lang.Object[] r6 = new java.lang.Object[]{r0}
            java.lang.String r6 = r7.getString(r2, r6)
            java.lang.String r7 = "getString(...)"
            kotlin.jvm.internal.l.f(r6, r7)
        L96:
            return r6
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public int getUpsellTopImage() {
            r0 = this;
            r0 = 2131232634(0x7f08077a, float:1.8081383E38)
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellWarningMessage() {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            r1 = 2132019647(0x7f1409bf, float:1.9677635E38)
            java.lang.String r0 = "getString(...)"
            java.lang.String r1 = J3.r.e(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.util.Map<java.lang.String, java.lang.Object> parseArguments(android.os.Bundle r6) {
            r5 = this;
            r0 = 0
            if (r6 == 0) goto La
            java.lang.String r1 = "intent_key_open_share_play_dialog_path"
            java.lang.String r1 = r6.getString(r1)
            goto Lb
        La:
            r1 = r0
        Lb:
            if (r6 == 0) goto L14
            java.lang.String r2 = "intent_key_open_share_entry_url"
            java.lang.String r6 = r6.getString(r2)
            goto L15
        L14:
            r6 = r0
        L15:
            r5.entryUrl = r6
            if (r1 == 0) goto Lc6
            int r6 = r1.length()
            if (r6 != 0) goto L21
            r6 = r0
            goto L9b
        L21:
            r6 = 8
            byte[] r6 = android.util.Base64.decode(r1, r6)
            java.lang.String r1 = new java.lang.String
            kotlin.jvm.internal.l.d(r6)
            java.nio.charset.Charset r2 = Gj.C1150b.f5517b
            r1.<init>(r6, r2)
            com.apple.android.svgroupactivities.generated.InvitationDataOuterClass$InvitationData r6 = com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationData.parseFrom(r6)
            java.util.Objects.toString(r6)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            com.apple.android.svgroupactivities.generated.InvitationDataOuterClass$HostConnectionInfo r2 = r6.getHostConnectionInfo()
            java.lang.String r2 = r2.getHandle()
            java.lang.String r3 = "HANDLE"
            org.json.JSONObject r1 = r1.put(r3, r2)
            java.lang.String r2 = "HOST_DISPLAY_NAME"
            java.lang.String r3 = r6.getDisplayName()
            org.json.JSONObject r1 = r1.put(r2, r3)
            java.lang.String r2 = "SOURCE_PROVIDER_NAME"
            java.lang.String r3 = r6.getDisplayName()
            org.json.JSONObject r1 = r1.put(r2, r3)
            com.google.protobuf.h r2 = r6.getInvitationID()
            byte[] r2 = r2.A()
            r3 = 2
            java.lang.String r2 = android.util.Base64.encodeToString(r2, r3)
            java.lang.String r4 = "INVITATION_ID"
            org.json.JSONObject r1 = r1.put(r4, r2)
            com.google.protobuf.h r2 = r6.getUserInfo()
            r4 = 0
            byte r2 = r2.d(r4)
            com.apple.android.svgroupactivities.generated.MRGroupSessions$GroupSessionRouteType r2 = com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionRouteType.forNumber(r2)
            java.lang.String r4 = "ROUTE_TYPE"
            org.json.JSONObject r1 = r1.put(r4, r2)
            com.apple.android.svgroupactivities.generated.InvitationDataOuterClass$HostConnectionInfo r6 = r6.getHostConnectionInfo()
            com.google.protobuf.h r6 = r6.getPublicKey()
            byte[] r6 = r6.A()
            java.lang.String r6 = android.util.Base64.encodeToString(r6, r3)
            java.lang.String r2 = "PUBLIC_KEY_DATA"
            org.json.JSONObject r6 = r1.put(r2, r6)
        L9b:
            if (r6 == 0) goto Lc6
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Iterator r1 = r6.keys()
            java.lang.String r2 = "keys(...)"
            kotlin.jvm.internal.l.f(r1, r2)
        Lab:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lc4
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r6.get(r2)
            java.lang.String r4 = "get(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r0.put(r2, r3)
            goto Lab
        Lc4:
            r5.hostInfo = r0
        Lc6:
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public void proceedWithSession(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            if (r4 != 0) goto L14
            if (r5 != 0) goto L14
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel$a r3 = r3.getCallbacks()
            if (r3 == 0) goto L13
            r3.b()
        L13:
            return
        L14:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            if (r5 == 0) goto L2c
            java.lang.String r2 = "SOCIAL_PROFILE_ID"
            r1.putString(r2, r5)
            java.lang.String r5 = "SOCIAL_PROFILE_NAME"
            r1.putString(r5, r4)
            java.lang.String r4 = "ENTRY_URL"
            java.lang.String r5 = r3.entryUrl
            r1.putString(r4, r5)
        L2c:
            java.util.Map<java.lang.String, ? extends java.lang.Object> r3 = r3.hostInfo
            if (r3 == 0) goto L94
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L38:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L94
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getValue()
            boolean r5 = r5 instanceof java.lang.String
            if (r5 == 0) goto L61
            java.lang.Object r5 = r4.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r4 = r4.getValue()
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.l.e(r4, r2)
            java.lang.String r4 = (java.lang.String) r4
            r1.putString(r5, r4)
            goto L38
        L61:
            java.lang.Object r5 = r4.getValue()
            boolean r5 = r5 instanceof java.lang.Integer
            if (r5 == 0) goto L82
            java.lang.Object r5 = r4.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r4 = r4.getValue()
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r4, r2)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            r1.putInt(r5, r4)
            goto L38
        L82:
            java.lang.Object r5 = r4.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r4 = r4.getValue()
            java.lang.String r4 = r4.toString()
            r1.putString(r5, r4)
            goto L38
        L94:
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<com.apple.android.music.player.MediaPlaybackService> r4 = com.apple.android.music.player.MediaPlaybackService.class
            r3.<init>(r0, r4)
            java.lang.String r4 = "com.apple.android.music.playback.service.ACTION_CONNECT_TO_MEDIA_REMOTE_EXTRA_INFO_BUNDLE"
            r3.putExtra(r4, r1)
            java.lang.String r4 = "com.apple.android.music.playback.service.ACTION_CONNECT_TO_MEDIA_REMOTE"
            r3.setAction(r4)
            r0.startService(r3)
            return
    }
}
