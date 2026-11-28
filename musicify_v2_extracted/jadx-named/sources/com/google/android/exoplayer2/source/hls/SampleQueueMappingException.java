package com.google.android.exoplayer2.source.hls;

import java.io.IOException;
import p118F9.C1364j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SampleQueueMappingException extends IOException {
    public SampleQueueMappingException(String str) {
        super(C1364j.m2297c("Unable to bind a sample queue to TrackGroup with mime type ", str, "."));
    }
}
