package p270Mh;

import java.util.Objects;
import java.util.concurrent.Callable;
import p017Ah.C0139e;
import p039Bh.C0404b;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;
import p126Fh.C1434a;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Mh.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3756j<T> extends AbstractC25927m<T> {

    /* JADX INFO: renamed from: a */
    public final Callable<? extends T> f12709a;

    public C3756j(Callable<? extends T> callable) {
        this.f12709a = callable;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        C0139e c0139e = new C0139e(C1434a.f4449b);
        interfaceC25929o.mo1545a(c0139e);
        if (c0139e.mo318e()) {
            return;
        }
        try {
            T tCall = this.f12709a.call();
            Objects.requireNonNull(tCall, "The callable returned a null value");
            if (c0139e.mo318e()) {
                return;
            }
            interfaceC25929o.onSuccess(tCall);
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            if (c0139e.mo318e()) {
                C7220a.m9702a(th2);
            } else {
                interfaceC25929o.onError(th2);
            }
        }
    }
}
