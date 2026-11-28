package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class InvalidQueueItemException extends java.io.IOException {
    public InvalidQueueItemException(int r3) {
            r2 = this;
            java.lang.String r0 = "The playback queue item at index "
            java.lang.String r1 = " is invalid"
            java.lang.String r3 = J3.C1358q.d(r3, r0, r1)
            r2.<init>(r3)
            return
    }
}
