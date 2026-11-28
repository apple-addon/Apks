package p167Hh;

import p1000zh.InterfaceC25925k;

/* JADX INFO: renamed from: Hh.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1974g<T> extends AbstractC1969b<T> {
    private static final long serialVersionUID = -5502432239815349361L;

    /* JADX INFO: renamed from: a */
    public final InterfaceC25925k<? super T> f6375a;

    /* JADX INFO: renamed from: b */
    public T f6376b;

    public C1974g(InterfaceC25925k<? super T> interfaceC25925k) {
        this.f6375a = interfaceC25925k;
    }

    @Override // p415Th.InterfaceC6491g
    public final void clear() {
        lazySet(32);
        this.f6376b = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m3273d(T t9) {
        int i10 = get();
        if ((i10 & 54) != 0) {
            return;
        }
        InterfaceC25925k<? super T> interfaceC25925k = this.f6375a;
        if (i10 == 8) {
            this.f6376b = t9;
            lazySet(16);
            interfaceC25925k.mo1744c(null);
        } else {
            lazySet(2);
            interfaceC25925k.mo1744c(t9);
        }
        if (get() != 4) {
            interfaceC25925k.mo1743b();
        }
    }

    @Override // p017Ah.InterfaceC0136b
    public void dispose() {
        set(4);
        this.f6376b = null;
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return get() == 4;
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
        m3273d(t9);
    }

    @Override // p415Th.InterfaceC6491g
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        T t9 = this.f6376b;
        this.f6376b = null;
        lazySet(32);
        return t9;
    }
}
