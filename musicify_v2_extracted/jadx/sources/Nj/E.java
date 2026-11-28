package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E {
    public static final void a(p108ei.e eVar, Throwable th2) {
        if (th2 instanceof U) {
            th2 = ((U) th2).f13588a;
        }
        try {
            D d10 = (D) eVar.get(D.a.f13561a);
            if (d10 != null) {
                d10.handleException(eVar, th2);
            } else {
                Uj.w.b(eVar, th2);
            }
        } catch (Throwable th3) {
            if (th2 != th3) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                L0.a.g(runtimeException, th2);
                th2 = runtimeException;
            }
            Uj.w.b(eVar, th2);
        }
    }
}
