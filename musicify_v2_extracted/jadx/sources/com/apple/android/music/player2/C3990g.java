package com.apple.android.music.player2;

import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import java.util.Comparator;

/* JADX INFO: renamed from: com.apple.android.music.player2.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3990g<T> implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f47414a;

    public C3990g(String str) {
        this.f47414a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        String languageTag = ((MediaPlayerTrackInfo) t10).getLanguageTag();
        String str = this.f47414a;
        return com.apple.android.music.library3.librarypin.o.g(Boolean.valueOf(Gj.w.y(str, languageTag, true)), Boolean.valueOf(Gj.w.y(str, ((MediaPlayerTrackInfo) t9).getLanguageTag(), true)));
    }
}
