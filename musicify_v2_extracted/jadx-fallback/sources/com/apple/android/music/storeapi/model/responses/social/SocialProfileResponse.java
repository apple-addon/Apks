package com.apple.android.music.storeapi.model.responses.social;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B\u007f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0006\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u0015\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0006HÆ\u0003J\u001d\u0010\u0016\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0081\u0001\u0010\u0019\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u00062\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u00062\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R$\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR*\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR*\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR$\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse;", "", "relationship", "", "", "socialData", "", "socialNetworkData", "storePlatformData", "status", "<init>", "(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/lang/Object;)V", "getRelationship", "()Ljava/util/Map;", "getSocialData", "()Ljava/util/List;", "getSocialNetworkData", "getStorePlatformData", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileResponse {
    public static final com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("relationship")
    private final java.util.Map<java.lang.String, java.lang.Object> relationship;

    @com.google.gson.annotations.SerializedName("socialData")
    private final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> socialData;

    @com.google.gson.annotations.SerializedName("socialNetworkData")
    private final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> socialNetworkData;
    private final java.lang.Object status;

    @com.google.gson.annotations.SerializedName("storePlatformData")
    private final java.util.Map<java.lang.String, java.lang.Object> storePlatformData;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse;", "toSocialProfileResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse toSocialProfileResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse> r0 = com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse r2 = (com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse.Companion = r0
            return
    }

    public SocialProfileResponse() {
            r8 = this;
            r6 = 31
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public SocialProfileResponse(java.util.Map<java.lang.String, ? extends java.lang.Object> r1, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r2, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r3, java.util.Map<java.lang.String, ? extends java.lang.Object> r4, java.lang.Object r5) {
            r0 = this;
            r0.<init>()
            r0.relationship = r1
            r0.socialData = r2
            r0.socialNetworkData = r3
            r0.storePlatformData = r4
            r0.status = r5
            return
    }

    public /* synthetic */ SocialProfileResponse(java.util.Map r2, java.util.List r3, java.util.List r4, java.util.Map r5, java.lang.Object r6, int r7, kotlin.jvm.internal.C5263g r8) {
            r1 = this;
            r8 = r7 & 1
            r0 = 0
            if (r8 == 0) goto L6
            r2 = r0
        L6:
            r8 = r7 & 2
            if (r8 == 0) goto Lb
            r3 = r0
        Lb:
            r8 = r7 & 4
            if (r8 == 0) goto L10
            r4 = r0
        L10:
            r8 = r7 & 8
            if (r8 == 0) goto L15
            r5 = r0
        L15:
            r7 = r7 & 16
            if (r7 == 0) goto L1a
            r6 = r0
        L1a:
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse copy$default(com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse r0, java.util.Map r1, java.util.List r2, java.util.List r3, java.util.Map r4, java.lang.Object r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            if (r7 == 0) goto L6
            java.util.Map<java.lang.String, java.lang.Object> r1 = r0.relationship
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lc
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r2 = r0.socialData
        Lc:
            r7 = r6 & 4
            if (r7 == 0) goto L12
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r3 = r0.socialNetworkData
        L12:
            r7 = r6 & 8
            if (r7 == 0) goto L18
            java.util.Map<java.lang.String, java.lang.Object> r4 = r0.storePlatformData
        L18:
            r6 = r6 & 16
            if (r6 == 0) goto L1e
            java.lang.Object r5 = r0.status
        L1e:
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse r0 = r2.copy(r3, r4, r5, r6, r7)
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component1() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.relationship
            return r0
    }

    public final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> component2() {
            r0 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.socialData
            return r0
    }

    public final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> component3() {
            r0 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.socialNetworkData
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component4() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.storePlatformData
            return r0
    }

    public final java.lang.Object component5() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse copy(java.util.Map<java.lang.String, ? extends java.lang.Object> r1, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r2, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r3, java.util.Map<java.lang.String, ? extends java.lang.Object> r4, java.lang.Object r5) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse r0 = new com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse r5 = (com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse) r5
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.relationship
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.relationship
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r1 = r4.socialData
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r3 = r5.socialData
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r1 = r4.socialNetworkData
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r3 = r5.socialNetworkData
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.storePlatformData
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.storePlatformData
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Object r4 = r4.status
            java.lang.Object r5 = r5.status
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getRelationship() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.relationship
            return r0
    }

    public final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> getSocialData() {
            r0 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.socialData
            return r0
    }

    public final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> getSocialNetworkData() {
            r0 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.socialNetworkData
            return r0
    }

    public final java.lang.Object getStatus() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getStorePlatformData() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.storePlatformData
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r3.relationship
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r2 = r3.socialData
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r2 = r3.socialNetworkData
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.Map<java.lang.String, java.lang.Object> r2 = r3.storePlatformData
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Object r3 = r3.status
            if (r3 != 0) goto L39
            goto L3d
        L39:
            int r1 = r3.hashCode()
        L3d:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r6 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r6.relationship
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r1 = r6.socialData
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r2 = r6.socialNetworkData
            java.util.Map<java.lang.String, java.lang.Object> r3 = r6.storePlatformData
            java.lang.Object r6 = r6.status
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "SocialProfileResponse(relationship="
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = ", socialData="
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = ", socialNetworkData="
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = ", storePlatformData="
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = ", status="
            r4.append(r0)
            r4.append(r6)
            java.lang.String r6 = ")"
            r4.append(r6)
            java.lang.String r6 = r4.toString()
            return r6
    }
}
