package p421uc;

import Gj.A;
import O1.f;
import O1.h;
import X2.j;
import X2.s;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p114f3.a;
import p135g3.k;
import p135g3.t;
import p236l3.e;
import p302oc.b;
import p302oc.c;
import p308oi.q;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class v implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f76692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f76693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f76694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f76695d;

    public v(float f10, String str, String str2, String str3) {
        this.f76692a = str;
        this.f76693b = f10;
        this.f76694c = str2;
        this.f76695d = str3;
    }

    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        int i10;
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        E1 e10 = j.f25516a;
        float fB = h.b(((h) interfaceC6988n2.y(e10)).f14399a);
        float f10 = b.f67336e;
        int i11 = 1;
        boolean z10 = f.a(fB, f10) < 0;
        interfaceC6988n2.P(766860198);
        s.a aVar = s.a.f25535a;
        String str = this.f76692a;
        if (str == null || this.f76693b >= 1.8d || z10) {
            i10 = 4;
        } else {
            i10 = 4;
            e.a(str, t.d(aVar, 0.0f, 0.0f, b.f67348r, 0.0f, 11), c.a(c.f67363h, ((a) interfaceC6988n2.y(j.f25520e)).f57849e, interfaceC6988n2, 4), 1, interfaceC6988n2, 3072, 0);
        }
        interfaceC6988n2.J();
        int iA = f.a(h.b(((h) interfaceC6988n2.y(e10)).f14399a), f10);
        String str2 = this.f76694c;
        if (iA >= 0 && (str2 == null || A.Q(str2))) {
            i11 = 2;
        }
        int i12 = i11;
        int i13 = i10;
        s sVarD = t.d(aVar, 0.0f, 0.0f, b.f67348r, 0.0f, 11);
        p236l3.f fVar = c.f67357b;
        E1 e11 = j.f25520e;
        e.a(this.f76695d, sVarD, c.a(fVar, ((a) interfaceC6988n2.y(e11)).f57863t, interfaceC6988n2, i13), i12, interfaceC6988n2, 0, 0);
        if (str2 != null && !A.Q(str2) && !z10) {
            e.a(this.f76694c, aVar, c.a(c.f67356a, ((a) interfaceC6988n2.y(e11)).f57849e, interfaceC6988n2, i13), 1, interfaceC6988n2, 3120, 0);
        }
        return Unit.f62964a;
    }
}
