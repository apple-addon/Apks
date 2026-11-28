package p209Jh;

import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0403a;
import p039Bh.C0404b;
import p083Dh.InterfaceC0873e;
import p1000zh.InterfaceC25922h;
import p105Eh.EnumC1101b;
import p126Fh.C1434a;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Jh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2922b<T> extends AtomicReference<InterfaceC0136b> implements InterfaceC25922h<T>, InterfaceC0136b {
    private static final long serialVersionUID = -6076952298809384986L;

    /* JADX INFO: renamed from: a */
    public final InterfaceC0873e<? super T> f9496a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0873e<? super Throwable> f9497b;

    /* JADX INFO: renamed from: c */
    public final C1434a.d f9498c;

    public C2922b(InterfaceC0873e interfaceC0873e, InterfaceC0873e interfaceC0873e2) {
        C1434a.d dVar = C1434a.f4450c;
        this.f9496a = interfaceC0873e;
        this.f9497b = interfaceC0873e2;
        this.f9498c = dVar;
    }

    @Override // p1000zh.InterfaceC25922h
    /* JADX INFO: renamed from: a */
    public final void mo4747a(InterfaceC0136b interfaceC0136b) {
        EnumC1101b.m1812o(this, interfaceC0136b);
    }

    @Override // p1000zh.InterfaceC25922h
    /* JADX INFO: renamed from: b */
    public final void mo3272b() {
        lazySet(EnumC1101b.DISPOSED);
        try {
            this.f9498c.getClass();
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            C7220a.m9702a(th2);
        }
    }

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        EnumC1101b.m1809a(this);
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return EnumC1101b.m1810g(get());
    }

    @Override // p1000zh.InterfaceC25922h
    public final void onError(Throwable th2) {
        lazySet(EnumC1101b.DISPOSED);
        try {
            this.f9497b.accept(th2);
        } catch (Throwable th3) {
            C0404b.m729j(th3);
            C7220a.m9702a(new C0403a(th2, th3));
        }
    }

    @Override // p1000zh.InterfaceC25922h
    public final void onSuccess(T t9) {
        lazySet(EnumC1101b.DISPOSED);
        try {
            this.f9496a.accept(t9);
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            C7220a.m9702a(th2);
        }
    }
}
