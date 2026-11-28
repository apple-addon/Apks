package p884te;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import ne.C20856m;
import p304Oa.RunnableC4434k;

/* JADX INFO: renamed from: te.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ThreadFactoryC23327b implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final String f77993a;

    /* JADX INFO: renamed from: b */
    public final ThreadFactory f77994b = Executors.defaultThreadFactory();

    public ThreadFactoryC23327b(String str) {
        C20856m.m27428i(str, "Name must not be null");
        this.f77993a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f77994b.newThread(new RunnableC4434k(runnable, 1));
        threadNewThread.setName(this.f77993a);
        return threadNewThread;
    }
}
