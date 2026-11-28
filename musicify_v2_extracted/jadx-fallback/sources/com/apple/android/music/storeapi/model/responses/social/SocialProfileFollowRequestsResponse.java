package com.apple.android.music.storeapi.model.responses.social;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB_\u0012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÆ\u0003Ja\u0010\u0016\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R(\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR$\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowRequestsResponse;", "", "followRequests", "", "", "", "storePlatformData", "pageData", "status", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Object;)V", "getFollowRequests", "()Ljava/util/List;", "getStorePlatformData", "()Ljava/util/Map;", "getPageData", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileFollowRequestsResponse {
    public static final com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("followRequests")
    private final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> followRequests;

    @com.google.gson.annotations.SerializedName("pageData")
    private final java.util.Map<java.lang.String, java.lang.Object> pageData;

    @com.google.gson.annotations.SerializedName("status")
    private final java.lang.Object status;

    @com.google.gson.annotations.SerializedName("storePlatformData")
    private final java.util.Map<java.lang.String, java.lang.Object> storePlatformData;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowRequestsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowRequestsResponse;", "toSocialProfileFollowRequestsResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowRequestsResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse toSocialProfileFollowRequestsResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse> r0 = com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse r2 = (com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse.Companion = r0
            return
    }

    public SocialProfileFollowRequestsResponse() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public SocialProfileFollowRequestsResponse(java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r2, java.util.Map<java.lang.String, ? extends java.lang.Object> r3, java.util.Map<java.lang.String, ? extends java.lang.Object> r4, java.lang.Object r5) {
            r1 = this;
            java.lang.String r0 = "followRequests"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.followRequests = r2
            r1.storePlatformData = r3
            r1.pageData = r4
            r1.status = r5
            return
    }

    public /* synthetic */ SocialProfileFollowRequestsResponse(java.util.List r2, java.util.Map r3, java.util.Map r4, java.lang.Object r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            if (r7 == 0) goto L6
            bi.x r2 = p042bi.x.f36258a
        L6:
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto Lc
            r3 = r0
        Lc:
            r7 = r6 & 4
            if (r7 == 0) goto L11
            r4 = r0
        L11:
            r6 = r6 & 8
            if (r6 == 0) goto L16
            r5 = r0
        L16:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse copy$default(com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse r0, java.util.List r1, java.util.Map r2, java.util.Map r3, java.lang.Object r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r1 = r0.followRequests
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.util.Map<java.lang.String, java.lang.Object> r2 = r0.storePlatformData
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            java.util.Map<java.lang.String, java.lang.Object> r3 = r0.pageData
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            java.lang.Object r4 = r0.status
        L18:
            com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> component1() {
            r0 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.followRequests
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component2() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.storePlatformData
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component3() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.pageData
            return r0
    }

    public final java.lang.Object component4() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse copy(java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2, java.util.Map<java.lang.String, ? extends java.lang.Object> r3, java.lang.Object r4) {
            r0 = this;
            java.lang.String r0 = "followRequests"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse r0 = new com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse r5 = (com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse) r5
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r1 = r4.followRequests
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r3 = r5.followRequests
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.storePlatformData
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.storePlatformData
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.pageData
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.pageData
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.Object r4 = r4.status
            java.lang.Object r5 = r5.status
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> getFollowRequests() {
            r0 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.followRequests
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getPageData() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.pageData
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
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r3.followRequests
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.util.Map<java.lang.String, java.lang.Object> r1 = r3.storePlatformData
            r2 = 0
            if (r1 != 0) goto Lf
            r1 = r2
            goto L13
        Lf:
            int r1 = r1.hashCode()
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.Map<java.lang.String, java.lang.Object> r1 = r3.pageData
            if (r1 != 0) goto L1c
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Object r3 = r3.status
            if (r3 != 0) goto L28
            goto L2c
        L28:
            int r2 = r3.hashCode()
        L2c:
            int r0 = r0 + r2
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r5.followRequests
            java.util.Map<java.lang.String, java.lang.Object> r1 = r5.storePlatformData
            java.util.Map<java.lang.String, java.lang.Object> r2 = r5.pageData
            java.lang.Object r5 = r5.status
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "SocialProfileFollowRequestsResponse(followRequests="
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ", storePlatformData="
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ", pageData="
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = ", status="
            r3.append(r0)
            r3.append(r5)
            java.lang.String r5 = ")"
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            return r5
    }
}
