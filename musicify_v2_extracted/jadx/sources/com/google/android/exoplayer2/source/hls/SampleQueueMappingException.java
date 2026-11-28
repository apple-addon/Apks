package com.google.android.exoplayer2.source.hls;

import F9.j;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SampleQueueMappingException extends IOException {
    public SampleQueueMappingException(String str) {
        super(j.c("Unable to bind a sample queue to TrackGroup with mime type ", str, "."));
    }
}
