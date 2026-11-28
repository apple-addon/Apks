package Mh;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Callable<? extends T> f12556a;

    public j(Callable<? extends T> callable) {
        this.f12556a = callable;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        Ah.e eVar = new Ah.e(Fh.a.f4429b);
        oVar.a(eVar);
        if (eVar.e()) {
            return;
        }
        try {
            T tCall = this.f12556a.call();
            Objects.requireNonNull(tCall, "The callable returned a null value");
            if (eVar.e()) {
                return;
            }
            oVar.onSuccess(tCall);
        } catch (Throwable th2) {
            Bh.b.j(th2);
            if (eVar.e()) {
                Vh.a.a(th2);
            } else {
                oVar.onError(th2);
            }
        }
    }
}
