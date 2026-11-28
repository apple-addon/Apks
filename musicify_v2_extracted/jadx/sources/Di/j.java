package Di;

import p503yi.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2933b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f2932a = i10;
        this.f2933b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f2933b;
        switch (this.f2932a) {
            case 0:
                k kVar = (k) obj;
                i iVar = kVar.f2935f;
                if (iVar == null) {
                    throw new AssertionError("JvmBuiltins instance has not been initialized properly");
                }
                k.b bVar = (k.b) iVar.invoke();
                kVar.f2935f = null;
                return bVar;
            case 1:
                p288nj.q qVar = (p288nj.q) obj;
                return p042bi.o.t(p151gj.g.f(qVar.f66138b), p151gj.g.g(qVar.f66138b));
            default:
                return ((Y) obj).v();
        }
    }
}
