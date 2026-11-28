package Ph;

import E0.x;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p522zh.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d<T, U, V> extends x implements f<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f15476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f15477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Yh.a f15478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Nh.a f15479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f15480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f15481g;

    public d(Yh.a aVar, Nh.a aVar2) {
        super(1);
        this.f15476b = new AtomicInteger();
        this.f15477c = new AtomicLong();
        this.f15478d = aVar;
        this.f15479e = aVar2;
    }

    public abstract void r(Yh.a aVar, Object obj);

    public final boolean t() {
        return this.f15476b.getAndIncrement() == 0;
    }

    public final void u(Object obj, Ah.b bVar) {
        Yh.a aVar = this.f15478d;
        Nh.a aVar2 = this.f15479e;
        AtomicInteger atomicInteger = this.f15476b;
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            long j10 = this.f15477c.get();
            if (j10 == 0) {
                this.f15480f = true;
                bVar.dispose();
                aVar.onError(new Bh.c("Could not emit value due to lack of requests"));
                return;
            } else if (aVar2.isEmpty()) {
                r(aVar, obj);
                if (j10 != Long.MAX_VALUE) {
                    this.f15477c.addAndGet(-1L);
                }
                if (this.f15476b.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                aVar2.offer(obj);
            }
        } else {
            aVar2.offer(obj);
            if (!t()) {
                return;
            }
        }
        Qd.b.f(aVar2, aVar, bVar, this);
    }
}
