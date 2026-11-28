package A5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.fragment.app.G.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.widget.FrameLayout f319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A5.b f320c;

    public c(A5.b r1, androidx.fragment.app.ComponentCallbacksC2867o r2, android.widget.FrameLayout r3) {
            r0 = this;
            r0.f320c = r1
            r0.f318a = r2
            r0.f319b = r3
            r0.<init>()
            return
    }

    @Override // androidx.fragment.app.G.m
    public final void g(androidx.fragment.app.G r3, androidx.fragment.app.ComponentCallbacksC2867o r4, android.view.View r5, android.os.Bundle r6) {
            r2 = this;
            androidx.fragment.app.o r6 = r2.f318a
            if (r4 != r6) goto L37
            androidx.fragment.app.A r3 = r3.f30893n
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r4 = r3.f30848a
            monitor-enter(r4)
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r6 = r3.f30848a     // Catch: java.lang.Throwable -> L24
            int r6 = r6.size()     // Catch: java.lang.Throwable -> L24
            r0 = 0
        L10:
            if (r0 >= r6) goto L29
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r1 = r3.f30848a     // Catch: java.lang.Throwable -> L24
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L24
            androidx.fragment.app.A$a r1 = (androidx.fragment.app.A.a) r1     // Catch: java.lang.Throwable -> L24
            androidx.fragment.app.G$m r1 = r1.f30850a     // Catch: java.lang.Throwable -> L24
            if (r1 != r2) goto L26
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r3 = r3.f30848a     // Catch: java.lang.Throwable -> L24
            r3.remove(r0)     // Catch: java.lang.Throwable -> L24
            goto L29
        L24:
            r2 = move-exception
            goto L35
        L26:
            int r0 = r0 + 1
            goto L10
        L29:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L24
            A5.b r3 = r2.f320c
            android.widget.FrameLayout r2 = r2.f319b
            r3.getClass()
            A5.b.w(r5, r2)
            return
        L35:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L24
            throw r2
        L37:
            return
    }
}
