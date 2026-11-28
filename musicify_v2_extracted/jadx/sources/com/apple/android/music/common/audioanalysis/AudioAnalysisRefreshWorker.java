package com.apple.android.music.common.audioanalysis;

import Nj.C1699g;
import Nj.H;
import Nj.Y;
import P7.a;
import Uj.C2505d;
import Xj.b;
import Xj.c;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/common/audioanalysis/AudioAnalysisRefreshWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioAnalysisRefreshWorker extends Worker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2505d f41344a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioAnalysisRefreshWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        l.g(context, "context");
        l.g(workerParameters, "workerParameters");
        c cVar = Y.f13596a;
        this.f41344a = H.a(b.f26480b);
    }

    @Override // androidx.work.Worker
    public final androidx.work.c.a doWork() {
        C1699g.c(this.f41344a, null, null, new a(2, null), 3);
        return new androidx.work.c.a.C0409c();
    }
}
