package com.apple.android.music.playback.model;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadedRendererException extends IOException {
    public DownloadedRendererException(String str) {
        super(A.b.e("There has been a renderer exception while playing a downloaded item ", str));
    }
}
