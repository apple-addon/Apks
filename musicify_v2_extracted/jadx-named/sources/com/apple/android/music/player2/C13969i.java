package com.apple.android.music.player2;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import java.util.Comparator;

/* JADX INFO: renamed from: com.apple.android.music.player2.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13969i<T> implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13967h f48715a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaPlayerTrackInfo f48716b;

    public C13969i(C13967h c13967h, MediaPlayerTrackInfo mediaPlayerTrackInfo) {
        this.f48715a = c13967h;
        this.f48716b = mediaPlayerTrackInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        String languageTag;
        String languageTag2;
        int iCompare = this.f48715a.compare(t9, t10);
        if (iCompare != 0) {
            return iCompare;
        }
        MediaPlayerTrackInfo mediaPlayerTrackInfo = (MediaPlayerTrackInfo) t10;
        boolean z10 = false;
        MediaPlayerTrackInfo mediaPlayerTrackInfo2 = this.f48716b;
        Boolean boolValueOf = Boolean.valueOf(mediaPlayerTrackInfo2 != null && (languageTag2 = mediaPlayerTrackInfo2.getLanguageTag()) != null && languageTag2.equalsIgnoreCase(mediaPlayerTrackInfo.getLanguageTag()) && mediaPlayerTrackInfo2.getType() == mediaPlayerTrackInfo.getType() && mediaPlayerTrackInfo2.getRoleFlags() == mediaPlayerTrackInfo.getRoleFlags());
        MediaPlayerTrackInfo mediaPlayerTrackInfo3 = (MediaPlayerTrackInfo) t9;
        if (mediaPlayerTrackInfo2 != null && (languageTag = mediaPlayerTrackInfo2.getLanguageTag()) != null && languageTag.equalsIgnoreCase(mediaPlayerTrackInfo3.getLanguageTag()) && mediaPlayerTrackInfo2.getType() == mediaPlayerTrackInfo3.getType() && mediaPlayerTrackInfo2.getRoleFlags() == mediaPlayerTrackInfo3.getRoleFlags()) {
            z10 = true;
        }
        return C13017o.m16732g(boolValueOf, Boolean.valueOf(z10));
    }
}
