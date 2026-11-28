package p135g3;

import K1.h;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58590a;

    public /* synthetic */ v(int i10) {
        this.f58590a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f58590a) {
            case 0:
                ((p) obj).f58579f = ((C4987a.b) obj2).f58555a;
                return Unit.f62964a;
            case 1:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            default:
                return Integer.valueOf(((h) obj2).f9874a);
        }
    }
}
