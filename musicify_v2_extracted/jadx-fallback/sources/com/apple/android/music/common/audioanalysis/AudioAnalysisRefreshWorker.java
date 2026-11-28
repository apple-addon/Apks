package com.apple.android.music.common.audioanalysis;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/common/audioanalysis/AudioAnalysisRefreshWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioAnalysisRefreshWorker extends androidx.work.Worker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uj.C2505d f41344a;

    public AudioAnalysisRefreshWorker(android.content.Context r2, androidx.work.WorkerParameters r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "workerParameters"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Uj.d r2 = Nj.H.a(r2)
            r1.f41344a = r2
            return
    }

    @Override // androidx.work.Worker
    public final androidx.work.c.a doWork() {
            r3 = this;
            Uj.d r3 = r3.f41344a
            P7.a r0 = new P7.a
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            r1 = 3
            Nj.C1699g.c(r3, r2, r2, r0, r1)
            androidx.work.c$a$c r3 = new androidx.work.c$a$c
            r3.<init>()
            return r3
    }
}
