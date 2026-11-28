package p265Mc;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;
import p315P0.C4569o;

/* JADX INFO: renamed from: Mc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3695b {

    /* JADX INFO: renamed from: a */
    public final HashMap f12567a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final b f12568b = new b();

    /* JADX INFO: renamed from: Mc.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final ReentrantLock f12569a = new ReentrantLock();

        /* JADX INFO: renamed from: b */
        public int f12570b;
    }

    /* JADX INFO: renamed from: Mc.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final ArrayDeque f12571a = new ArrayDeque();
    }

    /* JADX INFO: renamed from: a */
    public final void m5719a(String str) {
        a aVar;
        synchronized (this) {
            try {
                Object obj = this.f12567a.get(str);
                C4569o.m6867h(obj, "Argument must not be null");
                aVar = (a) obj;
                int i10 = aVar.f12570b;
                if (i10 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f12570b);
                }
                int i11 = i10 - 1;
                aVar.f12570b = i11;
                if (i11 == 0) {
                    a aVar2 = (a) this.f12567a.remove(str);
                    if (!aVar2.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVar2 + ", safeKey: " + str);
                    }
                    b bVar = this.f12568b;
                    synchronized (bVar.f12571a) {
                        try {
                            if (bVar.f12571a.size() < 10) {
                                bVar.f12571a.offer(aVar2);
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
        aVar.f12569a.unlock();
    }
}
