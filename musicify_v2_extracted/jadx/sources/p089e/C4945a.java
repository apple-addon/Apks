package p089e;

import android.window.BackEvent;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: e.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4945a {
    public static float a(BackEvent backEvent) {
        l.g(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public static int b(BackEvent backEvent) {
        l.g(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public static float c(BackEvent backEvent) {
        l.g(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public static float d(BackEvent backEvent) {
        l.g(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
