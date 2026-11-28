package p019Aj;

import bi.C10083v;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p040Bi.C0427r;
import p040Bi.C0428s;
import p067D1.C0748c;
import p106Ei.C1167u;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1157n0;
import p333Pi.C4672e;
import p738kj.C19955d;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23554O;
import p903uj.C23561W;
import p903uj.C23590m0;

/* JADX INFO: renamed from: Aj.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0158m implements InterfaceC0151f {

    /* JADX INFO: renamed from: a */
    public static final C0158m f496a = new C0158m();

    @Override // p019Aj.InterfaceC0151f
    /* JADX INFO: renamed from: a */
    public final String mo329a(C4672e c4672e) {
        return InterfaceC0151f.a.m336a(this, c4672e);
    }

    @Override // p019Aj.InterfaceC0151f
    /* JADX INFO: renamed from: b */
    public final boolean mo330b(C4672e c4672e) {
        AbstractC23547H abstractC23547HM29869b;
        InterfaceC1157n0 interfaceC1157n0 = c4672e.mo1855g().get(1);
        C0427r.b bVar = C0427r.f1460d;
        C19981l.m26522d(interfaceC1157n0);
        InterfaceC1108D interfaceC1108DM26456j = C19955d.m26456j(interfaceC1157n0);
        bVar.getClass();
        InterfaceC1138e interfaceC1138eM1964a = C1167u.m1964a(interfaceC1108DM26456j, C0428s.a.f1499R);
        if (interfaceC1138eM1964a == null) {
            abstractC23547HM29869b = null;
        } else {
            C23561W.f78775b.getClass();
            C23561W c23561w = C23561W.f78776c;
            List<InterfaceC1143g0> parameters = interfaceC1138eM1964a.mo1227i().getParameters();
            C19981l.m26524f(parameters, "getParameters(...)");
            Object objM14470z0 = C10083v.m14470z0(parameters);
            C19981l.m26524f(objM14470z0, "single(...)");
            abstractC23547HM29869b = C23542C.m29869b(c23561w, interfaceC1138eM1964a, C0354c.m568l(new C23554O((InterfaceC1143g0) objM14470z0)));
        }
        if (abstractC23547HM29869b == null) {
            return false;
        }
        AbstractC23607z type = interfaceC1157n0.getType();
        C19981l.m26524f(type, "getType(...)");
        return C0748c.m1377r(abstractC23547HM29869b, C23590m0.m29949g(type, false));
    }

    @Override // p019Aj.InterfaceC0151f
    public final String getDescription() {
        return "second parameter must be of type KProperty<*> or its supertype";
    }
}
