package p353Qh;

import com.apple.android.music.library3.librarypin.C13019q;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p039Bh.C0407e;
import p047C3.C0496J;
import p1003zk.InterfaceC25951c;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Qh.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4809f extends AtomicInteger implements InterfaceC25951c {
    private static final long serialVersionUID = -2189523197179400958L;

    /* JADX INFO: renamed from: a */
    public InterfaceC25951c f16059a;

    /* JADX INFO: renamed from: b */
    public long f16060b;

    /* JADX INFO: renamed from: c */
    public final AtomicReference<InterfaceC25951c> f16061c = new AtomicReference<>();

    /* JADX INFO: renamed from: d */
    public final AtomicLong f16062d = new AtomicLong();

    /* JADX INFO: renamed from: e */
    public final AtomicLong f16063e = new AtomicLong();

    /* JADX INFO: renamed from: f */
    public volatile boolean f16064f;

    /* JADX INFO: renamed from: g */
    public boolean f16065g;

    /* JADX INFO: renamed from: a */
    public final void m7086a() {
        if (getAndIncrement() != 0) {
            return;
        }
        m7087e();
    }

    @Override // p1003zk.InterfaceC25951c
    public final void cancel() {
        if (this.f16064f) {
            return;
        }
        this.f16064f = true;
        m7086a();
    }

    /* JADX INFO: renamed from: e */
    public final void m7087e() {
        int iAddAndGet = 1;
        long jM16757e = 0;
        InterfaceC25951c interfaceC25951c = null;
        do {
            InterfaceC25951c andSet = this.f16061c.get();
            if (andSet != null) {
                andSet = this.f16061c.getAndSet(null);
            }
            long andSet2 = this.f16062d.get();
            if (andSet2 != 0) {
                andSet2 = this.f16062d.getAndSet(0L);
            }
            long andSet3 = this.f16063e.get();
            if (andSet3 != 0) {
                andSet3 = this.f16063e.getAndSet(0L);
            }
            InterfaceC25951c interfaceC25951c2 = this.f16059a;
            if (this.f16064f) {
                if (interfaceC25951c2 != null) {
                    interfaceC25951c2.cancel();
                    this.f16059a = null;
                }
                if (andSet != null) {
                    andSet.cancel();
                }
            } else {
                long jM16757e2 = this.f16060b;
                if (jM16757e2 != Long.MAX_VALUE) {
                    jM16757e2 = C13019q.m16757e(jM16757e2, andSet2);
                    if (jM16757e2 != Long.MAX_VALUE) {
                        jM16757e2 -= andSet3;
                        if (jM16757e2 < 0) {
                            C7220a.m9702a(new C0407e(C0496J.m865b(jM16757e2, "More produced than requested: ")));
                            jM16757e2 = 0;
                        }
                    }
                    this.f16060b = jM16757e2;
                }
                if (andSet != null) {
                    this.f16059a = andSet;
                    if (jM16757e2 != 0) {
                        jM16757e = C13019q.m16757e(jM16757e, jM16757e2);
                        interfaceC25951c = andSet;
                    }
                } else if (interfaceC25951c2 != null && andSet2 != 0) {
                    jM16757e = C13019q.m16757e(jM16757e, andSet2);
                    interfaceC25951c = interfaceC25951c2;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
        if (jM16757e != 0) {
            interfaceC25951c.mo3783s(jM16757e);
        }
    }

    @Override // p1003zk.InterfaceC25951c
    /* JADX INFO: renamed from: s */
    public final void mo3783s(long j10) {
        if (!EnumC4810g.m7090g(j10) || this.f16065g) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            C13019q.m16756d(this.f16062d, j10);
            m7086a();
            return;
        }
        long j11 = this.f16060b;
        if (j11 != Long.MAX_VALUE) {
            long jM16757e = C13019q.m16757e(j11, j10);
            this.f16060b = jM16757e;
            if (jM16757e == Long.MAX_VALUE) {
                this.f16065g = true;
            }
        }
        InterfaceC25951c interfaceC25951c = this.f16059a;
        if (decrementAndGet() != 0) {
            m7087e();
        }
        if (interfaceC25951c != null) {
            interfaceC25951c.mo3783s(j10);
        }
    }
}
