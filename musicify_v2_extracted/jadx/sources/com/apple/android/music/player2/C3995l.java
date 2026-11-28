package com.apple.android.music.player2;

import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.google.android.exoplayer2.util.Log;
import java.util.Comparator;

/* JADX INFO: renamed from: com.apple.android.music.player2.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3995l<T> implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3994k f47436a;

    public C3995l(C3994k c3994k) {
        this.f47436a = c3994k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.Map] */
    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        int iCompare = this.f47436a.compare(t9, t10);
        if (iCompare != 0) {
            return iCompare;
        }
        MediaPlayerTrackInfo mediaPlayerTrackInfo = (MediaPlayerTrackInfo) t10;
        ?? r10 = FullScreenVideoViewModel.b.f47245c;
        Integer num = (Integer) r10.get(Integer.valueOf(((MediaPlayerTrackInfo) t9).getType()));
        int iIntValue = Log.LOG_LEVEL_OFF;
        int iIntValue2 = num != null ? num.intValue() : Integer.MAX_VALUE;
        Integer num2 = (Integer) r10.get(Integer.valueOf(mediaPlayerTrackInfo.getType()));
        if (num2 != null) {
            iIntValue = num2.intValue();
        }
        return kotlin.jvm.internal.l.h(iIntValue2, iIntValue);
    }
}
