package androidx.glance.appwidget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/glance/appwidget/UnmanagedSessionReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "a", "glance-appwidget"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class UnmanagedSessionReceiver extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.glance.appwidget.UnmanagedSessionReceiver.a f31179a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @android.annotation.SuppressLint({"PrimitiveInCollection"})
    public static final java.util.LinkedHashMap f31180b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: androidx.glance.appwidget.UnmanagedSessionReceiver$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0358a {
        }

        public static void a(int r2) {
                androidx.glance.appwidget.UnmanagedSessionReceiver$a r0 = androidx.glance.appwidget.UnmanagedSessionReceiver.f31179a
                monitor-enter(r0)
                java.util.LinkedHashMap r1 = androidx.glance.appwidget.UnmanagedSessionReceiver.f31180b     // Catch: java.lang.Throwable -> L11
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L11
                java.lang.Object r2 = r1.get(r2)     // Catch: java.lang.Throwable -> L11
                androidx.glance.appwidget.UnmanagedSessionReceiver$a$a r2 = (androidx.glance.appwidget.UnmanagedSessionReceiver.a.C0358a) r2     // Catch: java.lang.Throwable -> L11
                monitor-exit(r0)
                return
            L11:
                r2 = move-exception
                monitor-exit(r0)
                throw r2
        }
    }

    static {
            androidx.glance.appwidget.UnmanagedSessionReceiver$a r0 = new androidx.glance.appwidget.UnmanagedSessionReceiver$a
            r0.<init>()
            androidx.glance.appwidget.UnmanagedSessionReceiver.f31179a = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            androidx.glance.appwidget.UnmanagedSessionReceiver.f31180b = r0
            return
    }

    public UnmanagedSessionReceiver() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r1, android.content.Intent r2) {
            r0 = this;
            if (r2 == 0) goto L33
            java.lang.String r0 = r2.getAction()
            java.lang.String r1 = "ACTION_TRIGGER_LAMBDA"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L33
            java.lang.String r0 = "EXTRA_ACTION_KEY"
            java.lang.String r0 = r2.getStringExtra(r0)
            if (r0 == 0) goto L2b
            java.lang.String r0 = "EXTRA_APPWIDGET_ID"
            r1 = -1
            int r0 = r2.getIntExtra(r0, r1)
            if (r0 == r1) goto L23
            androidx.glance.appwidget.UnmanagedSessionReceiver.a.a(r0)
            return
        L23:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Intent is missing AppWidgetId extra"
            r0.<init>(r1)
            throw r0
        L2b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Intent is missing ActionKey extra"
            r0.<init>(r1)
            throw r0
        L33:
            return
    }
}
