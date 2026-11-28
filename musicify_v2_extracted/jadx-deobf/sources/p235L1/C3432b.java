package p235L1;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3078j;
import p343Q7.C4746e;
import p561b3.C9758a;
import p651g3.C18641a;
import p803oi.InterfaceC21237p;
import p822q0.C21800g1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: L1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3432b implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11485a;

    public /* synthetic */ C3432b(int i10) {
        this.f11485a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11485a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C21800g1.m28488c(null, 0L, 0L, 0L, 0L, 0, false, 0, null, null, interfaceC25604n, 6);
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            case 1:
                String title = (String) obj;
                String message = (String) obj2;
                C19981l.m26525g(title, "title");
                C19981l.m26525g(message, "message");
                return new C4746e(C4746e.a.MLI_CONNECTIVITY, title, message, null, null, null, null, null, null, null, 2036);
            case 2:
                ((C9758a) obj).f35546e = ((C18641a.a) obj2).f60109a;
                return Unit.f64582a;
            default:
                return Integer.valueOf(((C3078j) obj2).f9991a);
        }
    }
}
