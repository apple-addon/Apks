package p609e;

import android.window.BackEvent;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: e.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18190a {
    /* JADX INFO: renamed from: a */
    public static float m24208a(BackEvent backEvent) {
        C19981l.m26525g(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    /* JADX INFO: renamed from: b */
    public static int m24209b(BackEvent backEvent) {
        C19981l.m26525g(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    /* JADX INFO: renamed from: c */
    public static float m24210c(BackEvent backEvent) {
        C19981l.m26525g(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    /* JADX INFO: renamed from: d */
    public static float m24211d(BackEvent backEvent) {
        C19981l.m26525g(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
