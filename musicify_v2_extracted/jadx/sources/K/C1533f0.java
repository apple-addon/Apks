package K;

import android.view.ViewConfiguration;

/* JADX INFO: renamed from: K.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1533f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f9670a = ViewConfiguration.getScrollFriction();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final double f9671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final double f9672c;

    static {
        double dLog = Math.log(0.78d) / Math.log(0.9d);
        f9671b = dLog;
        f9672c = dLog - 1.0d;
    }
}
