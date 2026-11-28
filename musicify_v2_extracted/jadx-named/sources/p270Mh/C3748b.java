package p270Mh;

import p006A6.C0082h;
import p039Bh.C0404b;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;
import p1000zh.InterfaceC25931q;
import p105Eh.EnumC1102c;

/* JADX INFO: renamed from: Mh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3748b<T> extends AbstractC25927m<T> {

    /* JADX INFO: renamed from: a */
    public final C0082h f12679a;

    public C3748b(C0082h c0082h) {
        this.f12679a = c0082h;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        try {
            ((InterfaceC25931q) this.f12679a.get()).mo32290b(interfaceC25929o);
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            interfaceC25929o.mo1545a(EnumC1102c.INSTANCE);
            interfaceC25929o.onError(th2);
        }
    }
}
