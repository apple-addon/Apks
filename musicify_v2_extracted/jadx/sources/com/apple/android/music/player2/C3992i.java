package com.apple.android.music.player2;

import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import java.util.Comparator;

/* JADX INFO: renamed from: com.apple.android.music.player2.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3992i<T> implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3991h f47429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaPlayerTrackInfo f47430b;

    public C3992i(C3991h c3991h, MediaPlayerTrackInfo mediaPlayerTrackInfo) {
        this.f47429a = c3991h;
        this.f47430b = mediaPlayerTrackInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        String languageTag;
        String languageTag2;
        int iCompare = this.f47429a.compare(t9, t10);
        if (iCompare != 0) {
            return iCompare;
        }
        MediaPlayerTrackInfo mediaPlayerTrackInfo = (MediaPlayerTrackInfo) t10;
        boolean z10 = false;
        MediaPlayerTrackInfo mediaPlayerTrackInfo2 = this.f47430b;
        Boolean boolValueOf = Boolean.valueOf(mediaPlayerTrackInfo2 != null && (languageTag2 = mediaPlayerTrackInfo2.getLanguageTag()) != null && languageTag2.equalsIgnoreCase(mediaPlayerTrackInfo.getLanguageTag()) && mediaPlayerTrackInfo2.getType() == mediaPlayerTrackInfo.getType() && mediaPlayerTrackInfo2.getRoleFlags() == mediaPlayerTrackInfo.getRoleFlags());
        MediaPlayerTrackInfo mediaPlayerTrackInfo3 = (MediaPlayerTrackInfo) t9;
        if (mediaPlayerTrackInfo2 != null && (languageTag = mediaPlayerTrackInfo2.getLanguageTag()) != null && languageTag.equalsIgnoreCase(mediaPlayerTrackInfo3.getLanguageTag()) && mediaPlayerTrackInfo2.getType() == mediaPlayerTrackInfo3.getType() && mediaPlayerTrackInfo2.getRoleFlags() == mediaPlayerTrackInfo3.getRoleFlags()) {
            z10 = true;
        }
        return com.apple.android.music.library3.librarypin.o.g(boolValueOf, Boolean.valueOf(z10));
    }
}
