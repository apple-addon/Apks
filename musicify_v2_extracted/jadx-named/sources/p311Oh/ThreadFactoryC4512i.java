package p311Oh;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import p195J3.C2446B;

/* JADX INFO: renamed from: Oh.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ThreadFactoryC4512i extends AtomicLong implements ThreadFactory {
    private static final long serialVersionUID = -7789753024099756196L;

    /* JADX INFO: renamed from: a */
    public final String f15318a;

    /* JADX INFO: renamed from: b */
    public final int f15319b;

    /* JADX INFO: renamed from: c */
    public final boolean f15320c;

    /* JADX INFO: renamed from: Oh.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Thread {
    }

    public ThreadFactoryC4512i(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f15318a + '-' + incrementAndGet();
        Thread aVar = this.f15320c ? new a(runnable, str) : new Thread(runnable, str);
        aVar.setPriority(this.f15319b);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return C2446B.m3847a(new StringBuilder("RxThreadFactory["), this.f15318a, "]");
    }

    public ThreadFactoryC4512i(String str, int i10, boolean z10) {
        this.f15318a = str;
        this.f15319b = i10;
        this.f15320c = z10;
    }
}
