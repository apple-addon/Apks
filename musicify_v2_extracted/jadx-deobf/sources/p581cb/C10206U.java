package p581cb;

import kotlin.jvm.internal.C19981l;
import p214K1.C3074f;
import p602db.C18075a;
import p757m1.InterfaceC20547u;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: cb.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10206U implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37384a;

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37384a) {
            case 0:
                ((Integer) obj).intValue();
                C18075a item = (C18075a) obj2;
                C19981l.m26525g(item, "item");
                return "pl_" + item.f58191a;
            case 1:
                return Integer.valueOf(((InterfaceC20547u) obj).mo27066f(((Integer) obj2).intValue()));
            default:
                return Integer.valueOf(((C3074f.c) obj2).f9985a);
        }
    }
}
