package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/KeyUrisTransformRequestResponse;", "", "keyUris", "", "", "<init>", "(Ljava/util/List;)V", "getKeyUris", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KeyUrisTransformRequestResponse {
    public static final com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse.Companion Companion = null;
    private final java.util.List<java.lang.String> keyUris;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/KeyUrisTransformRequestResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/KeyUrisTransformRequestResponse;", "keyUrisTransformResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/KeyUrisTransformRequestResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse keyUrisTransformResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse> r0 = com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse r2 = (com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse.Companion = r0
            return
    }

    public KeyUrisTransformRequestResponse(java.util.List<java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "keyUris"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.keyUris = r2
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse copy$default(com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse r0, java.util.List r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            java.util.List<java.lang.String> r1 = r0.keyUris
        L6:
            com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse r0 = r0.copy(r1)
            return r0
    }

    public final java.util.List<java.lang.String> component1() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.keyUris
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse copy(java.util.List<java.lang.String> r1) {
            r0 = this;
            java.lang.String r0 = "keyUris"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse r0 = new com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse r4 = (com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse) r4
            java.util.List<java.lang.String> r3 = r3.keyUris
            java.util.List<java.lang.String> r4 = r4.keyUris
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final java.util.List<java.lang.String> getKeyUris() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.keyUris
            return r0
    }

    public int hashCode() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.keyUris
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.util.List<java.lang.String> r2 = r2.keyUris
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "KeyUrisTransformRequestResponse(keyUris="
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
