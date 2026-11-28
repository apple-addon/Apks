package p383sc;

import O0.i;
import S.C2062f1;
import S.C2093u;
import S.O0;
import java.util.List;
import kotlin.Unit;
import p302oc.b;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<k> f75607a;

    public f(List<k> list) {
        this.f75607a = list;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            float f10 = (b.f67343m * 2) + b.f67307C;
            i iVarE = C2062f1.e(i.a.f14365a, 1.0f);
            float f11 = b.f67341j;
            C2093u.a(O0.j(iVarE, f11, 0.0f, f11, f11, 2), null, H0.i.c(-860929686, true, new e(f10, this.f75607a), interfaceC6988n2), interfaceC6988n2, 3078, 6);
        }
        return Unit.f62964a;
    }
}
