package Nj;

import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Nj.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1722s<T> extends C1733x0 implements r<T> {
    public C1722s() {
        super(true);
        j0(null);
    }

    @Override // Nj.N
    public final Object l(Continuation<? super T> continuation) throws Throwable {
        Object objO = O(continuation);
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objO;
    }

    @Override // Nj.r
    public final boolean t(Throwable th2) {
        return m0(new C1726u(th2, false));
    }
}
