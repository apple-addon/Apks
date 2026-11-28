package com.google.android.exoplayer2.source;

import p196J4.RunnableC2562E2;
import p835qg.ScheduledExecutorServiceC22820i;
import p835qg.ScheduledFutureC22821j;

/* JADX INFO: renamed from: com.google.android.exoplayer2.source.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC16424d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53985a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f53986b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f53987c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f53988d;

    public /* synthetic */ RunnableC16424d(Object obj, Object obj2, Object obj3, int i10) {
        this.f53985a = i10;
        this.f53986b = obj;
        this.f53987c = obj2;
        this.f53988d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f53985a) {
            case 0:
                ((MediaSourceEventListener.EventDispatcher) this.f53986b).lambda$mediaPeriodCreated$0((MediaSourceEventListener) this.f53987c, (MediaSource.MediaPeriodId) this.f53988d);
                break;
            default:
                ScheduledExecutorServiceC22820i scheduledExecutorServiceC22820i = (ScheduledExecutorServiceC22820i) this.f53986b;
                scheduledExecutorServiceC22820i.f76072a.execute(new RunnableC2562E2((Runnable) this.f53987c, 2, (ScheduledFutureC22821j.a) this.f53988d));
                break;
        }
    }
}
