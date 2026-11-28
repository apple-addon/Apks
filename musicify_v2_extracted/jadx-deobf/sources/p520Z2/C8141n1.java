package p520Z2;

import android.os.Trace;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: Z2.n1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8141n1 {

    /* JADX INFO: renamed from: a */
    public static final AtomicBoolean f28225a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public static void m10668a() {
        if (f28225a.get()) {
            Trace.endAsyncSection("GlanceAppWidget::update", 0);
        }
    }
}
