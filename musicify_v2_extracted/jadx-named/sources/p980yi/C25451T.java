package p980yi;

import kotlin.jvm.internal.C19981l;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21222a;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: yi.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25451T implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C25452U f87577a;

    /* JADX INFO: renamed from: b */
    public final C25452U.a f87578b;

    public C25451T(C25452U.a aVar, C25452U c25452u) {
        this.f87577a = c25452u;
        this.f87578b = aVar;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C25452U.a aVar = this.f87578b;
        aVar.getClass();
        InterfaceC23823l<Object> interfaceC23823l = C25452U.a.f87581g[1];
        Object objInvoke = aVar.f87583d.invoke();
        C19981l.m26524f(objInvoke, "getValue(...)");
        AbstractC25437E.c cVar = AbstractC25437E.c.DECLARED;
        return this.f87577a.m31580r((InterfaceC20897l) objInvoke, cVar);
    }
}
