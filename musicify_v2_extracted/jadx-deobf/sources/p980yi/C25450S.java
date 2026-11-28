package p980yi;

import ai.C8544u;
import kotlin.Pair;
import p210Ji.C2934f;
import p495Xi.C7849a;
import p515Yi.C8006k;
import p583cj.C10372f;
import p583cj.C10374h;
import p626ej.C18322j;
import p803oi.InterfaceC21222a;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: yi.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25450S implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C25452U.a f87576a;

    public C25450S(C25452U.a aVar) {
        this.f87576a = aVar;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws C18322j {
        C7849a c7849a;
        String[] strArr;
        String[] strArr2;
        C25452U.a aVar = this.f87576a;
        aVar.getClass();
        InterfaceC23823l<Object> interfaceC23823l = C25452U.a.f87581g[0];
        C2934f c2934f = (C2934f) aVar.f87582c.invoke();
        if (c2934f == null || (c7849a = c2934f.f9525b) == null || (strArr = c7849a.f26788c) == null || (strArr2 = c7849a.f26790e) == null) {
            return null;
        }
        Pair<C10372f, C8006k> pairM14868h = C10374h.m14868h(strArr, strArr2);
        return new C8544u(pairM14868h.component1(), pairM14868h.component2(), c7849a.f26787b);
    }
}
