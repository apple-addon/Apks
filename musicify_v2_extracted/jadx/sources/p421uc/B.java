package p421uc;

import Gj.A;
import O1.f;
import O1.h;
import X2.j;
import X2.s;
import Y2.e;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p114f3.a;
import p135g3.D;
import p135g3.k;
import p302oc.b;
import p302oc.c;
import p308oi.q;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f76539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f76540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f76541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f76542d;

    public B(String str, String str2, boolean z10, e eVar) {
        this.f76539a = str;
        this.f76540b = str2;
        this.f76541c = z10;
        this.f76542d = eVar;
    }

    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        boolean z10 = f.a(h.b(((h) interfaceC6988n2.y(j.f25516a)).f14399a), b.f67337f) >= 0;
        interfaceC6988n2.P(-727302261);
        if (z10) {
            s.a aVar = s.a.f25535a;
            p236l3.f fVar = c.f67361f;
            E1 e10 = j.f25520e;
            p236l3.f fVarA = c.a(fVar, ((a) interfaceC6988n2.y(e10)).f57863t, interfaceC6988n2, 4);
            String str = this.f76540b;
            p236l3.e.a(this.f76539a, aVar, fVarA, (str == null || A.Q(str)) ? 2 : 1, interfaceC6988n2, 48, 0);
            interfaceC6988n2.P(-727291819);
            if (str != null && !A.Q(str)) {
                p236l3.e.a(this.f76540b, aVar, c.a(c.f67362g, ((a) interfaceC6988n2.y(e10)).f57849e, interfaceC6988n2, 4), 1, interfaceC6988n2, 3120, 0);
            }
            interfaceC6988n2.J();
            D.a(p135g3.B.d(aVar, 4), interfaceC6988n2, 0);
        }
        interfaceC6988n2.J();
        G.b(this.f76541c, null, this.f76542d, interfaceC6988n2, 0);
        return Unit.f62964a;
    }
}
