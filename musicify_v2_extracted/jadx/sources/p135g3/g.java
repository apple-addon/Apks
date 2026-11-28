package p135g3;

import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58563a;

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f58563a) {
            case 0:
                ((o) obj).f58575e = ((C4987a.b) obj2).f58555a;
                break;
            default:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    interfaceC6988n.I();
                }
                break;
        }
        return Unit.f62964a;
    }
}
