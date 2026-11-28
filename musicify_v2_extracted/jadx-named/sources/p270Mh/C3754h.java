package p270Mh;

import p039Bh.C0404b;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;
import p105Eh.EnumC1102c;
import p126Fh.C1434a;
import p374Rh.C5434f;

/* JADX INFO: renamed from: Mh.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3754h<T> extends AbstractC25927m<T> {

    /* JADX INFO: renamed from: a */
    public final C1434a.i f12702a;

    public C3754h(C1434a.i iVar) {
        this.f12702a = iVar;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        try {
            th = this.f12702a.f4457a;
            C5434f.a aVar = C5434f.f18538a;
        } catch (Throwable th2) {
            th = th2;
            C0404b.m729j(th);
        }
        interfaceC25929o.mo1545a(EnumC1102c.INSTANCE);
        interfaceC25929o.onError(th);
    }
}
