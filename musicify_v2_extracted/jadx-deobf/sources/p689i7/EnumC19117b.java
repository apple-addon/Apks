package p689i7;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.EnumC15503K;

/* JADX INFO: renamed from: i7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC19117b {
    LARGE(EnumC15503K.SMALLEST_WIDTH_TABLET),
    MEDIUM(C13449BR.queueItem),
    SMALL(100);

    private final int widthInPx;

    EnumC19117b(int i10) {
        this.widthInPx = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m25339a() {
        return this.widthInPx;
    }
}
