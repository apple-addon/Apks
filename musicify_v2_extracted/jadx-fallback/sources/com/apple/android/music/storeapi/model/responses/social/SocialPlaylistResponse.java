package com.apple.android.music.storeapi.model.responses.social;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eBA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistResponse;", "", "storePlatformData", "Lcom/apple/android/music/storeapi/model/responses/social/StorePlatformData;", "playlists", "", "Lcom/apple/android/music/storeapi/model/responses/social/PlaylistReference;", "status", "", "ids", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/social/StorePlatformData;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getStorePlatformData", "()Lcom/apple/android/music/storeapi/model/responses/social/StorePlatformData;", "getPlaylists", "()Ljava/util/List;", "getStatus", "()Ljava/lang/String;", "getIds", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialPlaylistResponse {
    public static final com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse.Companion Companion = null;
    private static final com.google.gson.Gson gson = null;
    private final java.util.List<java.lang.String> ids;
    private final java.util.List<com.apple.android.music.storeapi.model.responses.social.PlaylistReference> playlists;
    private final java.lang.String status;
    private final com.apple.android.music.storeapi.model.responses.social.StorePlatformData storePlatformData;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistResponse;", "toSocialPlaylistResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistResponse;", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "gson", "Lcom/google/gson/Gson;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse toSocialPlaylistResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                kotlin.jvm.internal.l.g(r3, r2)
                com.google.gson.Gson r2 = com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse.access$getGson$cp()
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse> r0 = com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse r2 = (com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse.Companion = r0
            com.google.gson.GsonBuilder r0 = new com.google.gson.GsonBuilder
            r0.<init>()
            com.apple.android.music.storeapi.model.content.ContentItemTypeAdapterFactory r1 = new com.apple.android.music.storeapi.model.content.ContentItemTypeAdapterFactory
            r1.<init>()
            com.google.gson.GsonBuilder r0 = r0.registerTypeAdapterFactory(r1)
            com.google.gson.Gson r0 = r0.create()
            com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse.gson = r0
            return
    }

    public SocialPlaylistResponse() {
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

    public SocialPlaylistResponse(com.apple.android.music.storeapi.model.responses.social.StorePlatformData r2, java.util.List<com.apple.android.music.storeapi.model.responses.social.PlaylistReference> r3, java.lang.String r4, java.util.List<java.lang.String> r5) {
            r1 = this;
            java.lang.String r0 = "ids"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.storePlatformData = r2
            r1.playlists = r3
            r1.status = r4
            r1.ids = r5
            return
    }

    public /* synthetic */ SocialPlaylistResponse(com.apple.android.music.storeapi.model.responses.social.StorePlatformData r2, java.util.List r3, java.lang.String r4, java.util.List r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L16
            java.util.List r5 = java.util.Collections.EMPTY_LIST
        L16:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ com.google.gson.Gson access$getGson$cp() {
            com.google.gson.Gson r0 = com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse.gson
            return r0
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse copy$default(com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse r0, com.apple.android.music.storeapi.model.responses.social.StorePlatformData r1, java.util.List r2, java.lang.String r3, java.util.List r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            com.apple.android.music.storeapi.model.responses.social.StorePlatformData r1 = r0.storePlatformData
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.util.List<com.apple.android.music.storeapi.model.responses.social.PlaylistReference> r2 = r0.playlists
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            java.lang.String r3 = r0.status
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            java.util.List<java.lang.String> r4 = r0.ids
        L18:
            com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.social.StorePlatformData component1() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.social.StorePlatformData r0 = r0.storePlatformData
            return r0
    }

    public final java.util.List<com.apple.android.music.storeapi.model.responses.social.PlaylistReference> component2() {
            r0 = this;
            java.util.List<com.apple.android.music.storeapi.model.responses.social.PlaylistReference> r0 = r0.playlists
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.status
            return r0
    }

    public final java.util.List<java.lang.String> component4() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.ids
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse copy(com.apple.android.music.storeapi.model.responses.social.StorePlatformData r1, java.util.List<com.apple.android.music.storeapi.model.responses.social.PlaylistReference> r2, java.lang.String r3, java.util.List<java.lang.String> r4) {
            r0 = this;
            java.lang.String r0 = "ids"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse r0 = new com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse r5 = (com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse) r5
            com.apple.android.music.storeapi.model.responses.social.StorePlatformData r1 = r4.storePlatformData
            com.apple.android.music.storeapi.model.responses.social.StorePlatformData r3 = r5.storePlatformData
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.List<com.apple.android.music.storeapi.model.responses.social.PlaylistReference> r1 = r4.playlists
            java.util.List<com.apple.android.music.storeapi.model.responses.social.PlaylistReference> r3 = r5.playlists
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.status
            java.lang.String r3 = r5.status
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.util.List<java.lang.String> r4 = r4.ids
            java.util.List<java.lang.String> r5 = r5.ids
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final java.util.List<java.lang.String> getIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.ids
            return r0
    }

    public final java.util.List<com.apple.android.music.storeapi.model.responses.social.PlaylistReference> getPlaylists() {
            r0 = this;
            java.util.List<com.apple.android.music.storeapi.model.responses.social.PlaylistReference> r0 = r0.playlists
            return r0
    }

    public final java.lang.String getStatus() {
            r0 = this;
            java.lang.String r0 = r0.status
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.social.StorePlatformData getStorePlatformData() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.social.StorePlatformData r0 = r0.storePlatformData
            return r0
    }

    public int hashCode() {
            r3 = this;
            com.apple.android.music.storeapi.model.responses.social.StorePlatformData r0 = r3.storePlatformData
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.util.List<com.apple.android.music.storeapi.model.responses.social.PlaylistReference> r2 = r3.playlists
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.status
            if (r2 != 0) goto L1f
            goto L23
        L1f:
            int r1 = r2.hashCode()
        L23:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.List<java.lang.String> r3 = r3.ids
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public java.lang.String toString() {
            r5 = this;
            com.apple.android.music.storeapi.model.responses.social.StorePlatformData r0 = r5.storePlatformData
            java.util.List<com.apple.android.music.storeapi.model.responses.social.PlaylistReference> r1 = r5.playlists
            java.lang.String r2 = r5.status
            java.util.List<java.lang.String> r5 = r5.ids
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "SocialPlaylistResponse(storePlatformData="
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ", playlists="
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ", status="
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = ", ids="
            r3.append(r0)
            r3.append(r5)
            java.lang.String r5 = ")"
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            return r5
    }
}
