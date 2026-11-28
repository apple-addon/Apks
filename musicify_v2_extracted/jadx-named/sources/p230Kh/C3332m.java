package p230Kh;

import com.apple.android.music.library.CallableC12614a;
import p039Bh.C0404b;
import p083Dh.InterfaceC0877i;
import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25925k;
import p167Hh.C1974g;
import p374Rh.C5434f;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Kh.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3332m<T> extends AbstractC25923i<T> implements InterfaceC0877i<T> {

    /* JADX INFO: renamed from: a */
    public final CallableC12614a f11237a;

    public C3332m(CallableC12614a callableC12614a) {
        this.f11237a = callableC12614a;
    }

    @Override // p083Dh.InterfaceC0877i
    public final T get() throws Throwable {
        T t9 = (T) this.f11237a.call();
        C5434f.a aVar = C5434f.f18538a;
        return t9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        C1974g c1974g = new C1974g(interfaceC25925k);
        interfaceC25925k.mo1742a(c1974g);
        if (c1974g.mo318e()) {
            return;
        }
        try {
            Object objCall = this.f11237a.call();
            C5434f.a aVar = C5434f.f18538a;
            c1974g.m3273d(objCall);
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            if (c1974g.mo318e()) {
                C7220a.m9702a(th2);
            } else {
                interfaceC25925k.onError(th2);
            }
        }
    }
}
