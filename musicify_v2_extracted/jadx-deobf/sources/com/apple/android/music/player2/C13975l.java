package com.apple.android.music.player2;

import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.google.android.exoplayer2.util.Log;
import java.util.Comparator;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.player2.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13975l<T> implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13973k f48722a;

    public C13975l(C13973k c13973k) {
        this.f48722a = c13973k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.Map] */
    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        int iCompare = this.f48722a.compare(t9, t10);
        if (iCompare != 0) {
            return iCompare;
        }
        MediaPlayerTrackInfo mediaPlayerTrackInfo = (MediaPlayerTrackInfo) t10;
        ?? r10 = FullScreenVideoViewModel.C13929b.f48525c;
        Integer num = (Integer) r10.get(Integer.valueOf(((MediaPlayerTrackInfo) t9).getType()));
        int iIntValue = Log.LOG_LEVEL_OFF;
        int iIntValue2 = num != null ? num.intValue() : Integer.MAX_VALUE;
        Integer num2 = (Integer) r10.get(Integer.valueOf(mediaPlayerTrackInfo.getType()));
        if (num2 != null) {
            iIntValue = num2.intValue();
        }
        return C19981l.m26526h(iIntValue2, iIntValue);
    }
}
