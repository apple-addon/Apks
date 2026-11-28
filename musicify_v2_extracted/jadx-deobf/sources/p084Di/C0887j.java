package p084Di;

import bi.C10076o;
import p659gj.C18788g;
import p782nj.C20902q;
import p803oi.InterfaceC21222a;
import p980yi.C25456Y;

/* JADX INFO: renamed from: Di.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0887j implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2935a;

    /* JADX INFO: renamed from: b */
    public final Object f2936b;

    public /* synthetic */ C0887j(Object obj, int i10) {
        this.f2935a = i10;
        this.f2936b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f2936b;
        switch (this.f2935a) {
            case 0:
                C0888k c0888k = (C0888k) obj;
                C0886i c0886i = c0888k.f2938f;
                if (c0886i == null) {
                    throw new AssertionError("JvmBuiltins instance has not been initialized properly");
                }
                C0888k.b bVar = (C0888k.b) c0886i.invoke();
                c0888k.f2938f = null;
                return bVar;
            case 1:
                C20902q c20902q = (C20902q) obj;
                return C10076o.m14390t(C18788g.m24919f(c20902q.f67799b), C18788g.m24920g(c20902q.f67799b));
            default:
                return ((C25456Y) obj).m31596v();
        }
    }
}
