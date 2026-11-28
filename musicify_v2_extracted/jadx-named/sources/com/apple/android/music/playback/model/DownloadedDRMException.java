package com.apple.android.music.playback.model;

import java.io.IOException;
import p000A.C0001b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadedDRMException extends IOException {
    public DownloadedDRMException(String str) {
        super(C0001b.m5e("There has been a DRM error when playing a downloaded ", str));
    }
}
