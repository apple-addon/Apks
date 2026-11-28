package com.apple.android.music.storeapi.model.responses.radio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;", "", "content", "Lcom/apple/android/music/storeapi/model/responses/radio/RadioMetadataContent;", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/radio/RadioMetadataContent;)V", "getContent", "()Lcom/apple/android/music/storeapi/model/responses/radio/RadioMetadataContent;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioFetchMetadataResponse {
    public static final com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse.Companion Companion = null;
    private final com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent content;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t*\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;", "toRadioFetchMetadataResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;", "", "", "getFirstTrackMetadata", "(Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;)Ljava/util/Map;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final java.util.Map<java.lang.String, java.lang.Object> getFirstTrackMetadata(com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse r1) {
                r0 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r0 = r1.getContent()
                if (r0 == 0) goto L20
                java.util.Map r0 = r0.getResults()
                if (r0 == 0) goto L20
                java.util.Collection r0 = r0.values()
                if (r0 == 0) goto L20
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.lang.Object r0 = p042bi.v.c0(r0)
                java.util.Map r0 = (java.util.Map) r0
                return r0
            L20:
                r0 = 0
                return r0
        }

        public final com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse toRadioFetchMetadataResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r2) {
                r1 = this;
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r2, r1)
                B extends com.apple.android.music.storeapi.modelprivate.Response r1 = r2.f76211b
                byte[] r1 = r1.getBody()
                java.lang.String r2 = "bytes"
                kotlin.jvm.internal.l.g(r1, r2)
                java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream
                r2.<init>(r1)
                java.util.Map r1 = Pb.e.c(r2)
                com.google.gson.Gson r2 = new com.google.gson.Gson
                r2.<init>()
                com.google.gson.JsonElement r1 = r2.toJsonTree(r1)
                com.google.gson.Gson r2 = new com.google.gson.Gson
                r2.<init>()
                java.lang.Class<com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse> r0 = com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse.class
                java.lang.Object r1 = r2.fromJson(r1, r0)
                java.lang.String r2 = "fromJson(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse r1 = (com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse) r1
                return r1
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse.Companion = r0
            return
    }

    public RadioFetchMetadataResponse() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public RadioFetchMetadataResponse(com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r1) {
            r0 = this;
            r0.<init>()
            r0.content = r1
            return
    }

    public /* synthetic */ RadioFetchMetadataResponse(com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse copy$default(com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse r0, com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r1 = r0.content
        L6:
            com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse r0 = r0.copy(r1)
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent component1() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r0 = r0.content
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse copy(com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r1) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse r0 = new com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse r4 = (com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse) r4
            com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r3 = r3.content
            com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r4 = r4.content
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent getContent() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r0 = r0.content
            return r0
    }

    public int hashCode() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r0 = r0.content
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            com.apple.android.music.storeapi.model.responses.radio.RadioMetadataContent r2 = r2.content
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RadioFetchMetadataResponse(content="
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
