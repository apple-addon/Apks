package com.apple.android.music.storeapi.model.responses.radio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;", "", "body", "", "contentType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBody", "()Ljava/lang/String;", "getContentType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StreamPeekResult {
    public static final com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private final java.lang.String body;
    private final java.lang.String contentType;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "", "peekLength", "Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;", "toStreamPeekResult", "(Ltb/f;I)Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;", "", "TAG", "Ljava/lang/String;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult toStreamPeekResult(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r5, int r6) {
                r4 = this;
                java.lang.String r4 = "<this>"
                kotlin.jvm.internal.l.g(r5, r4)
                com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult.access$getTAG$cp()
                B extends com.apple.android.music.storeapi.modelprivate.Response r4 = r5.f76211b
                com.apple.android.music.storeapi.modelprivate.Headers r5 = r4.getHeaders()
                java.lang.String r0 = "content-type"
                java.lang.String r5 = r5.get(r0)
                if (r5 != 0) goto L24
                com.apple.android.music.storeapi.modelprivate.Headers r5 = r4.getHeaders()
                java.lang.String r0 = "Content-Type"
                java.lang.String r5 = r5.get(r0)
                if (r5 != 0) goto L24
                java.lang.String r5 = ""
            L24:
                java.io.InputStream r4 = r4.bodyAsInputStream()
                byte[] r0 = new byte[r6]     // Catch: java.lang.Throwable -> L38
                r1 = 0
            L2b:
                if (r1 >= r6) goto L3a
                int r2 = r6 - r1
                int r2 = r4.read(r0, r1, r2)     // Catch: java.lang.Throwable -> L38
                r3 = -1
                if (r2 == r3) goto L3a
                int r1 = r1 + r2
                goto L2b
            L38:
                r5 = move-exception
                goto L54
            L3a:
                byte[] r6 = java.util.Arrays.copyOf(r0, r1)     // Catch: java.lang.Throwable -> L38
                java.lang.String r0 = "copyOf(...)"
                kotlin.jvm.internal.l.f(r6, r0)     // Catch: java.lang.Throwable -> L38
                r0 = 0
                Bd.c.g(r4, r0)
                com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult r4 = new com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult
                java.lang.String r0 = new java.lang.String
                java.nio.charset.Charset r1 = Gj.C1150b.f5517b
                r0.<init>(r6, r1)
                r4.<init>(r0, r5)
                return r4
            L54:
                throw r5     // Catch: java.lang.Throwable -> L55
            L55:
                r6 = move-exception
                Bd.c.g(r4, r5)
                throw r6
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult$Companion r0 = new com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult.Companion = r0
            java.lang.String r0 = "StreamPeekResult"
            com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult.TAG = r0
            return
    }

    public StreamPeekResult(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "body"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "contentType"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.body = r2
            r1.contentType = r3
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult.TAG
            return r0
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult copy$default(com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.String r1 = r0.body
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.String r2 = r0.contentType
        Lc:
            com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.body
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.contentType
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult copy(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r0 = "body"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "contentType"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult r0 = new com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult r5 = (com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult) r5
            java.lang.String r1 = r4.body
            java.lang.String r3 = r5.body
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r4 = r4.contentType
            java.lang.String r5 = r5.contentType
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.String getBody() {
            r0 = this;
            java.lang.String r0 = r0.body
            return r0
    }

    public final java.lang.String getContentType() {
            r0 = this;
            java.lang.String r0 = r0.contentType
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.body
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r1.contentType
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = r4.body
            java.lang.String r4 = r4.contentType
            java.lang.String r1 = "StreamPeekResult(body="
            java.lang.String r2 = ", contentType="
            java.lang.String r3 = ")"
            java.lang.String r4 = J3.C1344j.e(r1, r0, r2, r4, r3)
            return r4
    }
}
