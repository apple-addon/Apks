package p179i7;

import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public enum b {
    LARGE(K.SMALLEST_WIDTH_TABLET),
    MEDIUM(BR.queueItem),
    SMALL(100);

    private final int widthInPx;

    b(int i10) {
        this.widthInPx = i10;
    }

    public final int a() {
        return this.widthInPx;
    }
}
