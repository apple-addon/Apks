package Z2;

import android.os.Trace;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f27832a = new AtomicBoolean(false);

    public static void a() {
        if (f27832a.get()) {
            Trace.endAsyncSection("GlanceAppWidget::update", 0);
        }
    }
}
