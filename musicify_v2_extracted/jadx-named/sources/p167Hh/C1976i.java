package p167Hh;

import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0403a;
import p039Bh.C0404b;
import p083Dh.InterfaceC0873e;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p126Fh.C1434a;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Hh.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1976i<T> extends AtomicReference<InterfaceC0136b> implements InterfaceC25925k<T>, InterfaceC0136b {
    private static final long serialVersionUID = -7251123623727029452L;

    /* JADX INFO: renamed from: a */
    public final InterfaceC0873e<? super T> f6381a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0873e<? super Throwable> f6382b;

    /* JADX INFO: renamed from: c */
    public final C1434a.d f6383c;

    /* JADX INFO: renamed from: d */
    public final C1434a.e f6384d;

    public C1976i(InterfaceC0873e interfaceC0873e, InterfaceC0873e interfaceC0873e2) {
        C1434a.d dVar = C1434a.f4450c;
        C1434a.e eVar = C1434a.f4451d;
        this.f6381a = interfaceC0873e;
        this.f6382b = interfaceC0873e2;
        this.f6383c = dVar;
        this.f6384d = eVar;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: a */
    public final void mo1742a(InterfaceC0136b interfaceC0136b) {
        if (EnumC1101b.m1812o(this, interfaceC0136b)) {
            try {
                this.f6384d.getClass();
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                interfaceC0136b.dispose();
                onError(th2);
            }
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
        if (mo318e()) {
            return;
        }
        lazySet(EnumC1101b.DISPOSED);
        try {
            this.f6383c.getClass();
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            C7220a.m9702a(th2);
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(T t9) {
        if (mo318e()) {
            return;
        }
        try {
            this.f6381a.accept(t9);
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            get().dispose();
            onError(th2);
        }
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

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable th2) {
        if (mo318e()) {
            C7220a.m9702a(th2);
            return;
        }
        lazySet(EnumC1101b.DISPOSED);
        try {
            this.f6382b.accept(th2);
        } catch (Throwable th3) {
            C0404b.m729j(th3);
            C7220a.m9702a(new C0403a(th2, th3));
        }
    }
}
