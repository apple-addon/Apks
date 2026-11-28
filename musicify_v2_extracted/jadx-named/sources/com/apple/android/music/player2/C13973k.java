package com.apple.android.music.player2;

import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Comparator;

/* JADX INFO: renamed from: com.apple.android.music.player2.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13973k<T> implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13971j f48721a;

    public C13973k(C13971j c13971j) {
        this.f48721a = c13971j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        int iCompare = this.f48721a.compare(t9, t10);
        return iCompare != 0 ? iCompare : Boolean.compare(ExtensionsKt.m19312r((MediaPlayerTrackInfo) t9), ExtensionsKt.m19312r((MediaPlayerTrackInfo) t10));
    }
}
