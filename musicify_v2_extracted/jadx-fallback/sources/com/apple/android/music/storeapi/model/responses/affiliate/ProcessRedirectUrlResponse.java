package com.apple.android.music.storeapi.model.responses.affiliate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B=\u0012*\b\u0002\u0010\u0002\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00060\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000e\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00060\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J?\u0010\u0010\u001a\u00020\u00002*\b\u0002\u0010\u0002\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R8\u0010\u0002\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00060\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/affiliate/ProcessRedirectUrlResponse;", "", "setCookies", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "redirectUrl", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getSetCookies", "()Ljava/util/List;", "getRedirectUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProcessRedirectUrlResponse {
    public static final com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("redirectUrl")
    private final java.lang.String redirectUrl;

    @com.google.gson.annotations.SerializedName("setCookies")
    private final java.util.List<java.util.HashMap<java.lang.String, java.lang.String>> setCookies;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/affiliate/ProcessRedirectUrlResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/affiliate/ProcessRedirectUrlResponse;", "toProcessRedirectUrlResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/affiliate/ProcessRedirectUrlResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse toProcessRedirectUrlResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse> r0 = com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse r2 = (com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse.Companion = r0
            return
    }

    public ProcessRedirectUrlResponse() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public ProcessRedirectUrlResponse(java.util.List<? extends java.util.HashMap<java.lang.String, java.lang.String>> r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "setCookies"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "redirectUrl"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.setCookies = r2
            r1.redirectUrl = r3
            return
    }

    public /* synthetic */ ProcessRedirectUrlResponse(java.util.List r1, java.lang.String r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto L6
            bi.x r1 = p042bi.x.f36258a
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.String r2 = ""
        Lc:
            r0.<init>(r1, r2)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse copy$default(com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse r0, java.util.List r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.util.List<java.util.HashMap<java.lang.String, java.lang.String>> r1 = r0.setCookies
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.String r2 = r0.redirectUrl
        Lc:
            com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.util.List<java.util.HashMap<java.lang.String, java.lang.String>> component1() {
            r0 = this;
            java.util.List<java.util.HashMap<java.lang.String, java.lang.String>> r0 = r0.setCookies
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.redirectUrl
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse copy(java.util.List<? extends java.util.HashMap<java.lang.String, java.lang.String>> r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r0 = "setCookies"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "redirectUrl"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse r0 = new com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse r5 = (com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse) r5
            java.util.List<java.util.HashMap<java.lang.String, java.lang.String>> r1 = r4.setCookies
            java.util.List<java.util.HashMap<java.lang.String, java.lang.String>> r3 = r5.setCookies
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r4 = r4.redirectUrl
            java.lang.String r5 = r5.redirectUrl
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.String getRedirectUrl() {
            r0 = this;
            java.lang.String r0 = r0.redirectUrl
            return r0
    }

    public final java.util.List<java.util.HashMap<java.lang.String, java.lang.String>> getSetCookies() {
            r0 = this;
            java.util.List<java.util.HashMap<java.lang.String, java.lang.String>> r0 = r0.setCookies
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.util.List<java.util.HashMap<java.lang.String, java.lang.String>> r0 = r1.setCookies
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r1.redirectUrl
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public java.lang.String toString() {
            r3 = this;
            java.util.List<java.util.HashMap<java.lang.String, java.lang.String>> r0 = r3.setCookies
            java.lang.String r3 = r3.redirectUrl
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ProcessRedirectUrlResponse(setCookies="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", redirectUrl="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
