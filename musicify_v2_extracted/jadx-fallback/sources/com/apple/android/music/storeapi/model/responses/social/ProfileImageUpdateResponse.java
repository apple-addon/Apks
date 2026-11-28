package com.apple.android.music.storeapi.model.responses.social;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;", "", "token", "", "tokenType", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getToken", "()Ljava/lang/String;", "getTokenType", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProfileImageUpdateResponse {
    public static final com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("status")
    private final java.lang.Object status;

    @com.google.gson.annotations.SerializedName("token")
    private final java.lang.String token;

    @com.google.gson.annotations.SerializedName("tokenType")
    private final java.lang.String tokenType;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;", "toProfileImageUpdateResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse toProfileImageUpdateResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse> r0 = com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse r2 = (com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse.Companion = r0
            return
    }

    public ProfileImageUpdateResponse() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public ProfileImageUpdateResponse(java.lang.String r1, java.lang.String r2, java.lang.Object r3) {
            r0 = this;
            r0.<init>()
            r0.token = r1
            r0.tokenType = r2
            r0.status = r3
            return
    }

    public /* synthetic */ ProfileImageUpdateResponse(java.lang.String r2, java.lang.String r3, java.lang.Object r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r1 = this;
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r3 = r0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L10
            r4 = r0
        L10:
            r1.<init>(r2, r3, r4)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse copy$default(com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse r0, java.lang.String r1, java.lang.String r2, java.lang.Object r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            java.lang.String r1 = r0.token
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            java.lang.String r2 = r0.tokenType
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            java.lang.Object r3 = r0.status
        L12:
            com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.token
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.tokenType
            return r0
    }

    public final java.lang.Object component3() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse copy(java.lang.String r1, java.lang.String r2, java.lang.Object r3) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse r0 = new com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse r5 = (com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse) r5
            java.lang.String r1 = r4.token
            java.lang.String r3 = r5.token
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.tokenType
            java.lang.String r3 = r5.tokenType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.Object r4 = r4.status
            java.lang.Object r5 = r5.status
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final java.lang.Object getStatus() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public final java.lang.String getToken() {
            r0 = this;
            java.lang.String r0 = r0.token
            return r0
    }

    public final java.lang.String getTokenType() {
            r0 = this;
            java.lang.String r0 = r0.tokenType
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.token
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.tokenType
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Object r3 = r3.status
            if (r3 != 0) goto L1f
            goto L23
        L1f:
            int r1 = r3.hashCode()
        L23:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            java.lang.String r0 = r5.token
            java.lang.String r1 = r5.tokenType
            java.lang.Object r5 = r5.status
            java.lang.String r2 = "ProfileImageUpdateResponse(token="
            java.lang.String r3 = ", tokenType="
            java.lang.String r4 = ", status="
            java.lang.StringBuilder r0 = A6.m.b(r2, r0, r3, r1, r4)
            r0.append(r5)
            java.lang.String r5 = ")"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
    }
}
