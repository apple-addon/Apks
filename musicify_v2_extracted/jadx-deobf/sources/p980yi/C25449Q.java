package p980yi;

import p149Gj.C1732w;
import p210Ji.C2934f;
import p495Xi.C7849a;
import p803oi.InterfaceC21222a;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: yi.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25449Q implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C25452U.a f87574a;

    /* JADX INFO: renamed from: b */
    public final C25452U f87575b;

    public C25449Q(C25452U.a aVar, C25452U c25452u) {
        this.f87574a = aVar;
        this.f87575b = c25452u;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C7849a c7849a;
        C25452U.a aVar = this.f87574a;
        aVar.getClass();
        InterfaceC23823l<Object> interfaceC23823l = C25452U.a.f87581g[0];
        C2934f c2934f = (C2934f) aVar.f87582c.invoke();
        String str = (c2934f == null || (c7849a = c2934f.f9525b) == null || c7849a.f26786a != C7849a.a.MULTIFILE_CLASS_PART) ? null : c7849a.f26791f;
        if (str == null || str.length() <= 0) {
            return null;
        }
        return this.f87575b.f87579b.getClassLoader().loadClass(C1732w.m2971C(str, '/', '.'));
    }
}
