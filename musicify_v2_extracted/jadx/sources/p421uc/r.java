package p421uc;

import H0.i;
import X2.s;
import kotlin.Unit;
import p135g3.B;
import p135g3.y;
import p254m3.a;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f76674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f76675c;

    public r(int i10, String str, a aVar) {
        this.f76673a = i10;
        this.f76674b = str;
        this.f76675c = aVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            s sVarH = B.h(s.a.f25535a);
            a aVar = this.f76675c;
            y.a(sVarH, 0, 1, i.c(-232265883, true, new q(this.f76673a, this.f76674b, aVar), interfaceC6988n2), interfaceC6988n2, 3072, 2);
        }
        return Unit.f62964a;
    }
}
