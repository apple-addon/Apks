package p292Nj;

import fi.EnumC18475a;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Nj.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4125s<T> extends C4136x0 implements InterfaceC4123r<T> {
    public C4125s() {
        super(true);
        m6289j0(null);
    }

    @Override // p292Nj.InterfaceC4066N
    /* JADX INFO: renamed from: l */
    public final Object mo6171l(Continuation<? super T> continuation) throws Throwable {
        Object objM6278O = m6278O(continuation);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6278O;
    }

    @Override // p292Nj.InterfaceC4123r
    /* JADX INFO: renamed from: t */
    public final boolean mo6252t(Throwable th2) {
        return m6292m0(new C4129u(th2, false));
    }
}
