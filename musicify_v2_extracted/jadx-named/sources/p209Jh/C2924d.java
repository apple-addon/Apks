package p209Jh;

import p1000zh.AbstractC25921g;
import p1000zh.InterfaceC25922h;
import p105Eh.EnumC1102c;

/* JADX INFO: renamed from: Jh.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2924d<T> extends AbstractC25921g<T> {

    /* JADX INFO: renamed from: a */
    public final Throwable f9500a;

    public C2924d(Throwable th2) {
        this.f9500a = th2;
    }

    @Override // p1000zh.AbstractC25921g
    /* JADX INFO: renamed from: c */
    public final void mo4748c(InterfaceC25922h<? super T> interfaceC25922h) {
        interfaceC25922h.mo4747a(EnumC1102c.INSTANCE);
        interfaceC25922h.onError(this.f9500a);
    }
}
