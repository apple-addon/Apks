package p188Ih;

import p1000zh.AbstractC25917c;
import p1000zh.InterfaceC25920f;
import p353Qh.C4808e;
import p415Th.InterfaceC6489e;

/* JADX INFO: renamed from: Ih.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2414l<T> extends AbstractC25917c<T> implements InterfaceC6489e<T> {

    /* JADX INFO: renamed from: b */
    public final T f7839b;

    public C2414l(T t9) {
        this.f7839b = t9;
    }

    @Override // p083Dh.InterfaceC0877i
    public final T get() {
        return this.f7839b;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        interfaceC25920f.mo3781d(new C4808e(interfaceC25920f, this.f7839b));
    }
}
