package p408Ta;

import bi.C10055G;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p388Sa.C5814s;
import p430Ub.EnumC6730a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p869s7.C23089G;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ta.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6414i0 implements InterfaceC21238q<String, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f21573a;

    public C6414i0(boolean z10) {
        this.f21573a = z10;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(String str, InterfaceC25604n interfaceC25604n, Integer num) {
        String message = str;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(message, "message");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(message) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            boolean z10 = this.f21573a;
            EnumC6730a enumC6730a = z10 ? EnumC6730a.REVEAL : EnumC6730a.STATIC;
            Map mapM14318o = C10055G.m14318o(new Pair("inline_music_sparkle", C23089G.m29395b(interfaceC25604n2)));
            interfaceC25604n2.mo31810P(1258720009);
            boolean z11 = (iIntValue & 14) == 4;
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (z11 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5814s(message, 1);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C23089G.m29394a(null, message, 5, 1, enumC6730a, z10, mapM14318o, (InterfaceC21222a) objMo31795A, interfaceC25604n2, ((iIntValue << 3) & 112) | 3072, 129);
        }
        return Unit.f64582a;
    }
}
