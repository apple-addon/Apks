package com.apple.android.music.player2;

import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import java.text.Collator;
import java.util.Comparator;
import p149Gj.C1732w;

/* JADX INFO: renamed from: com.apple.android.music.player2.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13971j<T> implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13969i f48717a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Collator f48718b;

    public C13971j(C13969i c13969i, Collator collator) {
        this.f48717a = c13969i;
        this.f48718b = collator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        int iCompare = this.f48717a.compare(t9, t10);
        if (iCompare != 0) {
            return iCompare;
        }
        MediaPlayerTrackInfo mediaPlayerTrackInfo = (MediaPlayerTrackInfo) t10;
        String displayName = ((MediaPlayerTrackInfo) t9).getDisplayName();
        if (displayName == null) {
            displayName = "";
        }
        String strM2971C = C1732w.m2971C(displayName, '(', (char) 65535);
        String displayName2 = mediaPlayerTrackInfo.getDisplayName();
        return this.f48718b.compare(strM2971C, C1732w.m2971C(displayName2 != null ? displayName2 : "", '(', (char) 65535));
    }
}
