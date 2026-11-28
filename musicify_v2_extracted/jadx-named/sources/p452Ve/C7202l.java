package p452Ve;

import ne.C20856m;
import p093E5.C1000b;
import p253M0.C3578k;
import p329Pe.C4620d;

/* JADX INFO: renamed from: Ve.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7202l<TResult> {

    /* JADX INFO: renamed from: a */
    public final C7190F f24506a = new C7190F();

    public C7202l() {
    }

    /* JADX INFO: renamed from: a */
    public final void m9685a(Exception exc) {
        this.f24506a.m9680t(exc);
    }

    /* JADX INFO: renamed from: b */
    public final void m9686b(TResult tresult) {
        this.f24506a.m9678r(tresult);
    }

    /* JADX INFO: renamed from: c */
    public final void m9687c(Exception exc) {
        C7190F c7190f = this.f24506a;
        c7190f.getClass();
        C20856m.m27428i(exc, "Exception must not be null");
        synchronized (c7190f.f24498a) {
            try {
                if (c7190f.f24500c) {
                    return;
                }
                c7190f.f24500c = true;
                c7190f.f24503f = exc;
                c7190f.f24499b.m9660b(c7190f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m9688d(Object obj) {
        this.f24506a.m9679s(obj);
    }

    public C7202l(C1000b c1000b) {
        C4620d c4620d = new C4620d((C7202l) this);
        c1000b.getClass();
        C3578k c3578k = new C3578k(c1000b, c4620d);
        ((C7190F) c1000b.f3199a).mo9667g(C7203m.f24507a, c3578k);
    }
}
