package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface E {
    static /* synthetic */ void d(E e10, int i10, p308oi.l lVar, H0.h hVar, int i11) {
        if ((i11 & 2) != 0) {
            lVar = null;
        }
        e10.b(i10, lVar, D.f21586a, hVar);
    }

    static /* synthetic */ void f(E e10, String str, p308oi.q qVar, int i10) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        e10.g(str, null, qVar);
    }

    default void b(int i10, p308oi.l lVar, p308oi.l lVar2, H0.h hVar) {
        throw new IllegalStateException("The method is not implemented");
    }

    default void e(String str, H0.h hVar) {
        g(str, null, new H0.h(1691919627, new C(hVar, 0), true));
    }

    default void g(Object obj, String str, p308oi.q qVar) {
        throw new IllegalStateException("The method is not implemented");
    }
}
