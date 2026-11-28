package p064Ck;

import kotlin.jvm.internal.C19981l;
import p295O1.EnumC4300n;
import p419U0.C6544d;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ck.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0691g0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2328a;

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2328a) {
            case 0:
                C6544d draggingItem = (C6544d) obj;
                C6544d item = (C6544d) obj2;
                C19981l.m26525g(draggingItem, "draggingItem");
                C19981l.m26525g(item, "item");
                float fIntBitsToFloat = Float.intBitsToFloat((int) (item.m8822d() >> 32));
                return Boolean.valueOf(fIntBitsToFloat >= draggingItem.f22021a && fIntBitsToFloat < draggingItem.f22023c);
            default:
                return Integer.valueOf(Math.round((1 + (((EnumC4300n) obj2) != EnumC4300n.Ltr ? (-1.0f) * (-1) : -1.0f)) * (((Integer) obj).intValue() / 2.0f)));
        }
    }
}
