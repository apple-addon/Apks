package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f12250b;

    public /* synthetic */ I(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f12249a = r2
            r0.f12250b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            r0 = 1
            java.lang.Object r1 = r2.f12250b
            int r2 = r2.f12249a
            switch(r2) {
                case 0: goto L21;
                case 1: goto L1b;
                case 2: goto Le;
                default: goto L8;
            }
        L8:
            tf.d r1 = (p404tf.d) r1
            r1.a(r0)
            return
        Le:
            e.i$d r1 = (e.i.d) r1
            java.lang.Runnable r2 = r1.f57019b
            if (r2 == 0) goto L1a
            r2.run()
            r2 = 0
            r1.f57019b = r2
        L1a:
            return
        L1b:
            com.apple.android.music.common.actionsheet.M r1 = (com.apple.android.music.common.actionsheet.M) r1
            com.apple.android.music.utils.ExtensionsKt.w(r1)
            return
        L21:
            java.util.concurrent.atomic.AtomicBoolean r1 = (java.util.concurrent.atomic.AtomicBoolean) r1
            r1.set(r0)
            return
    }
}
