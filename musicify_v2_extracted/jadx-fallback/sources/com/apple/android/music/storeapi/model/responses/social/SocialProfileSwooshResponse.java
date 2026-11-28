package com.apple.android.music.storeapi.model.responses.social;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018BC\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÆ\u0003JE\u0010\u0011\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R$\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSwooshResponse;", "", "pageModule", "", "", "storePlatformData", "status", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/lang/Object;)V", "getPageModule", "()Ljava/util/Map;", "getStorePlatformData", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileSwooshResponse {
    public static final com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("pageModule")
    private final java.util.Map<java.lang.String, java.lang.Object> pageModule;

    @com.google.gson.annotations.SerializedName("status")
    private final java.lang.Object status;

    @com.google.gson.annotations.SerializedName("storePlatformData")
    private final java.util.Map<java.lang.String, java.lang.Object> storePlatformData;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSwooshResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSwooshResponse;", "toSocialProfileSwooshResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSwooshResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse toSocialProfileSwooshResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse> r0 = com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse r2 = (com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse.Companion = r0
            return
    }

    public SocialProfileSwooshResponse() {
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

    public SocialProfileSwooshResponse(java.util.Map<java.lang.String, ? extends java.lang.Object> r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2, java.lang.Object r3) {
            r0 = this;
            r0.<init>()
            r0.pageModule = r1
            r0.storePlatformData = r2
            r0.status = r3
            return
    }

    public /* synthetic */ SocialProfileSwooshResponse(java.util.Map r2, java.util.Map r3, java.lang.Object r4, int r5, kotlin.jvm.internal.C5263g r6) {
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

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse copy$default(com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse r0, java.util.Map r1, java.util.Map r2, java.lang.Object r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            java.util.Map<java.lang.String, java.lang.Object> r1 = r0.pageModule
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            java.util.Map<java.lang.String, java.lang.Object> r2 = r0.storePlatformData
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            java.lang.Object r3 = r0.status
        L12:
            com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component1() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.pageModule
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component2() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.storePlatformData
            return r0
    }

    public final java.lang.Object component3() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse copy(java.util.Map<java.lang.String, ? extends java.lang.Object> r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2, java.lang.Object r3) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse r0 = new com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse r5 = (com.apple.android.music.storeapi.model.responses.social.SocialProfileSwooshResponse) r5
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.pageModule
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.pageModule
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
            java.lang.Object r4 = r4.status
            java.lang.Object r5 = r5.status
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getPageModule() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.pageModule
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
            java.util.Map<java.lang.String, java.lang.Object> r0 = r3.pageModule
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.util.Map<java.lang.String, java.lang.Object> r2 = r3.storePlatformData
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
            r4 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r4.pageModule
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.storePlatformData
            java.lang.Object r4 = r4.status
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "SocialProfileSwooshResponse(pageModule="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ", storePlatformData="
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", status="
            r2.append(r0)
            r2.append(r4)
            java.lang.String r4 = ")"
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            return r4
    }
}
