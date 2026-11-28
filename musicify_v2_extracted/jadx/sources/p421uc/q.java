package p421uc;

import X2.C2699a;
import X2.C2704f;
import X2.D;
import X2.F;
import X2.s;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p135g3.B;
import p135g3.z;
import p236l3.e;
import p254m3.a;
import p302oc.c;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements p308oi.q<z, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f76671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f76672c;

    public q(int i10, String str, a aVar) {
        this.f76670a = i10;
        this.f76671b = str;
        this.f76672c = aVar;
    }

    @Override // p308oi.q
    public final Unit invoke(z zVar, InterfaceC6988n interfaceC6988n, Integer num) {
        z Row = zVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Row, "$this$Row");
        C2699a c2699a = new C2699a(this.f76670a);
        s sVarH = B.h(s.a.f25535a);
        a aVar = this.f76672c;
        C2704f c2704f = new C2704f(new F(aVar));
        String str = this.f76671b;
        D.a(c2699a, str, sVarH, 0, c2704f, interfaceC6988n2, 32768, 8);
        e.a(str, null, c.a(c.f67360e, aVar, interfaceC6988n2, 4), 1, interfaceC6988n2, 3072, 2);
        return Unit.f62964a;
    }
}
