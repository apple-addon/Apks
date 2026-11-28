package com.apple.android.music.playback.util;

import android.os.Message;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class HandlerUtil {
    private HandlerUtil() {
    }

    public static Message packLongIntoMessageArgs(Message message, long j10) {
        message.arg1 = (int) (j10 >> 32);
        message.arg2 = (int) (j10 & 4294967295L);
        return message;
    }

    public static long unpackLongFromMessageArgs(Message message) {
        return (((long) message.arg1) << 32) | (((long) message.arg2) & 4294967295L);
    }
}
