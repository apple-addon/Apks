package Xj;

import Nj.AbstractC1704i0;
import Nj.C;
import Uj.z;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends AbstractC1704i0 implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f26480b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C f26481c;

    static {
        j jVar = j.f26494b;
        int i10 = z.f22965a;
        if (64 >= i10) {
            i10 = 64;
        }
        f26481c = jVar.v0(Bh.b.i(i10, 12, "kotlinx.coroutines.io.parallelism"), null);
    }

    @Override // Nj.C
    public final void c0(p108ei.e eVar, Runnable runnable) {
        f26481c.c0(eVar, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c0(p108ei.f.f57341a, runnable);
    }

    @Override // Nj.C
    public final void l0(p108ei.e eVar, Runnable runnable) {
        f26481c.l0(eVar, runnable);
    }

    @Override // Nj.C
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // Nj.C
    public final C v0(int i10, String str) {
        return j.f26494b.v0(i10, null);
    }

    @Override // Nj.AbstractC1704i0
    public final Executor z0() {
        return this;
    }
}
