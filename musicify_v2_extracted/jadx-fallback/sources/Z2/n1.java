package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicBoolean f27832a = null;

    static {
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            Z2.n1.f27832a = r0
            return
    }

    public static void a() {
            java.util.concurrent.atomic.AtomicBoolean r0 = Z2.n1.f27832a
            boolean r0 = r0.get()
            if (r0 == 0) goto Le
            java.lang.String r0 = "GlanceAppWidget::update"
            r1 = 0
            android.os.Trace.endAsyncSection(r0, r1)
        Le:
            return
    }
}
