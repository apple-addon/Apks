package Ak;

/* JADX INFO: renamed from: Ak.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC0957k implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f661d;

    public /* synthetic */ RunnableC0957k(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f658a = r4
            r0.f659b = r1
            r0.f660c = r2
            r0.f661d = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            int r0 = r3.f658a
            switch(r0) {
                case 0: goto L40;
                case 1: goto L30;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f659b
            o6.e r0 = (p296o6.e) r0
            java.lang.Object r1 = r3.f660c
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r3 = r3.f661d
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.lang.String r2 = "this$0"
            kotlin.jvm.internal.l.g(r0, r2)
            monitor-enter(r0)
            o6.c r2 = r0.f66867g     // Catch: java.lang.Throwable -> L2a
            androidx.paging.T r2 = r2.a()     // Catch: java.lang.Throwable -> L2a
            if (r2 != r1) goto L2c
            java.util.ArrayList<com.airbnb.epoxy.w<?>> r1 = r0.f66864d     // Catch: java.lang.Throwable -> L2a
            r1.clear()     // Catch: java.lang.Throwable -> L2a
            java.util.ArrayList<com.airbnb.epoxy.w<?>> r1 = r0.f66864d     // Catch: java.lang.Throwable -> L2a
            r1.addAll(r3)     // Catch: java.lang.Throwable -> L2a
            goto L2c
        L2a:
            r3 = move-exception
            goto L2e
        L2c:
            monitor-exit(r0)
            return
        L2e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            throw r3
        L30:
            java.lang.Object r0 = r3.f659b
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher) r0
            java.lang.Object r1 = r3.f660c
            com.google.android.exoplayer2.source.MediaSourceEventListener r1 = (com.google.android.exoplayer2.source.MediaSourceEventListener) r1
            java.lang.Object r3 = r3.f661d
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = (com.google.android.exoplayer2.source.MediaSource.MediaPeriodId) r3
            com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.e(r0, r1, r3)
            return
        L40:
            java.lang.Object r0 = r3.f659b
            Ak.l$a$a r0 = (Ak.l.a.C0008a) r0
            Ak.l$a r0 = r0.f666b
            java.lang.Object r1 = r3.f660c
            Ak.f r1 = (Ak.InterfaceC0952f) r1
            java.lang.Object r3 = r3.f661d
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            r1.c(r0, r3)
            return
    }
}
