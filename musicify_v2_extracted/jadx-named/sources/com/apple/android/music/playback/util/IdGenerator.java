package com.apple.android.music.playback.util;

import java.nio.ByteBuffer;
import java.security.SecureRandom;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class IdGenerator {
    private final SecureRandom secureRandom = new SecureRandom();
    private final ByteBuffer buffer = ByteBuffer.allocate(8);

    public synchronized long generateId() {
        long j10;
        j10 = 0;
        while (j10 == 0) {
            this.secureRandom.nextBytes(this.buffer.array());
            j10 = this.buffer.getLong(0);
        }
        return j10;
    }
}
