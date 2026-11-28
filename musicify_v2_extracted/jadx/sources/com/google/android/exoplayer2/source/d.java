package com.google.android.exoplayer2.source;

import J4.E2;
import p345qg.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f52560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f52561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f52562d;

    public /* synthetic */ d(Object obj, Object obj2, Object obj3, int i10) {
        this.f52559a = i10;
        this.f52560b = obj;
        this.f52561c = obj2;
        this.f52562d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52559a) {
            case 0:
                ((MediaSourceEventListener.EventDispatcher) this.f52560b).lambda$mediaPeriodCreated$0((MediaSourceEventListener) this.f52561c, (MediaSource.MediaPeriodId) this.f52562d);
                break;
            default:
                p345qg.i iVar = (p345qg.i) this.f52560b;
                iVar.f74358a.execute(new E2((Runnable) this.f52561c, 2, (j.a) this.f52562d));
                break;
        }
    }
}
