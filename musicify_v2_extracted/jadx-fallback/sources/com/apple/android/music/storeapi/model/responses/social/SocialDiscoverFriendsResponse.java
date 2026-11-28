package com.apple.android.music.storeapi.model.responses.social;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B/\u0012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÆ\u0003J1\u0010\u000f\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R(\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialDiscoverFriendsResponse;", "", "friends", "", "", "", "status", "<init>", "(Ljava/util/List;Ljava/lang/Object;)V", "getFriends", "()Ljava/util/List;", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialDiscoverFriendsResponse {
    public static final com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("friends")
    private final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> friends;

    @com.google.gson.annotations.SerializedName("status")
    private final java.lang.Object status;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialDiscoverFriendsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/SocialDiscoverFriendsResponse;", "toSocialDiscoverFriendsResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialDiscoverFriendsResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse toSocialDiscoverFriendsResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse> r0 = com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse r2 = (com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse.Companion = r0
            return
    }

    public SocialDiscoverFriendsResponse() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public SocialDiscoverFriendsResponse(java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r2, java.lang.Object r3) {
            r1 = this;
            java.lang.String r0 = "friends"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.friends = r2
            r1.status = r3
            return
    }

    public /* synthetic */ SocialDiscoverFriendsResponse(java.util.List r1, java.lang.Object r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto L6
            bi.x r1 = p042bi.x.f36258a
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lb
            r2 = 0
        Lb:
            r0.<init>(r1, r2)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse copy$default(com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse r0, java.util.List r1, java.lang.Object r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r1 = r0.friends
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.Object r2 = r0.status
        Lc:
            com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> component1() {
            r0 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.friends
            return r0
    }

    public final java.lang.Object component2() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse copy(java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r1, java.lang.Object r2) {
            r0 = this;
            java.lang.String r0 = "friends"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse r0 = new com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse r5 = (com.apple.android.music.storeapi.model.responses.social.SocialDiscoverFriendsResponse) r5
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r1 = r4.friends
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r3 = r5.friends
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Object r4 = r4.status
            java.lang.Object r5 = r5.status
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> getFriends() {
            r0 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.friends
            return r0
    }

    public final java.lang.Object getStatus() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r1.friends
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.Object r1 = r1.status
            if (r1 != 0) goto Le
            r1 = 0
            goto L12
        Le:
            int r1 = r1.hashCode()
        L12:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r3.friends
            java.lang.Object r3 = r3.status
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "SocialDiscoverFriendsResponse(friends="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", status="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
