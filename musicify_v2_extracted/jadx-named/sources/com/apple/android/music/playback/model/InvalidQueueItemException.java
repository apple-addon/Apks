package com.apple.android.music.playback.model;

import java.io.IOException;
import p195J3.C2519q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class InvalidQueueItemException extends IOException {
    public InvalidQueueItemException(int i10) {
        super(C2519q.m4021d(i10, "The playback queue item at index ", " is invalid"));
    }
}
