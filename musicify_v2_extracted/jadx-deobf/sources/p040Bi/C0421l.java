package p040Bi;

import dj.C18164c;
import dj.C18167f;
import fj.C18499q;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p168Hi.C1990N;
import p271Mi.EnumC3767c;
import p456Vi.C7237Q;
import p456Vi.C7245Z;
import p456Vi.C7257h;
import p782nj.AbstractC20886a;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Bi.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0421l implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1446a;

    /* JADX INFO: renamed from: b */
    public final Object f1447b;

    public /* synthetic */ C0421l(Object obj, int i10) {
        this.f1446a = i10;
        this.f1447b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f1446a) {
            case 0:
                C18167f c18167f = (C18167f) obj;
                C1990N c1990nM780l = ((AbstractC0422m) this.f1447b).m780l();
                C18164c c18164c = C0428s.f1476l;
                InterfaceC20897l interfaceC20897lMo1840l = c1990nM780l.mo1817o0(c18164c).mo1840l();
                if (interfaceC20897lMo1840l == null) {
                    AbstractC0422m.m765a(11);
                    throw null;
                }
                InterfaceC1144h interfaceC1144hMo8065g = ((AbstractC20886a) interfaceC20897lMo1840l).mo8065g(c18167f, EnumC3767c.FROM_BUILTINS);
                if (interfaceC1144hMo8065g == null) {
                    throw new AssertionError("Built-in class " + c18164c.m24168a(c18167f) + " is not found");
                }
                if (interfaceC1144hMo8065g instanceof InterfaceC1138e) {
                    return (InterfaceC1138e) interfaceC1144hMo8065g;
                }
                throw new AssertionError("Must be a class descriptor " + c18167f + ", but was " + interfaceC1144hMo8065g);
            case 1:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                C7257h c7257h = C7237Q.f24588b;
                function.m9707a((String) this.f1447b, c7257h, c7257h, c7257h);
                return Unit.f64582a;
            default:
                AbstractC23607z abstractC23607z = (AbstractC23607z) obj;
                C19981l.m26522d(abstractC23607z);
                return ((C18499q) this.f1447b).m24665Y(abstractC23607z);
        }
    }
}
