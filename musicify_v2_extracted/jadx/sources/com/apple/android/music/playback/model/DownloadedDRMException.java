package com.apple.android.music.playback.model;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadedDRMException extends IOException {
    public DownloadedDRMException(String str) {
        super(A.b.e("There has been a DRM error when playing a downloaded ", str));
    }
}
