package p503yi;

import Gj.w;
import Ji.f;
import p308oi.a;
import p445vi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U.a f85672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U f85673b;

    public Q(U.a aVar, U u9) {
        this.f85672a = aVar;
        this.f85673b = u9;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Xi.a aVar;
        U.a aVar2 = this.f85672a;
        aVar2.getClass();
        l<Object> lVar = U.a.f85679g[0];
        f fVar = (f) aVar2.f85680c.invoke();
        String str = (fVar == null || (aVar = fVar.f9413b) == null || aVar.f26433a != Xi.a.EnumC0281a.MULTIFILE_CLASS_PART) ? null : aVar.f26438f;
        if (str == null || str.length() <= 0) {
            return null;
        }
        return this.f85673b.f85677b.getClassLoader().loadClass(w.C(str, '/', '.'));
    }
}
