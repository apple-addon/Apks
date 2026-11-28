package p199j7;

import com.google.android.exoplayer2.offline.DownloadRequest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public enum a {
    va("va"),
    vb("vb"),
    vc("vc"),
    vd("vd"),
    RADIO_CROP("rc"),
    BOUNDED_BOX("bb"),
    CONSTRAINED_HEIGHT("h"),
    CONSTRAINED_WIDTH("w"),
    SQUARE_CENTER_CROP("cc"),
    SPECIFIC_RECTANGLE("sr"),
    SOURCE_SIZE(DownloadRequest.TYPE_SS),
    FC_CROP_270("fa"),
    FC_CROP_FE("fe"),
    FC_CROP_44("fb"),
    EDITORIAL_OVERRIDE("eo"),
    FLIP_BLUR_HERO("AMRply.TAI02"),
    FLIP_BLUR_NON_HERO("AMRply.TAAF01");

    private String shortCode;

    a(String str) {
        this.shortCode = str;
    }

    public final String a() {
        return this.shortCode;
    }
}
