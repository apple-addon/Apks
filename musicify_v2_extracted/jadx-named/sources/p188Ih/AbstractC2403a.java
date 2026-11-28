package p188Ih;

import com.apple.android.music.library3.librarypin.C13019q;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25951c;
import p353Qh.EnumC4810g;

/* JADX INFO: renamed from: Ih.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2403a<T, R> extends AtomicInteger implements InterfaceC25920f<T>, InterfaceC25951c {
    private static final long serialVersionUID = -5050301752721603566L;

    /* JADX INFO: renamed from: a */
    public final InterfaceC25920f f7714a;

    /* JADX INFO: renamed from: b */
    public InterfaceC25951c f7715b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f7716c;

    /* JADX INFO: renamed from: d */
    public Throwable f7717d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f7718e;

    /* JADX INFO: renamed from: f */
    public final AtomicLong f7719f = new AtomicLong();

    /* JADX INFO: renamed from: g */
    public final AtomicReference<R> f7720g = new AtomicReference<>();

    public AbstractC2403a(InterfaceC25920f interfaceC25920f) {
        this.f7714a = interfaceC25920f;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3779a(boolean z10, boolean z11, InterfaceC25920f interfaceC25920f, AtomicReference atomicReference) {
        if (this.f7718e) {
            atomicReference.lazySet(null);
            return true;
        }
        if (!z10) {
            return false;
        }
        Throwable th2 = this.f7717d;
        if (th2 != null) {
            atomicReference.lazySet(null);
            interfaceC25920f.onError(th2);
            return true;
        }
        if (!z11) {
            return false;
        }
        interfaceC25920f.mo3780b();
        return true;
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: b */
    public final void mo3780b() {
        this.f7716c = true;
        m3782e();
    }

    @Override // p1003zk.InterfaceC25951c
    public final void cancel() {
        if (this.f7718e) {
            return;
        }
        this.f7718e = true;
        this.f7715b.cancel();
        if (getAndIncrement() == 0) {
            this.f7720g.lazySet(null);
        }
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: d */
    public final void mo3781d(InterfaceC25951c interfaceC25951c) {
        if (EnumC4810g.m7091n(this.f7715b, interfaceC25951c)) {
            this.f7715b = interfaceC25951c;
            this.f7714a.mo3781d(this);
            interfaceC25951c.mo3783s(Long.MAX_VALUE);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3782e() {
        if (getAndIncrement() != 0) {
            return;
        }
        InterfaceC25920f interfaceC25920f = this.f7714a;
        AtomicLong atomicLong = this.f7719f;
        AtomicReference<R> atomicReference = this.f7720g;
        int iAddAndGet = 1;
        do {
            long j10 = 0;
            while (true) {
                if (j10 == atomicLong.get()) {
                    break;
                }
                boolean z10 = this.f7716c;
                R andSet = atomicReference.getAndSet(null);
                boolean z11 = andSet == null;
                if (m3779a(z10, z11, interfaceC25920f, atomicReference)) {
                    return;
                }
                if (z11) {
                    break;
                }
                interfaceC25920f.mo3785c(andSet);
                j10++;
            }
            if (j10 == atomicLong.get()) {
                if (m3779a(this.f7716c, atomicReference.get() == null, interfaceC25920f, atomicReference)) {
                    return;
                }
            }
            if (j10 != 0) {
                C13019q.m16765m(atomicLong, j10);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // p1003zk.InterfaceC25950b
    public final void onError(Throwable th2) {
        this.f7717d = th2;
        this.f7716c = true;
        m3782e();
    }

    @Override // p1003zk.InterfaceC25951c
    /* JADX INFO: renamed from: s */
    public final void mo3783s(long j10) {
        if (EnumC4810g.m7090g(j10)) {
            C13019q.m16756d(this.f7719f, j10);
            m3782e();
        }
    }
}
