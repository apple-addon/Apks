package p375Ri;

import bi.C10083v;
import ci.C10359b;
import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p067D1.C0767v;
import p106Ei.InterfaceC1138e;
import p149Gj.C1732w;
import p168Hi.C2004b;
import p168Hi.C2034z;
import p210Ji.C2932d;
import p210Ji.C2933e;
import p231Ki.C3375t;
import p354Qi.C4813c;
import p354Qi.C4819i;
import p435Ui.InterfaceC6853n;
import p738kj.C19955d;
import p803oi.InterfaceC21233l;
import tj.C23360c;

/* JADX INFO: renamed from: Ri.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5473p implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final C5479v f18665a;

    /* JADX INFO: renamed from: b */
    public final C4819i f18666b;

    public C5473p(C4819i c4819i, C5479v c5479v) {
        this.f18665a = c5479v;
        this.f18666b = c4819i;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C18167f name = (C18167f) obj;
        C19981l.m26525g(name, "name");
        C5479v c5479v = this.f18665a;
        boolean zContains = c5479v.f18677r.invoke().contains(name);
        InterfaceC1138e interfaceC1138e = c5479v.f18673n;
        C4819i c4819i = this.f18666b;
        if (zContains) {
            C4813c c4813c = c4819i.f16106a;
            C18163b c18163bM26452f = C19955d.m26452f(interfaceC1138e);
            C19981l.m26522d(c18163bM26452f);
            C18163b c18163bM24162d = c18163bM26452f.m24162d(name);
            C2932d c2932d = c4813c.f16072b;
            c2932d.getClass();
            String strM2971C = C1732w.m2971C(c18163bM24162d.f58403b.f58406a.f58409a, '.', '$');
            C18164c c18164c = c18163bM24162d.f58402a;
            if (!c18164c.f58406a.m24175c()) {
                strM2971C = c18164c.f58406a.f58409a + '.' + strM2971C;
            }
            Class clsM4763i = C2933e.m4763i((ClassLoader) c2932d.f9522a, strM2971C);
            C3375t c3375t = clsM4763i != null ? new C3375t(clsM4763i) : null;
            if (c3375t != null) {
                C5471n c5471n = new C5471n(c4819i, interfaceC1138e, c3375t, null);
                c4819i.f16106a.f16089s.getClass();
                return c5471n;
            }
        } else if (c5479v.f18678s.invoke().contains(name)) {
            C10359b c10359bM565i = C0354c.m565i();
            c4819i.f16106a.f16094x.mo26891d(interfaceC1138e, name, c10359bM565i, c4819i);
            C10359b c10359bM560d = C0354c.m560d(c10359bM565i);
            int iMo1339d = c10359bM560d.mo1339d();
            if (iMo1339d != 0) {
                if (iMo1339d == 1) {
                    return (InterfaceC1138e) C10083v.m14470z0(c10359bM560d);
                }
                throw new IllegalStateException(("Multiple classes with same name are generated: " + c10359bM560d).toString());
            }
        } else {
            InterfaceC6853n interfaceC6853n = c5479v.f18679t.invoke().get(name);
            if (interfaceC6853n != null) {
                C23360c c23360c = c4819i.f16106a.f16071a;
                C2004b c2004b = new C2004b(c5479v, 1);
                c23360c.getClass();
                C23360c.h hVar = new C23360c.h(c23360c, c2004b);
                C4813c c4813c2 = c4819i.f16106a;
                return C2034z.m3361U(c4813c2.f16071a, c5479v.f18673n, name, hVar, C0767v.m1397i(c4819i, interfaceC6853n), c4813c2.f16080j.m4774a(interfaceC6853n));
            }
        }
        return null;
    }
}
