package p359R2;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: R2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC4941a implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f16635a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f16635a);
        thread.setPriority(10);
        return thread;
    }
}
