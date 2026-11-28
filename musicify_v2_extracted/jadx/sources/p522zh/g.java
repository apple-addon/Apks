package p522zh;

import Dh.e;
import Jh.b;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g<T> {
    public final b a(e eVar, e eVar2) {
        Objects.requireNonNull(eVar, "onSuccess is null");
        b bVar = new b(eVar, eVar2);
        b(bVar);
        return bVar;
    }

    public final void b(h<? super T> hVar) {
        try {
            c(hVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            Bh.b.j(th2);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public abstract void c(h<? super T> hVar);
}
