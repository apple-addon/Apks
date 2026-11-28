package Vi;

import Ei.e0;
import Hi.C1202a;
import Ri.C2039s;
import java.util.List;
import kotlin.Unit;
import p426uj.AbstractC6314f;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: Vi.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2627y implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24340b;

    public /* synthetic */ C2627y(Object obj, int i10) {
        this.f24339a = i10;
        this.f24340b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f24339a) {
            case 0:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                C2611h c2611h = Q.f24269b;
                function.a((String) this.f24340b, c2611h, c2611h, c2611h, c2611h);
                break;
            default:
                AbstractC6314f.a supertypes = (AbstractC6314f.a) obj;
                kotlin.jvm.internal.l.g(supertypes, "supertypes");
                AbstractC6314f abstractC6314f = (AbstractC6314f) this.f24340b;
                e0 e0VarK = abstractC6314f.k();
                C1202a c1202a = new C1202a(abstractC6314f, 3);
                C2039s c2039s = new C2039s(abstractC6314f, 1);
                List list = supertypes.f77048a;
                e0VarK.a(abstractC6314f, list, c1202a, c2039s);
                if (list.isEmpty()) {
                    AbstractC6333z abstractC6333zH = abstractC6314f.h();
                    List listL = abstractC6333zH != null ? Bd.c.l(abstractC6333zH) : null;
                    if (listL == null) {
                        listL = p042bi.x.f36258a;
                    }
                    list = listL;
                }
                List<AbstractC6333z> listM0 = list instanceof List ? (List) list : null;
                if (listM0 == null) {
                    listM0 = p042bi.v.M0(list);
                }
                List<AbstractC6333z> listM = abstractC6314f.m(listM0);
                kotlin.jvm.internal.l.g(listM, "<set-?>");
                supertypes.f77049b = listM;
                break;
        }
        return Unit.f62964a;
    }
}
