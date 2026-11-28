package p212K;

import android.view.ViewConfiguration;

/* JADX INFO: renamed from: K.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3008f0 {

    /* JADX INFO: renamed from: a */
    public static final float f9782a = ViewConfiguration.getScrollFriction();

    /* JADX INFO: renamed from: b */
    public static final double f9783b;

    /* JADX INFO: renamed from: c */
    public static final double f9784c;

    static {
        double dLog = Math.log(0.78d) / Math.log(0.9d);
        f9783b = dLog;
        f9784c = dLog - 1.0d;
    }
}
