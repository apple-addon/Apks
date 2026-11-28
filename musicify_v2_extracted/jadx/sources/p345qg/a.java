package p345qg;

import I3.n0;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements ThreadFactory {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadFactory f74327e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f74328a = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f74329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StrictMode.ThreadPolicy f74331d;

    public a(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        this.f74329b = str;
        this.f74330c = i10;
        this.f74331d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = f74327e.newThread(new n0(this, 1, runnable));
        Locale locale = Locale.ROOT;
        threadNewThread.setName(this.f74329b + " Thread #" + this.f74328a.getAndIncrement());
        return threadNewThread;
    }
}
