package p341qc;

import Gj.A;
import O1.p;
import X2.j;
import X2.s;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p135g3.B;
import p135g3.k;
import p135g3.t;
import p236l3.e;
import p236l3.f;
import p254m3.a;
import p302oc.b;
import p308oi.q;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f74194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f74195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f74196c;

    public h(String str, String str2, boolean z10) {
        this.f74194a = z10;
        this.f74195b = str;
        this.f74196c = str2;
    }

    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        E1 e10 = j.f25520e;
        a aVar = ((p114f3.a) interfaceC6988n2.y(e10)).f57863t;
        boolean z10 = this.f74194a;
        f fVar = new f(aVar, new p(z10 ? s.f74260f : s.f74259e), null, null, 124);
        s.a aVar2 = s.a.f25535a;
        e.a(this.f74195b, B.c(aVar2), fVar, 1, interfaceC6988n2, 3072, 0);
        String str = this.f74196c;
        if (str != null && !A.Q(str)) {
            float f10 = ((Context) interfaceC6988n2.y(j.f25517b)).getResources().getConfiguration().fontScale;
            E1 e11 = j.f25516a;
            float fB = O1.h.b(((O1.h) interfaceC6988n2.y(e11)).f14399a);
            boolean z11 = O1.f.a(O1.h.c(((O1.h) interfaceC6988n2.y(e11)).f14399a), b.f67340i) < 0;
            boolean z12 = O1.f.a(fB, s.l * f10) >= 0;
            boolean z13 = O1.f.a(fB, s.f74266m) < 0 && ((double) f10) > 1.0d;
            boolean z14 = z11 && ((double) f10) > 1.0d;
            if (!z10 ? !(!z12 || z14) : !z13) {
                e.a(this.f74196c, t.d(aVar2, 0.0f, s.f74261g, 0.0f, 0.0f, 13), new f(((p114f3.a) interfaceC6988n2.y(e10)).f57849e, new p(z10 ? s.f74260f : s.f74259e), null, null, 124), 1, interfaceC6988n2, 3072, 0);
            }
        }
        return Unit.f62964a;
    }
}
