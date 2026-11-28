package p332Ph;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p017Ah.InterfaceC0136b;
import p039Bh.C0405c;
import p088E0.C0938x;
import p1000zh.InterfaceC25920f;
import p290Nh.C4001a;
import p349Qd.C4787b;
import p514Yh.C7995a;

/* JADX INFO: renamed from: Ph.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4666d<T, U, V> extends C0938x implements InterfaceC25920f<T> {

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f15668b;

    /* JADX INFO: renamed from: c */
    public final AtomicLong f15669c;

    /* JADX INFO: renamed from: d */
    public final C7995a f15670d;

    /* JADX INFO: renamed from: e */
    public final C4001a f15671e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f15672f;

    /* JADX INFO: renamed from: g */
    public volatile boolean f15673g;

    public AbstractC4666d(C7995a c7995a, C4001a c4001a) {
        super(1);
        this.f15668b = new AtomicInteger();
        this.f15669c = new AtomicLong();
        this.f15670d = c7995a;
        this.f15671e = c4001a;
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo3786r(C7995a c7995a, Object obj);

    /* JADX INFO: renamed from: t */
    public final boolean m6918t() {
        return this.f15668b.getAndIncrement() == 0;
    }

    /* JADX INFO: renamed from: u */
    public final void m6919u(Object obj, InterfaceC0136b interfaceC0136b) {
        C7995a c7995a = this.f15670d;
        C4001a c4001a = this.f15671e;
        AtomicInteger atomicInteger = this.f15668b;
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            long j10 = this.f15669c.get();
            if (j10 == 0) {
                this.f15672f = true;
                interfaceC0136b.dispose();
                c7995a.onError(new C0405c("Could not emit value due to lack of requests"));
                return;
            } else if (c4001a.isEmpty()) {
                mo3786r(c7995a, obj);
                if (j10 != Long.MAX_VALUE) {
                    this.f15669c.addAndGet(-1L);
                }
                if (this.f15668b.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                c4001a.offer(obj);
            }
        } else {
            c4001a.offer(obj);
            if (!m6918t()) {
                return;
            }
        }
        C4787b.m7062f(c4001a, c7995a, interfaceC0136b, this);
    }
}
