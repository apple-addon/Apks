package p073D7;

import bi.C10076o;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p234L0.C3428u;
import p234L0.InterfaceC3430w;
import p803oi.InterfaceC21237p;
import p985z1.C25650H;
import p985z1.C25672c;

/* JADX INFO: renamed from: D7.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0805k implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2709a;

    public /* synthetic */ C0805k(int i10) {
        this.f2709a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2709a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                List groupRowIds = (List) obj2;
                C19981l.m26525g(groupRowIds, "groupRowIds");
                return new InterfaceC0804j.a(iIntValue, groupRowIds);
            default:
                C25672c c25672c = (C25672c) obj2;
                String str = c25672c.f88265b;
                C3428u c3428u = C25650H.f88163b;
                return C10076o.m14386p(str, C25650H.m31963a(c25672c.f88264a, c3428u, (InterfaceC3430w) obj));
        }
    }
}
