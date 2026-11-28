package com.apple.android.music.storeapi.model.responses.radio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B7\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J9\u0010\r\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;", "", "content", "", "", "error", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getContent", "()Ljava/util/Map;", "getError", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioGetTracksResponse {
    public static final com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse.Companion Companion = null;
    private final java.util.Map<java.lang.String, java.lang.Object> content;
    private final java.util.Map<java.lang.String, java.lang.Object> error;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u00020\f*\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;", "toRadioGetTracksResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;", "", "getErrorCode", "(Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;)Ljava/lang/Integer;", "", "hasError", "(Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;)Z", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final java.lang.Integer getErrorCode(com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse r2) {
                r1 = this;
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r2, r1)
                java.util.Map r1 = r2.getError()
                r2 = 0
                if (r1 == 0) goto L13
                java.lang.String r0 = "error-value"
                java.lang.Object r1 = r1.get(r0)
                goto L14
            L13:
                r1 = r2
            L14:
                boolean r0 = r1 instanceof java.lang.Integer
                if (r0 == 0) goto L1b
                java.lang.Integer r1 = (java.lang.Integer) r1
                return r1
            L1b:
                return r2
        }

        public final boolean hasError(com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse r1) {
                r0 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r1, r0)
                java.util.Map r0 = r1.getError()
                if (r0 == 0) goto Ld
                r0 = 1
                return r0
            Ld:
                r0 = 0
                return r0
        }

        public final com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse toRadioGetTracksResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r4) {
                r3 = this;
                java.lang.String r3 = "<this>"
                kotlin.jvm.internal.l.g(r4, r3)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r4.f76211b
                byte[] r3 = r3.getBody()
                java.lang.String r4 = "bytes"
                kotlin.jvm.internal.l.g(r3, r4)
                java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream
                r4.<init>(r3)
                java.util.Map r3 = Pb.e.c(r4)
                com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse r4 = new com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse
                java.lang.String r0 = "content"
                java.lang.Object r0 = r3.get(r0)
                boolean r1 = r0 instanceof java.util.Map
                r2 = 0
                if (r1 == 0) goto L29
                java.util.Map r0 = (java.util.Map) r0
                goto L2a
            L29:
                r0 = r2
            L2a:
                java.lang.String r1 = "error"
                java.lang.Object r3 = r3.get(r1)
                boolean r1 = r3 instanceof java.util.Map
                if (r1 == 0) goto L37
                r2 = r3
                java.util.Map r2 = (java.util.Map) r2
            L37:
                r4.<init>(r0, r2)
                java.util.Map r3 = r4.getContent()
                if (r3 != 0) goto L43
                r4.getError()
            L43:
                return r4
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse.Companion = r0
            return
    }

    public RadioGetTracksResponse() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public RadioGetTracksResponse(java.util.Map<java.lang.String, ? extends java.lang.Object> r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
            r0 = this;
            r0.<init>()
            r0.content = r1
            r0.error = r2
            return
    }

    public /* synthetic */ RadioGetTracksResponse(java.util.Map r2, java.util.Map r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse copy$default(com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse r0, java.util.Map r1, java.util.Map r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.util.Map<java.lang.String, java.lang.Object> r1 = r0.content
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.util.Map<java.lang.String, java.lang.Object> r2 = r0.error
        Lc:
            com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component1() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.content
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component2() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.error
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse copy(java.util.Map<java.lang.String, ? extends java.lang.Object> r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse r0 = new com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse r5 = (com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse) r5
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.content
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.content
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.Map<java.lang.String, java.lang.Object> r4 = r4.error
            java.util.Map<java.lang.String, java.lang.Object> r5 = r5.error
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getContent() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.content
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getError() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.error
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r2.content
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.util.Map<java.lang.String, java.lang.Object> r2 = r2.error
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r1 = r2.hashCode()
        L16:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r3.content
            java.util.Map<java.lang.String, java.lang.Object> r3 = r3.error
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "RadioGetTracksResponse(content="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", error="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
