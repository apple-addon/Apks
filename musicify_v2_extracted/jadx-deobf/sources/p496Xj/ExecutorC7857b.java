package p496Xj;

import java.util.concurrent.Executor;
import p039Bh.C0404b;
import p292Nj.AbstractC4044C;
import p292Nj.AbstractC4106i0;
import p436Uj.C6899z;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Xj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC7857b extends AbstractC4106i0 implements Executor {

    /* JADX INFO: renamed from: b */
    public static final ExecutorC7857b f26834b = new ExecutorC7857b();

    /* JADX INFO: renamed from: c */
    public static final AbstractC4044C f26835c;

    static {
        C7865j c7865j = C7865j.f26848b;
        int i10 = C6899z.f23257a;
        if (64 >= i10) {
            i10 = 64;
        }
        f26835c = c7865j.mo6127v0(C0404b.m728i(i10, 12, "kotlinx.coroutines.io.parallelism"), null);
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: c0 */
    public final void mo6124c0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        f26835c.mo6124c0(interfaceC18310e, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        mo6124c0(C18311f.f58862a, runnable);
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: l0 */
    public final void mo6125l0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        f26835c.mo6125l0(interfaceC18310e, runnable);
    }

    @Override // p292Nj.AbstractC4044C
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: v0 */
    public final AbstractC4044C mo6127v0(int i10, String str) {
        return C7865j.f26848b.mo6127v0(i10, null);
    }

    @Override // p292Nj.AbstractC4106i0
    /* JADX INFO: renamed from: z0 */
    public final Executor mo6225z0() {
        return this;
    }
}
