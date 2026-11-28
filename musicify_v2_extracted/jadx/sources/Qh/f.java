package Qh;

import C3.J;
import com.apple.android.music.library3.librarypin.q;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class f extends AtomicInteger implements zk.c {
    private static final long serialVersionUID = -2189523197179400958L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zk.c f15862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f15863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<zk.c> f15864c = new AtomicReference<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f15865d = new AtomicLong();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicLong f15866e = new AtomicLong();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f15867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15868g;

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        e();
    }

    @Override // zk.c
    public final void cancel() {
        if (this.f15867f) {
            return;
        }
        this.f15867f = true;
        a();
    }

    public final void e() {
        int iAddAndGet = 1;
        long jE = 0;
        zk.c cVar = null;
        do {
            zk.c andSet = this.f15864c.get();
            if (andSet != null) {
                andSet = this.f15864c.getAndSet(null);
            }
            long andSet2 = this.f15865d.get();
            if (andSet2 != 0) {
                andSet2 = this.f15865d.getAndSet(0L);
            }
            long andSet3 = this.f15866e.get();
            if (andSet3 != 0) {
                andSet3 = this.f15866e.getAndSet(0L);
            }
            zk.c cVar2 = this.f15862a;
            if (this.f15867f) {
                if (cVar2 != null) {
                    cVar2.cancel();
                    this.f15862a = null;
                }
                if (andSet != null) {
                    andSet.cancel();
                }
            } else {
                long jE2 = this.f15863b;
                if (jE2 != Long.MAX_VALUE) {
                    jE2 = q.e(jE2, andSet2);
                    if (jE2 != Long.MAX_VALUE) {
                        jE2 -= andSet3;
                        if (jE2 < 0) {
                            Vh.a.a(new Bh.e(J.b(jE2, "More produced than requested: ")));
                            jE2 = 0;
                        }
                    }
                    this.f15863b = jE2;
                }
                if (andSet != null) {
                    this.f15862a = andSet;
                    if (jE2 != 0) {
                        jE = q.e(jE, jE2);
                        cVar = andSet;
                    }
                } else if (cVar2 != null && andSet2 != 0) {
                    jE = q.e(jE, andSet2);
                    cVar = cVar2;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
        if (jE != 0) {
            cVar.s(jE);
        }
    }

    @Override // zk.c
    public final void s(long j10) {
        if (!g.g(j10) || this.f15868g) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            q.d(this.f15865d, j10);
            a();
            return;
        }
        long j11 = this.f15863b;
        if (j11 != Long.MAX_VALUE) {
            long jE = q.e(j11, j10);
            this.f15863b = jE;
            if (jE == Long.MAX_VALUE) {
                this.f15868g = true;
            }
        }
        zk.c cVar = this.f15862a;
        if (decrementAndGet() != 0) {
            e();
        }
        if (cVar != null) {
            cVar.s(j10);
        }
    }
}
