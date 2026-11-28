package p353Qh;

import p1000zh.InterfaceC25920f;

/* JADX INFO: renamed from: Qh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4806c<T> extends AbstractC4804a<T> {
    private static final long serialVersionUID = -2151279923272604993L;

    /* JADX INFO: renamed from: a */
    public final InterfaceC25920f f16055a;

    /* JADX INFO: renamed from: b */
    public T f16056b;

    public C4806c(InterfaceC25920f interfaceC25920f) {
        this.f16055a = interfaceC25920f;
    }

    @Override // p415Th.InterfaceC6491g
    public final void clear() {
        lazySet(32);
        this.f16056b = null;
    }

    /* JADX INFO: renamed from: e */
    public final void m7084e(T t9) {
        int i10 = get();
        do {
            InterfaceC25920f interfaceC25920f = this.f16055a;
            if (i10 == 8) {
                this.f16056b = t9;
                lazySet(16);
                interfaceC25920f.mo3785c(null);
                if (get() != 4) {
                    interfaceC25920f.mo3780b();
                    return;
                }
                return;
            }
            if ((i10 & (-3)) != 0) {
                return;
            }
            if (i10 == 2) {
                lazySet(3);
                interfaceC25920f.mo3785c(t9);
                if (get() != 4) {
                    interfaceC25920f.mo3780b();
                    return;
                }
                return;
            }
            this.f16056b = t9;
            if (compareAndSet(0, 1)) {
                return;
            } else {
                i10 = get();
            }
        } while (i10 != 4);
        this.f16056b = null;
    }

    @Override // p415Th.InterfaceC6487c
    /* JADX INFO: renamed from: g */
    public final int mo1814g(int i10) {
        lazySet(8);
        return 2;
    }

    @Override // p415Th.InterfaceC6491g
    public final boolean isEmpty() {
        return get() != 16;
    }

    public void onSuccess(T t9) {
        m7084e(t9);
    }

    @Override // p415Th.InterfaceC6491g
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        T t9 = this.f16056b;
        this.f16056b = null;
        return t9;
    }

    @Override // p1003zk.InterfaceC25951c
    /* JADX INFO: renamed from: s */
    public final void mo3783s(long j10) {
        T t9;
        if (EnumC4810g.m7090g(j10)) {
            do {
                int i10 = get();
                if ((i10 & (-2)) != 0) {
                    return;
                }
                if (i10 == 1) {
                    if (!compareAndSet(1, 3) || (t9 = this.f16056b) == null) {
                        return;
                    }
                    this.f16056b = null;
                    InterfaceC25920f interfaceC25920f = this.f16055a;
                    interfaceC25920f.mo3785c(t9);
                    if (get() != 4) {
                        interfaceC25920f.mo3780b();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }
}
