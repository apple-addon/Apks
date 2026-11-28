package p167Hh;

import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0403a;
import p039Bh.C0404b;
import p1000zh.InterfaceC25929o;
import p105Eh.EnumC1101b;
import p138G8.C1603x;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Hh.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1971d<T> extends AtomicReference<InterfaceC0136b> implements InterfaceC25929o<T>, InterfaceC0136b {
    private static final long serialVersionUID = 4943102778943297569L;

    /* JADX INFO: renamed from: a */
    public final C1603x.d f6368a;

    public C1971d(C1603x.d dVar) {
        this.f6368a = dVar;
    }

    @Override // p1000zh.InterfaceC25929o
    /* JADX INFO: renamed from: a */
    public final void mo1545a(InterfaceC0136b interfaceC0136b) {
        EnumC1101b.m1812o(this, interfaceC0136b);
    }

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        EnumC1101b.m1809a(this);
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return get() == EnumC1101b.DISPOSED;
    }

    @Override // p1000zh.InterfaceC25929o
    public final void onError(Throwable th2) {
        try {
            lazySet(EnumC1101b.DISPOSED);
            this.f6368a.mo1534a(th2, null);
        } catch (Throwable th3) {
            C0404b.m729j(th3);
            C7220a.m9702a(new C0403a(th2, th3));
        }
    }

    @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
    public final void onSuccess(T t9) {
        try {
            lazySet(EnumC1101b.DISPOSED);
            this.f6368a.mo1534a(null, t9);
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            C7220a.m9702a(th2);
        }
    }
}
