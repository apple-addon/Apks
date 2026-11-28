package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LookupResponseParser {
    public LookupResponseParser() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.util.Map<java.lang.String, com.apple.android.music.playback.model.StoreMediaItemContainer> parseLookupResponse(java.io.InputStream r3) throws java.io.IOException {
            android.util.JsonReader r0 = new android.util.JsonReader
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8
            r1.<init>(r3, r2)
            r0.<init>(r1)
            java.util.Map r3 = java.util.Collections.EMPTY_MAP
            r0.beginObject()
        L11:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2c
            java.lang.String r1 = r0.nextName()
            java.lang.String r2 = "results"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L28
            java.util.Map r3 = parseResults(r0)
            goto L11
        L28:
            r0.skipValue()
            goto L11
        L2c:
            r0.endObject()
            return r3
    }

    private static java.util.Map<java.lang.String, com.apple.android.music.playback.model.StoreMediaItemContainer> parseResults(android.util.JsonReader r3) throws java.io.IOException {
            F.a r0 = new F.a
            r0.<init>()
            r3.beginObject()
        L8:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1a
            java.lang.String r1 = r3.nextName()
            com.apple.android.music.playback.model.StoreMediaItemContainer r2 = com.apple.android.music.playback.model.StoreMediaItemParser.deserializeFromJson(r3)
            r0.put(r1, r2)
            goto L8
        L1a:
            r3.endObject()
            return r0
    }
}
