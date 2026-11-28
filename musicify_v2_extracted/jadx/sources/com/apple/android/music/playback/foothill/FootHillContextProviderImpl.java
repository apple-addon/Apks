package com.apple.android.music.playback.foothill;

import D1.v;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/foothill/FootHillContextProviderImpl;", "Lcom/apple/android/music/playback/foothill/FootHillContextProvider;", "<init>", "()V", "contextIdentitifer", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FootHillContextProviderImpl implements FootHillContextProvider {
    @Override // com.apple.android.music.playback.foothill.FootHillContextProvider
    public int contextIdentitifer() {
        Integer numB = v.e().h().f64311b.b();
        if (numB != null) {
            return numB.intValue();
        }
        return -1;
    }
}
