package p353Qh;

import java.util.concurrent.atomic.AtomicInteger;
import p1000zh.InterfaceC25920f;
import p415Th.InterfaceC6488d;

/* JADX INFO: renamed from: Qh.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4808e<T> extends AtomicInteger implements InterfaceC6488d<T> {
    private static final long serialVersionUID = -3830916580126663321L;

    /* JADX INFO: renamed from: a */
    public final T f16057a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC25920f f16058b;

    /* JADX WARN: Multi-variable type inference failed */
    public C4808e(InterfaceC25920f interfaceC25920f, Object obj) {
        this.f16058b = interfaceC25920f;
        this.f16057a = obj;
    }

    @Override // p1003zk.InterfaceC25951c
    public final void cancel() {
        lazySet(2);
    }

    @Override // p415Th.InterfaceC6491g
    public final void clear() {
        lazySet(1);
    }

    @Override // p415Th.InterfaceC6487c
    /* JADX INFO: renamed from: g */
    public final int mo1814g(int i10) {
        return 1;
    }

    @Override // p415Th.InterfaceC6491g
    public final boolean isEmpty() {
        return get() != 0;
    }

    @Override // p415Th.InterfaceC6491g
    public final boolean offer(T t9) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p415Th.InterfaceC6491g
    public final T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.f16057a;
    }

    @Override // p1003zk.InterfaceC25951c
    /* JADX INFO: renamed from: s */
    public final void mo3783s(long j10) {
        if (EnumC4810g.m7090g(j10) && compareAndSet(0, 1)) {
            InterfaceC25920f interfaceC25920f = this.f16058b;
            interfaceC25920f.mo3785c(this.f16057a);
            if (get() != 2) {
                interfaceC25920f.mo3780b();
            }
        }
    }
}
