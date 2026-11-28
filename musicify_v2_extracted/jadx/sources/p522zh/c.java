package p522zh;

import Dh.g;
import Ih.e;
import Ih.f;
import Ih.h;
import Ih.n;
import Ih.r;
import Ih.u;
import Oh.b;
import com.apple.android.music.library3.librarypin.j;
import com.google.android.exoplayer2.util.Log;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import zk.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c<T> implements a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f87519a = Math.max(1, Integer.getInteger("rx3.buffer-size", 128).intValue());

    public static e c(e eVar, a aVar) {
        Objects.requireNonNull(aVar, "mode is null");
        return new e(eVar, aVar);
    }

    @Override // zk.a
    public final void a(f fVar) {
        if (fVar != null) {
            g(fVar);
        } else {
            Objects.requireNonNull(fVar, "subscriber is null");
            g(new Ph.e(fVar));
        }
    }

    public final Ih.c b(long j10) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        b bVar = Wh.a.f25061b;
        Rh.b bVar2 = Rh.b.INSTANCE;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(bVar, "scheduler is null");
        Objects.requireNonNull(bVar2, "bufferSupplier is null");
        j.i(Log.LOG_LEVEL_OFF, "count");
        return new Ih.c(this, j10, j10, bVar, bVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c d(g gVar, int i10, int i11) {
        Objects.requireNonNull(gVar, "mapper is null");
        j.i(i10, "maxConcurrency");
        j.i(i11, "bufferSize");
        if (!(this instanceof Th.e)) {
            return new h(this, gVar, i10, i11);
        }
        T t9 = ((Th.e) this).get();
        return t9 == null ? f.f7702b : new u(t9, gVar);
    }

    public final n e(l lVar) {
        Objects.requireNonNull(lVar, "scheduler is null");
        int i10 = f87519a;
        j.i(i10, "bufferSize");
        return new n(this, lVar, i10);
    }

    public final r f() {
        int i10 = f87519a;
        j.i(i10, "bufferSize");
        return new r(this, i10);
    }

    public final void g(f<? super T> fVar) {
        Objects.requireNonNull(fVar, "subscriber is null");
        try {
            h(fVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            Bh.b.j(th2);
            Vh.a.a(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public abstract void h(f fVar);
}
