package com.apple.android.music.playback.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bJ#\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/playback/model/Util;", "", "<init>", "()V", "applyEditorialVideo", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "storeMediaItem", "editorialVideos", "", "", "applyArtworkJoeColors", "", "joeColors", "", "(Lcom/apple/android/music/playback/model/StoreMediaItem;[Ljava/lang/String;)V", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Util {
    public static final Util INSTANCE = new Util();

    private Util() {
    }

    public final void applyArtworkJoeColors(StoreMediaItem storeMediaItem, String[] joeColors) {
        C19981l.m26525g(storeMediaItem, "storeMediaItem");
        storeMediaItem.artworkJoeColors = joeColors;
    }

    public final StoreMediaItem applyEditorialVideo(StoreMediaItem storeMediaItem, Map<String, ? extends Object> editorialVideos) {
        C19981l.m26525g(storeMediaItem, "storeMediaItem");
        storeMediaItem.editorialVideos = editorialVideos;
        return storeMediaItem;
    }
}
