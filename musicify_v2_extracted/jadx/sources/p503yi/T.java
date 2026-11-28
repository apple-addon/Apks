package p503yi;

import p308oi.a;
import p445vi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f85675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U.a f85676b;

    public T(U.a aVar, U u9) {
        this.f85675a = u9;
        this.f85676b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        U.a aVar = this.f85676b;
        aVar.getClass();
        l<Object> lVar = U.a.f85679g[1];
        Object objInvoke = aVar.f85681d.invoke();
        kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
        E.c cVar = E.c.DECLARED;
        return this.f85675a.r((p288nj.l) objInvoke, cVar);
    }
}
