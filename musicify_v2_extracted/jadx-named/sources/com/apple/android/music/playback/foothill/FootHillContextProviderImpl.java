package com.apple.android.music.playback.foothill;

import kotlin.Metadata;
import p067D1.C0767v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/playback/foothill/FootHillContextProviderImpl;", "Lcom/apple/android/music/playback/foothill/FootHillContextProvider;", "<init>", "()V", "contextIdentitifer", "", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FootHillContextProviderImpl implements FootHillContextProvider {
    @Override // com.apple.android.music.playback.foothill.FootHillContextProvider
    public int contextIdentitifer() {
        Integer numM16347b = C0767v.m1394e().m26796h().f65953b.m16347b();
        if (numM16347b != null) {
            return numM16347b.intValue();
        }
        return -1;
    }
}
