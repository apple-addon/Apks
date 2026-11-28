package com.apple.android.music.player2;

import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Comparator;

/* JADX INFO: renamed from: com.apple.android.music.player2.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3994k<T> implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3993j f47435a;

    public C3994k(C3993j c3993j) {
        this.f47435a = c3993j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        int iCompare = this.f47435a.compare(t9, t10);
        return iCompare != 0 ? iCompare : Boolean.compare(ExtensionsKt.r((MediaPlayerTrackInfo) t9), ExtensionsKt.r((MediaPlayerTrackInfo) t10));
    }
}
