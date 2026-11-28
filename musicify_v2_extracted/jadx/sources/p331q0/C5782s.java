package p331q0;

import kotlin.Unit;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: q0.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5782s implements q {
    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        N0 n10 = (N0) obj;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n.O(n10) ? 4 : 2;
        }
        if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 19) != 18)) {
            K0.b(n10, null, null, interfaceC6988n, iIntValue & 14);
        } else {
            interfaceC6988n.I();
        }
        return Unit.f62964a;
    }
}
