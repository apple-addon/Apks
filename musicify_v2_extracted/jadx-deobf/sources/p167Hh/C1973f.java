package p167Hh;

import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0403a;
import p039Bh.C0404b;
import p083Dh.InterfaceC0873e;
import p1000zh.InterfaceC25929o;
import p105Eh.EnumC1101b;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Hh.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1973f<T> extends AtomicReference<InterfaceC0136b> implements InterfaceC25929o<T>, InterfaceC0136b {
    private static final long serialVersionUID = -7012088219455310787L;

    /* JADX INFO: renamed from: a */
    public final InterfaceC0873e<? super T> f6373a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0873e<? super Throwable> f6374b;

    public C1973f(InterfaceC0873e<? super T> interfaceC0873e, InterfaceC0873e<? super Throwable> interfaceC0873e2) {
        this.f6373a = interfaceC0873e;
        this.f6374b = interfaceC0873e2;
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
        lazySet(EnumC1101b.DISPOSED);
        try {
            this.f6374b.accept(th2);
        } catch (Throwable th3) {
            C0404b.m729j(th3);
            C7220a.m9702a(new C0403a(th2, th3));
        }
    }

    @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
    public final void onSuccess(T t9) {
        lazySet(EnumC1101b.DISPOSED);
        try {
            this.f6373a.accept(t9);
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            C7220a.m9702a(th2);
        }
    }
}
