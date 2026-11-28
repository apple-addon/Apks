package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bJ#\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/playback/model/Util;", "", "<init>", "()V", "applyEditorialVideo", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "storeMediaItem", "editorialVideos", "", "", "applyArtworkJoeColors", "", "joeColors", "", "(Lcom/apple/android/music/playback/model/StoreMediaItem;[Ljava/lang/String;)V", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Util {
    public static final com.apple.android.music.playback.model.Util INSTANCE = null;

    static {
            com.apple.android.music.playback.model.Util r0 = new com.apple.android.music.playback.model.Util
            r0.<init>()
            com.apple.android.music.playback.model.Util.INSTANCE = r0
            return
    }

    private Util() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void applyArtworkJoeColors(com.apple.android.music.playback.model.StoreMediaItem r1, java.lang.String[] r2) {
            r0 = this;
            java.lang.String r0 = "storeMediaItem"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.artworkJoeColors = r2
            return
    }

    public final com.apple.android.music.playback.model.StoreMediaItem applyEditorialVideo(com.apple.android.music.playback.model.StoreMediaItem r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
            r0 = this;
            java.lang.String r0 = "storeMediaItem"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.editorialVideos = r2
            return r1
    }
}
