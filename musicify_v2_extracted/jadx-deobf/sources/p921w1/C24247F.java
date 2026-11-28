package p921w1;

import ai.InterfaceC8529f;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: w1.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24247F extends AbstractC19983n implements InterfaceC21237p<C24260a<InterfaceC8529f<? extends Boolean>>, C24260a<InterfaceC8529f<? extends Boolean>>, C24260a<InterfaceC8529f<? extends Boolean>>> {

    /* JADX INFO: renamed from: a */
    public static final C24247F f81934a = new C24247F(2);

    @Override // p803oi.InterfaceC21237p
    public final C24260a<InterfaceC8529f<? extends Boolean>> invoke(C24260a<InterfaceC8529f<? extends Boolean>> c24260a, C24260a<InterfaceC8529f<? extends Boolean>> c24260a2) {
        String str;
        InterfaceC8529f interfaceC8529f;
        C24260a<InterfaceC8529f<? extends Boolean>> c24260a3 = c24260a;
        C24260a<InterfaceC8529f<? extends Boolean>> c24260a4 = c24260a2;
        if (c24260a3 == null || (str = c24260a3.f81952a) == null) {
            str = c24260a4.f81952a;
        }
        if (c24260a3 == null || (interfaceC8529f = c24260a3.f81953b) == null) {
            interfaceC8529f = c24260a4.f81953b;
        }
        return new C24260a<>(str, interfaceC8529f);
    }
}
