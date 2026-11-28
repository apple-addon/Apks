package com.apple.android.music.download.v3.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/download/v3/lyrics/OfflineLyricsBackFillWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OfflineLyricsBackFillWorker extends androidx.work.CoroutineWorker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f43059a = 0;

    static {
            int r0 = Hj.a.f6551d
            r0 = 24
            Hj.c r1 = Hj.c.HOURS
            long r0 = Gj.C1149a.u(r0, r1)
            Hj.c r2 = Hj.c.MINUTES
            Hj.a.t(r0, r2)
            return
    }

    public OfflineLyricsBackFillWorker(android.content.Context r2, androidx.work.WorkerParameters r3) {
            r1 = this;
            java.lang.String r0 = "appContext"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            return
    }

    @Override // androidx.work.CoroutineWorker
    public final java.lang.Object doWork(kotlin.coroutines.Continuation<? super androidx.work.c.a> r1) {
            r0 = this;
            androidx.work.c$a$c r0 = new androidx.work.c$a$c
            r0.<init>()
            return r0
    }
}
