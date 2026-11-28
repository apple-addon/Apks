package p332Ph;

import com.apple.android.music.library3.librarypin.C13019q;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p047C3.C0496J;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25951c;
import p353Qh.EnumC4810g;
import p374Rh.C5431c;

/* JADX INFO: renamed from: Ph.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4667e<T> extends AtomicInteger implements InterfaceC25920f<T>, InterfaceC25951c {
    private static final long serialVersionUID = -4945028590049415624L;

    /* JADX INFO: renamed from: a */
    public final InterfaceC25920f f15674a;

    /* JADX INFO: renamed from: b */
    public final C5431c f15675b = new C5431c();

    /* JADX INFO: renamed from: c */
    public final AtomicLong f15676c = new AtomicLong();

    /* JADX INFO: renamed from: d */
    public final AtomicReference<InterfaceC25951c> f15677d = new AtomicReference<>();

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f15678e = new AtomicBoolean();

    /* JADX INFO: renamed from: f */
    public volatile boolean f15679f;

    public C4667e(InterfaceC25920f interfaceC25920f) {
        this.f15674a = interfaceC25920f;
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: b */
    public final void mo3780b() {
        this.f15679f = true;
        InterfaceC25920f interfaceC25920f = this.f15674a;
        C5431c c5431c = this.f15675b;
        if (getAndIncrement() == 0) {
            c5431c.m8059f(interfaceC25920f);
        }
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: c */
    public final void mo3785c(T t9) {
        if (get() == 0 && compareAndSet(0, 1)) {
            InterfaceC25920f interfaceC25920f = this.f15674a;
            interfaceC25920f.mo3785c(t9);
            if (decrementAndGet() == 0) {
                return;
            }
            this.f15675b.m8059f(interfaceC25920f);
        }
    }

    @Override // p1003zk.InterfaceC25951c
    public final void cancel() {
        if (this.f15679f) {
            return;
        }
        EnumC4810g.m7088a(this.f15677d);
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: d */
    public final void mo3781d(InterfaceC25951c interfaceC25951c) {
        if (!this.f15678e.compareAndSet(false, true)) {
            interfaceC25951c.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
            return;
        }
        this.f15674a.mo3781d(this);
        AtomicReference<InterfaceC25951c> atomicReference = this.f15677d;
        AtomicLong atomicLong = this.f15676c;
        if (EnumC4810g.m7089e(atomicReference, interfaceC25951c)) {
            long andSet = atomicLong.getAndSet(0L);
            if (andSet != 0) {
                interfaceC25951c.mo3783s(andSet);
            }
        }
    }

    @Override // p1003zk.InterfaceC25950b
    public final void onError(Throwable th2) {
        this.f15679f = true;
        InterfaceC25920f interfaceC25920f = this.f15674a;
        C5431c c5431c = this.f15675b;
        if (c5431c.m8056c(th2) && getAndIncrement() == 0) {
            c5431c.m8059f(interfaceC25920f);
        }
    }

    @Override // p1003zk.InterfaceC25951c
    /* JADX INFO: renamed from: s */
    public final void mo3783s(long j10) {
        if (j10 <= 0) {
            cancel();
            onError(new IllegalArgumentException(C0496J.m865b(j10, "§3.9 violated: positive request amount required but it was ")));
            return;
        }
        AtomicReference<InterfaceC25951c> atomicReference = this.f15677d;
        AtomicLong atomicLong = this.f15676c;
        InterfaceC25951c interfaceC25951c = atomicReference.get();
        if (interfaceC25951c != null) {
            interfaceC25951c.mo3783s(j10);
            return;
        }
        if (EnumC4810g.m7090g(j10)) {
            C13019q.m16756d(atomicLong, j10);
            InterfaceC25951c interfaceC25951c2 = atomicReference.get();
            if (interfaceC25951c2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    interfaceC25951c2.mo3783s(andSet);
                }
            }
        }
    }
}
