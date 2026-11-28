package Ta;

import Sa.C2144s;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i0 implements p308oi.q<String, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f21308a;

    public i0(boolean z10) {
        this.f21308a = z10;
    }

    @Override // p308oi.q
    public final Unit invoke(String str, InterfaceC6988n interfaceC6988n, Integer num) {
        String message = str;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(message, "message");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(message) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            boolean z10 = this.f21308a;
            Ub.a aVar = z10 ? Ub.a.REVEAL : Ub.a.STATIC;
            Map mapO = p042bi.G.o(new Pair("inline_music_sparkle", p378s7.G.b(interfaceC6988n2)));
            interfaceC6988n2.P(1258720009);
            boolean z11 = (iIntValue & 14) == 4;
            Object objA = interfaceC6988n2.A();
            if (z11 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C2144s(message, 1);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            p378s7.G.a(null, message, 5, 1, aVar, z10, mapO, (p308oi.a) objA, interfaceC6988n2, ((iIntValue << 3) & 112) | 3072, 129);
        }
        return Unit.f62964a;
    }
}
