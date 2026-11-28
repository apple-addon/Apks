package p506z0;

import L0.u;
import L0.w;
import kotlin.Unit;
import p042bi.o;
import p308oi.p;
import p507z1.B;
import p507z1.C7025m;
import p507z1.H;
import p507z1.K;

/* JADX INFO: renamed from: z0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6974h implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86032a;

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f86032a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            default:
                B b10 = (B) obj2;
                Boolean boolValueOf = Boolean.valueOf(b10.f86236a);
                u uVar = H.f86247a;
                return o.p(boolValueOf, H.a(new C7025m(b10.f86237b), K.f86277b, (w) obj));
        }
    }
}
