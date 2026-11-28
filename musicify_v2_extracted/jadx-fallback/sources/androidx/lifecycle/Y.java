package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.D f31514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.Handler f31515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.lifecycle.Y.a f31516c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.lifecycle.D f31517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.lifecycle.AbstractC2922u.a f31518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f31519c;

        public a(androidx.lifecycle.D r2, androidx.lifecycle.AbstractC2922u.a r3) {
                r1 = this;
                java.lang.String r0 = "registry"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "event"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f31517a = r2
                r1.f31518b = r3
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                boolean r0 = r2.f31519c
                if (r0 != 0) goto Le
                androidx.lifecycle.D r0 = r2.f31517a
                androidx.lifecycle.u$a r1 = r2.f31518b
                r0.g(r1)
                r0 = 1
                r2.f31519c = r0
            Le:
                return
        }
    }

    public Y(androidx.lifecycle.F r2) {
            r1 = this;
            r1.<init>()
            androidx.lifecycle.D r0 = new androidx.lifecycle.D
            r0.<init>(r2)
            r1.f31514a = r0
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r2.<init>(r0)
            r1.f31515b = r2
            return
    }

    public final void a(androidx.lifecycle.AbstractC2922u.a r3) {
            r2 = this;
            androidx.lifecycle.Y$a r0 = r2.f31516c
            if (r0 == 0) goto L7
            r0.run()
        L7:
            androidx.lifecycle.Y$a r0 = new androidx.lifecycle.Y$a
            androidx.lifecycle.D r1 = r2.f31514a
            r0.<init>(r1, r3)
            r2.f31516c = r0
            android.os.Handler r2 = r2.f31515b
            r2.postAtFrontOfQueue(r0)
            return
    }
}
