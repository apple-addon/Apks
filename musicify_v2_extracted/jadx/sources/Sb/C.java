package Sb;

import S.InterfaceC2050b1;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<p308oi.p<InterfaceC6988n, Integer, Unit>> f19372a;

    /* JADX WARN: Multi-variable type inference failed */
    public C(List<? extends p308oi.p<? super InterfaceC6988n, ? super Integer, Unit>> list) {
        this.f19372a = list;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2050b1 TopAppBar = interfaceC2050b1;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(TopAppBar, "$this$TopAppBar");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            Iterator<T> it = this.f19372a.iterator();
            while (it.hasNext()) {
                ((p308oi.p) it.next()).invoke(interfaceC6988n2, 0);
            }
        }
        return Unit.f62964a;
    }
}
