package p421uc;

import Gj.A;
import X2.j;
import X2.s;
import Y2.e;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p114f3.a;
import p135g3.B;
import p135g3.D;
import p135g3.k;
import p236l3.f;
import p302oc.b;
import p302oc.c;
import p308oi.q;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f76648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f76649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f76650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f76651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f76652e;

    public n(String str, String str2, String str3, boolean z10, e eVar) {
        this.f76648a = str;
        this.f76649b = str2;
        this.f76650c = str3;
        this.f76651d = z10;
        this.f76652e = eVar;
    }

    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        interfaceC6988n2.P(-680862786);
        s.a aVar = s.a.f25535a;
        String str = this.f76648a;
        if (str != null) {
            p236l3.e.a(str, aVar, c.a(c.f67363h, ((a) interfaceC6988n2.y(j.f25520e)).f57849e, interfaceC6988n2, 0), 1, interfaceC6988n2, 3120, 0);
        }
        interfaceC6988n2.J();
        f fVar = c.f67357b;
        E1 e10 = j.f25520e;
        f fVarA = c.a(fVar, ((a) interfaceC6988n2.y(e10)).f57863t, interfaceC6988n2, 0);
        String str2 = this.f76650c;
        p236l3.e.a(this.f76649b, aVar, fVarA, (str2 == null || A.Q(str2)) ? 2 : 1, interfaceC6988n2, 48, 0);
        interfaceC6988n2.P(-680838207);
        if (str2 != null && !A.Q(str2)) {
            p236l3.e.a(this.f76650c, aVar, c.a(c.f67356a, ((a) interfaceC6988n2.y(e10)).f57849e, interfaceC6988n2, 0), 1, interfaceC6988n2, 3120, 0);
        }
        interfaceC6988n2.J();
        D.a(B.d(aVar, b.f67328X), interfaceC6988n2, 0);
        G.b(this.f76651d, null, this.f76652e, interfaceC6988n2, 0);
        return Unit.f62964a;
    }
}
