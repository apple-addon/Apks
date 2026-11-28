package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class HandlerUtil {
    private HandlerUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static android.os.Message packLongIntoMessageArgs(android.os.Message r2, long r3) {
            r0 = 32
            long r0 = r3 >> r0
            int r0 = (int) r0
            r2.arg1 = r0
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r0
            int r3 = (int) r3
            r2.arg2 = r3
            return r2
    }

    public static long unpackLongFromMessageArgs(android.os.Message r6) {
            int r0 = r6.arg1
            long r0 = (long) r0
            r2 = 32
            long r0 = r0 << r2
            int r6 = r6.arg2
            long r2 = (long) r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            return r0
    }
}
