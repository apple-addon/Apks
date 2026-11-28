package p522zh;

import Bh.b;
import Dh.g;
import Dh.h;
import Kh.c;
import Kh.j;
import Kh.k;
import Kh.n;
import Kh.p;
import Kh.r;
import Kh.s;
import Kh.u;
import Kh.v;
import Kh.y;
import Oh.f;
import Th.e;
import Vh.a;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i<T> implements j<T> {
    public static n h(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return new n(obj);
    }

    @Override // p522zh.j
    public final void d(k<? super T> kVar) {
        Objects.requireNonNull(kVar, "observer is null");
        try {
            k(kVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            b.j(th2);
            a.a(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public final c e(long j10, TimeUnit timeUnit) {
        Oh.b bVar = Wh.a.f25061b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(bVar, "scheduler is null");
        return new c(this, j10, timeUnit, bVar);
    }

    public final j f(h hVar) {
        Objects.requireNonNull(hVar, "predicate is null");
        return new j(this, hVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final i g(g gVar, int i10) throws Throwable {
        int i11 = c.f87519a;
        com.apple.android.music.library3.librarypin.j.i(i10, "maxConcurrency");
        com.apple.android.music.library3.librarypin.j.i(i11, "bufferSize");
        if (!(this instanceof e)) {
            return new k(this, gVar, i10, i11);
        }
        T t9 = ((e) this).get();
        return t9 == null ? Kh.i.f11080a : new s.b(t9, gVar);
    }

    public final p i(l lVar) {
        int i10 = c.f87519a;
        Objects.requireNonNull(lVar, "scheduler is null");
        com.apple.android.music.library3.librarypin.j.i(i10, "bufferSize");
        return new p(this, lVar, i10);
    }

    public final Hh.i j(Dh.e eVar, Dh.e eVar2) {
        Objects.requireNonNull(eVar, "onNext is null");
        Objects.requireNonNull(eVar2, "onError is null");
        Hh.i iVar = new Hh.i(eVar, eVar2);
        d(iVar);
        return iVar;
    }

    public abstract void k(k<? super T> kVar);

    public final u l(f fVar) {
        Objects.requireNonNull(fVar, "scheduler is null");
        return new u(this, fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> i<R> m(g<? super T, ? extends j<? extends R>> gVar) throws Throwable {
        int i10 = c.f87519a;
        com.apple.android.music.library3.librarypin.j.i(i10, "bufferSize");
        if (!(this instanceof e)) {
            return new v(this, gVar, i10);
        }
        T t9 = ((e) this).get();
        return t9 == null ? Kh.i.f11080a : new s.b(t9, gVar);
    }

    public final r n() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Oh.b bVar = Wh.a.f25061b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(bVar, "scheduler is null");
        return new r(this, bVar);
    }

    public final y o(long j10) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Oh.b bVar = Wh.a.f25061b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(bVar, "scheduler is null");
        return new y(this, j10, bVar);
    }
}
