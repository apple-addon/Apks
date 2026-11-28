package p462wg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final wg.i.a f82337d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p462wg.b f82338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p462wg.b f82339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p462wg.b f82340c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public static void a(p308oi.a r0, p308oi.a r1) {
                java.lang.Object r0 = r0.invoke()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 != 0) goto L1a
                java.lang.Object r0 = r1.invoke()
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String r0 = "FirebaseCrashlytics"
                r1 = 3
                android.util.Log.isLoggable(r0, r1)
                wg.i$a r0 = p462wg.i.f82337d
            L1a:
                return
        }

        public static java.lang.String b() {
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                java.lang.String r0 = r0.getName()
                return r0
        }
    }

    static {
            wg.i$a r0 = new wg.i$a
            r0.<init>()
            p462wg.i.f82337d = r0
            return
    }

    public i(java.util.concurrent.ExecutorService r2, java.util.concurrent.ExecutorService r3) {
            r1 = this;
            java.lang.String r0 = "backgroundExecutorService"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "blockingExecutorService"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            wg.b r0 = new wg.b
            r0.<init>(r2)
            r1.f82338a = r0
            wg.b r0 = new wg.b
            r0.<init>(r2)
            r1.f82339b = r0
            r2 = 0
            Ve.n.e(r2)
            wg.b r2 = new wg.b
            r2.<init>(r3)
            r1.f82340c = r2
            return
    }

    public static final void a() {
            wg.i$a r2 = p462wg.i.f82337d
            r2.getClass()
            wg.c r0 = new wg.c
            java.lang.String r5 = "isBackgroundThread()Z"
            r6 = 0
            r1 = 0
            java.lang.Class<wg.i$a> r3 = wg.i.a.class
            java.lang.String r4 = "isBackgroundThread"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            wg.d r1 = p462wg.d.f82334a
            wg.i.a.a(r0, r1)
            return
    }
}
