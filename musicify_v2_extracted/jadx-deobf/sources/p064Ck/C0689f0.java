package p064Ck;

import bi.C10076o;
import kotlin.jvm.internal.C19981l;
import p234L0.InterfaceC3430w;
import p295O1.C4302p;
import p295O1.C4304r;
import p419U0.C6544d;
import p803oi.InterfaceC21237p;
import p985z1.C25650H;

/* JADX INFO: renamed from: Ck.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0689f0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2321a;

    public /* synthetic */ C0689f0(int i10) {
        this.f2321a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2321a) {
            case 0:
                C6544d draggingItem = (C6544d) obj;
                C6544d item = (C6544d) obj2;
                C19981l.m26525g(draggingItem, "draggingItem");
                C19981l.m26525g(item, "item");
                float fIntBitsToFloat = Float.intBitsToFloat((int) (item.m8822d() & 4294967295L));
                return Boolean.valueOf(fIntBitsToFloat >= draggingItem.f22022b && fIntBitsToFloat < draggingItem.f22024d);
            default:
                C4302p c4302p = (C4302p) obj2;
                return c4302p == null ? false : C4302p.m6498a(c4302p.f14593a, C4302p.f14592c) ? Boolean.FALSE : C10076o.m14386p(Float.valueOf(C4302p.m6500c(c4302p.f14593a)), C25650H.m31963a(new C4304r(C4302p.m6499b(c4302p.f14593a)), C25650H.f88186y, (InterfaceC3430w) obj));
        }
    }
}
