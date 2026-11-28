package com.apple.android.music.playback.util;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class FailedActionException extends IOException {
    public FailedActionException(String str) {
        super(str);
    }

    public FailedActionException(String str, Throwable th2) {
        super(str, th2);
    }
}
