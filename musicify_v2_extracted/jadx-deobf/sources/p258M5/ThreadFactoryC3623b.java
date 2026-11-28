package p258M5;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.C19981l;
import p133G3.C1491f;

/* JADX INFO: renamed from: M5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC3623b implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f12403a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f12404b;

    public ThreadFactoryC3623b(boolean z10) {
        this.f12404b = z10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        C19981l.m26525g(runnable, "runnable");
        StringBuilder sbM2562c = C1491f.m2562c(this.f12404b ? "WM.task-" : "androidx.work-");
        sbM2562c.append(this.f12403a.incrementAndGet());
        return new Thread(runnable, sbM2562c.toString());
    }
}
