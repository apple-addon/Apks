package Mc;

import P0.o;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f12415a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0118b f12416b = new C0118b();

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ReentrantLock f12417a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12418b;
    }

    /* JADX INFO: renamed from: Mc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0118b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayDeque f12419a = new ArrayDeque();
    }

    public final void a(String str) {
        a aVar;
        synchronized (this) {
            try {
                Object obj = this.f12415a.get(str);
                o.h(obj, "Argument must not be null");
                aVar = (a) obj;
                int i10 = aVar.f12418b;
                if (i10 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f12418b);
                }
                int i11 = i10 - 1;
                aVar.f12418b = i11;
                if (i11 == 0) {
                    a aVar2 = (a) this.f12415a.remove(str);
                    if (!aVar2.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVar2 + ", safeKey: " + str);
                    }
                    C0118b c0118b = this.f12416b;
                    synchronized (c0118b.f12419a) {
                        try {
                            if (c0118b.f12419a.size() < 10) {
                                c0118b.f12419a.offer(aVar2);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        aVar.f12417a.unlock();
    }
}
