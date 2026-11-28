package com.apple.android.music.common.audioanalysis;

import android.content.Context;
import androidx.work.AbstractC9554c;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p322P7.C4584a;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/common/audioanalysis/AudioAnalysisRefreshWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AudioAnalysisRefreshWorker extends Worker {

    /* JADX INFO: renamed from: a */
    public final C6877d f42536a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioAnalysisRefreshWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(workerParameters, "workerParameters");
        C7858c c7858c = C4087Y.f13770a;
        this.f42536a = C4054H.m6142a(ExecutorC7857b.f26834b);
    }

    @Override // androidx.work.Worker
    public final AbstractC9554c.a doWork() {
        C4101g.m6221c(this.f42536a, null, null, new C4584a(2, null), 3);
        return new AbstractC9554c.a.c();
    }
}
