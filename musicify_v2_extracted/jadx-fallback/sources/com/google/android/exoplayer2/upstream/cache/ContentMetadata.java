package com.google.android.exoplayer2.upstream.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface ContentMetadata {
    public static final java.lang.String KEY_CONTENT_LENGTH = "exo_len";
    public static final java.lang.String KEY_CUSTOM_PREFIX = "custom_";
    public static final java.lang.String KEY_REDIRECTED_URI = "exo_redir";

    static long getContentLength(com.google.android.exoplayer2.upstream.cache.ContentMetadata r3) {
            java.lang.String r0 = "exo_len"
            r1 = -1
            long r0 = r3.get(r0, r1)
            return r0
    }

    static android.net.Uri getRedirectedUri(com.google.android.exoplayer2.upstream.cache.ContentMetadata r2) {
            java.lang.String r0 = "exo_redir"
            r1 = 0
            java.lang.String r2 = r2.get(r0, r1)
            if (r2 != 0) goto La
            return r1
        La:
            android.net.Uri r2 = android.net.Uri.parse(r2)
            return r2
    }

    boolean contains(java.lang.String r1);

    long get(java.lang.String r1, long r2);

    java.lang.String get(java.lang.String r1, java.lang.String r2);

    byte[] get(java.lang.String r1, byte[] r2);
}
