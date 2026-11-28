package p230Kh;

import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25925k;
import p415Th.InterfaceC6489e;

/* JADX INFO: renamed from: Kh.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3333n<T> extends AbstractC25923i<T> implements InterfaceC6489e<T> {

    /* JADX INFO: renamed from: a */
    public final T f11238a;

    public C3333n(T t9) {
        this.f11238a = t9;
    }

    @Override // p083Dh.InterfaceC0877i
    public final T get() {
        return this.f11238a;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        C3338s.a aVar = new C3338s.a(interfaceC25925k, this.f11238a);
        interfaceC25925k.mo1742a(aVar);
        aVar.run();
    }
}
