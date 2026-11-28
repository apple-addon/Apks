package com.apple.android.music.player2;

import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import java.text.Collator;
import java.util.Comparator;

/* JADX INFO: renamed from: com.apple.android.music.player2.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3993j<T> implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3992i f47431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Collator f47432b;

    public C3993j(C3992i c3992i, Collator collator) {
        this.f47431a = c3992i;
        this.f47432b = collator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        int iCompare = this.f47431a.compare(t9, t10);
        if (iCompare != 0) {
            return iCompare;
        }
        MediaPlayerTrackInfo mediaPlayerTrackInfo = (MediaPlayerTrackInfo) t10;
        String displayName = ((MediaPlayerTrackInfo) t9).getDisplayName();
        if (displayName == null) {
            displayName = "";
        }
        String strC = Gj.w.C(displayName, '(', (char) 65535);
        String displayName2 = mediaPlayerTrackInfo.getDisplayName();
        return this.f47432b.compare(strC, Gj.w.C(displayName2 != null ? displayName2 : "", '(', (char) 65535));
    }
}
