package p270Mh;

import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;
import p105Eh.EnumC1102c;

/* JADX INFO: renamed from: Mh.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3757k<T> extends AbstractC25927m<T> {

    /* JADX INFO: renamed from: a */
    public final T f12710a;

    public C3757k(T t9) {
        this.f12710a = t9;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        interfaceC25929o.mo1545a(EnumC1102c.INSTANCE);
        interfaceC25929o.onSuccess(this.f12710a);
    }
}
