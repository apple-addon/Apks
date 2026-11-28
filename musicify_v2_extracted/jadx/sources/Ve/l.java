package Ve;

import Pe.C1820d;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f24187a = new F();

    public l() {
    }

    public final void a(Exception exc) {
        this.f24187a.t(exc);
    }

    public final void b(TResult tresult) {
        this.f24187a.r(tresult);
    }

    public final void c(Exception exc) {
        F f10 = this.f24187a;
        f10.getClass();
        C5538m.i(exc, "Exception must not be null");
        synchronized (f10.f24179a) {
            try {
                if (f10.f24181c) {
                    return;
                }
                f10.f24181c = true;
                f10.f24184f = exc;
                f10.f24180b.b(f10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d(Object obj) {
        this.f24187a.s(obj);
    }

    public l(E5.b bVar) {
        C1820d c1820d = new C1820d((l) this);
        bVar.getClass();
        M0.k kVar = new M0.k(bVar, c1820d);
        ((F) bVar.f3194a).g(m.f24188a, kVar);
    }
}
