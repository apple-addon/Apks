package com.apple.android.music.playback.model;

import J3.C1358q;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class InvalidQueueItemException extends IOException {
    public InvalidQueueItemException(int i10) {
        super(C1358q.d(i10, "The playback queue item at index ", " is invalid"));
    }
}
