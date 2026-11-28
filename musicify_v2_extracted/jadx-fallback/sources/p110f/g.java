package p110f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.J f57458a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<p506z0.D, android.app.Activity> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f.g.a f57459a = null;

        static {
                f.g$a r0 = new f.g$a
                r1 = 1
                r0.<init>(r1)
                f.g.a.f57459a = r0
                return
        }

        @Override // p308oi.l
        public final android.app.Activity invoke(p506z0.D r1) {
                r0 = this;
                z0.D r1 = (p506z0.D) r1
                z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
                java.lang.Object r0 = r1.n(r0)
                android.content.Context r0 = (android.content.Context) r0
            La:
                boolean r1 = r0 instanceof android.content.ContextWrapper
                if (r1 == 0) goto L1a
                boolean r1 = r0 instanceof android.app.Activity
                if (r1 == 0) goto L13
                goto L1b
            L13:
                android.content.ContextWrapper r0 = (android.content.ContextWrapper) r0
                android.content.Context r0 = r0.getBaseContext()
                goto La
            L1a:
                r0 = 0
            L1b:
                android.app.Activity r0 = (android.app.Activity) r0
                return r0
        }
    }

    static {
            z0.J r0 = new z0.J
            f.g$a r1 = f.g.a.f57459a
            r0.<init>(r1)
            p110f.g.f57458a = r0
            return
    }
}
