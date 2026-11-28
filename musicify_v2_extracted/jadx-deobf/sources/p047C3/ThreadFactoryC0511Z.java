package p047C3;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: C3.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC0511Z implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f1697a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.f1697a);
    }
}
