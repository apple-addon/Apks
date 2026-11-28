package L1;

import K1.j;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p135g3.C4987a;
import p308oi.p;
import p331q0.g1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11359a;

    public /* synthetic */ b(int i10) {
        this.f11359a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11359a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    g1.c(null, 0L, 0L, 0L, 0L, 0, false, 0, null, null, interfaceC6988n, 6);
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            case 1:
                String title = (String) obj;
                String message = (String) obj2;
                l.g(title, "title");
                l.g(message, "message");
                return new Q7.e(Q7.e.a.MLI_CONNECTIVITY, title, message, null, null, null, null, null, null, null, 2036);
            case 2:
                ((p027b3.a) obj).f35002e = ((C4987a.C0691a) obj2).f58554a;
                return Unit.f62964a;
            default:
                return Integer.valueOf(((j) obj2).f9879a);
        }
    }
}
