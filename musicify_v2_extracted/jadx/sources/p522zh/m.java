package p522zh;

import Bh.b;
import Dh.c;
import Dh.f;
import Dh.g;
import Fh.a;
import Hh.e;
import Mh.h;
import Mh.i;
import Mh.k;
import Mh.l;
import Mh.o;
import Mh.r;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m<T> implements q<T> {
    public static h e(Throwable th2) {
        return new h(new a.i(th2));
    }

    public static k g(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return new k(obj);
    }

    public static m m(m mVar, m mVar2, c cVar) {
        Objects.requireNonNull(mVar2, "source2 is null");
        return new r(new q[]{mVar, mVar2}, new a.C0050a(cVar));
    }

    public static m n(m mVar, m mVar2, m mVar3, m mVar4, f fVar) {
        Objects.requireNonNull(mVar, "source1 is null");
        Objects.requireNonNull(mVar2, "source2 is null");
        Objects.requireNonNull(mVar3, "source3 is null");
        Objects.requireNonNull(mVar4, "source4 is null");
        return new r(new q[]{mVar, mVar2, mVar3, mVar4}, new a.c(fVar));
    }

    @Override // p522zh.q
    public final void b(o<? super T> oVar) {
        Objects.requireNonNull(oVar, "observer is null");
        try {
            k(oVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            b.j(th2);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public final T d() {
        e eVar = new e(1);
        b(eVar);
        if (eVar.getCount() != 0) {
            try {
                eVar.await();
            } catch (InterruptedException e10) {
                eVar.f6318d = true;
                Ah.b bVar = eVar.f6317c;
                if (bVar != null) {
                    bVar.dispose();
                }
                throw Rh.f.c(e10);
            }
        }
        Throwable th2 = eVar.f6316b;
        if (th2 == null) {
            return eVar.f6315a;
        }
        throw Rh.f.c(th2);
    }

    public final i f(g gVar) {
        Objects.requireNonNull(gVar, "mapper is null");
        return new i(this, gVar);
    }

    public final l h(g gVar) {
        Objects.requireNonNull(gVar, "mapper is null");
        return new l(this, gVar);
    }

    public final Mh.m i(l lVar) {
        Objects.requireNonNull(lVar, "scheduler is null");
        return new Mh.m(this, lVar);
    }

    public final Hh.f j(Dh.e eVar, Dh.e eVar2) {
        Objects.requireNonNull(eVar, "onSuccess is null");
        Objects.requireNonNull(eVar2, "onError is null");
        Hh.f fVar = new Hh.f(eVar, eVar2);
        b(fVar);
        return fVar;
    }

    public abstract void k(o<? super T> oVar);

    public final o l(l lVar) {
        Objects.requireNonNull(lVar, "scheduler is null");
        return new o(this, lVar);
    }
}
