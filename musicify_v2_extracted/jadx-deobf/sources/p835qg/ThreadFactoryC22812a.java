package p835qg;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import p174I3.RunnableC2233n0;

/* JADX INFO: renamed from: qg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ThreadFactoryC22812a implements ThreadFactory {

    /* JADX INFO: renamed from: e */
    public static final ThreadFactory f76041e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a */
    public final AtomicLong f76042a = new AtomicLong();

    /* JADX INFO: renamed from: b */
    public final String f76043b;

    /* JADX INFO: renamed from: c */
    public final int f76044c;

    /* JADX INFO: renamed from: d */
    public final StrictMode.ThreadPolicy f76045d;

    public ThreadFactoryC22812a(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        this.f76043b = str;
        this.f76044c = i10;
        this.f76045d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = f76041e.newThread(new RunnableC2233n0(this, 1, runnable));
        Locale locale = Locale.ROOT;
        threadNewThread.setName(this.f76043b + " Thread #" + this.f76042a.getAndIncrement());
        return threadNewThread;
    }
}
