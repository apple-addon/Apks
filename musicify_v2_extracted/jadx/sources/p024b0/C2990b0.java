package p024b0;

import kotlin.Unit;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: b0.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2990b0 implements q {
    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        p pVar = (p) obj;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n.C(pVar) ? 4 : 2;
        }
        if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 19) != 18)) {
            pVar.invoke(interfaceC6988n, Integer.valueOf(iIntValue & 14));
        } else {
            interfaceC6988n.I();
        }
        return Unit.f62964a;
    }
}
