package p456Vi;

import bi.C10083v;
import bi.C10085x;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p106Ei.InterfaceC1139e0;
import p168Hi.C2002a;
import p375Ri.C5476s;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23575f;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Vi.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7274y implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24658a;

    /* JADX INFO: renamed from: b */
    public final Object f24659b;

    public /* synthetic */ C7274y(Object obj, int i10) {
        this.f24658a = i10;
        this.f24659b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f24658a) {
            case 0:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                C7257h c7257h = C7237Q.f24588b;
                function.m9707a((String) this.f24659b, c7257h, c7257h, c7257h, c7257h);
                break;
            default:
                AbstractC23575f.a supertypes = (AbstractC23575f.a) obj;
                C19981l.m26525g(supertypes, "supertypes");
                AbstractC23575f abstractC23575f = (AbstractC23575f) this.f24659b;
                InterfaceC1139e0 interfaceC1139e0Mo1238k = abstractC23575f.mo1238k();
                C2002a c2002a = new C2002a(abstractC23575f, 3);
                C5476s c5476s = new C5476s(abstractC23575f, 1);
                List list = supertypes.f78804a;
                interfaceC1139e0Mo1238k.mo1872a(abstractC23575f, list, c2002a, c5476s);
                if (list.isEmpty()) {
                    AbstractC23607z abstractC23607zMo3344h = abstractC23575f.mo3344h();
                    List listM568l = abstractC23607zMo3344h != null ? C0354c.m568l(abstractC23607zMo3344h) : null;
                    if (listM568l == null) {
                        listM568l = C10085x.f36819a;
                    }
                    list = listM568l;
                }
                List<AbstractC23607z> listM14426M0 = list instanceof List ? (List) list : null;
                if (listM14426M0 == null) {
                    listM14426M0 = C10083v.m14426M0(list);
                }
                List<AbstractC23607z> listMo3345m = abstractC23575f.mo3345m(listM14426M0);
                C19981l.m26525g(listMo3345m, "<set-?>");
                supertypes.f78805b = listMo3345m;
                break;
        }
        return Unit.f64582a;
    }
}
