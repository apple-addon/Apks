package p170I;

import p170I.AbstractC2146s;

/* JADX INFO: renamed from: I.w1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2160w1<V extends AbstractC2146s> implements InterfaceC2133n1<V> {

    /* JADX INFO: renamed from: a */
    public final int f6992a;

    /* JADX INFO: renamed from: b */
    public final int f6993b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2043B f6994c;

    /* JADX INFO: renamed from: d */
    public final C2139p1<V> f6995d;

    public C2160w1(int i10, int i11, InterfaceC2043B interfaceC2043B) {
        this.f6992a = i10;
        this.f6993b = i11;
        this.f6994c = interfaceC2043B;
        this.f6995d = new C2139p1<>(new C2059J(i10, i11, interfaceC2043B));
    }

    @Override // p170I.InterfaceC2133n1
    /* JADX INFO: renamed from: e */
    public final int mo3512e() {
        return this.f6993b;
    }

    @Override // p170I.InterfaceC2133n1
    /* JADX INFO: renamed from: g */
    public final int mo3513g() {
        return this.f6992a;
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: h */
    public final V mo1511h(long j10, V v9, V v10, V v11) {
        return (V) this.f6995d.mo1511h(j10, v9, v10, v11);
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: i */
    public final V mo1512i(long j10, V v9, V v10, V v11) {
        return (V) this.f6995d.mo1512i(j10, v9, v10, v11);
    }
}
