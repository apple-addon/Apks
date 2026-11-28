package Sb;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M1 implements p308oi.q<p507z1.X, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f19635a;

    public M1(String str) {
        this.f19635a = str;
    }

    @Override // p308oi.q
    public final Unit invoke(p507z1.X x10, InterfaceC6988n interfaceC6988n, Integer num) {
        p507z1.X style = x10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(style, "style");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(style) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p446w0.S5.b(this.f19635a, null, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, style, interfaceC6988n2, 0, (iIntValue << 21) & 29360128, 131066);
        }
        return Unit.f62964a;
    }
}
