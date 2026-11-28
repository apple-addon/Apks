package Oh;

import J3.B;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends AtomicLong implements ThreadFactory {
    private static final long serialVersionUID = -7789753024099756196L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15131c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Thread {
    }

    public i(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f15129a + '-' + incrementAndGet();
        Thread aVar = this.f15131c ? new a(runnable, str) : new Thread(runnable, str);
        aVar.setPriority(this.f15130b);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return B.a(new StringBuilder("RxThreadFactory["), this.f15129a, "]");
    }

    public i(String str, int i10, boolean z10) {
        this.f15129a = str;
        this.f15130b = i10;
        this.f15131c = z10;
    }
}
