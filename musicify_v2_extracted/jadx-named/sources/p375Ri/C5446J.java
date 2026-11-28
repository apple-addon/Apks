package p375Ri;

import bi.C10083v;
import dj.C18167f;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1150k;
import p354Qi.C4819i;
import p456Vi.C7237Q;
import p456Vi.C7245Z;
import p659gj.C18789h;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ri.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5446J implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18570a;

    /* JADX INFO: renamed from: b */
    public final Object f18571b;

    public /* synthetic */ C5446J(Object obj, int i10) {
        this.f18570a = i10;
        this.f18571b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f18571b;
        switch (this.f18570a) {
            case 0:
                C18167f name = (C18167f) obj;
                C19981l.m26525g(name, "name");
                ArrayList arrayList = new ArrayList();
                AbstractC5448L abstractC5448L = (AbstractC5448L) obj2;
                C0236h.m484e(arrayList, abstractC5448L.f18579g.invoke(name));
                abstractC5448L.mo8077n(name, arrayList);
                InterfaceC1150k interfaceC1150kMo8071q = abstractC5448L.mo8071q();
                int i10 = C18789h.f60434a;
                if (C18789h.m24938n(interfaceC1150kMo8071q, EnumC1140f.ANNOTATION_CLASS)) {
                    return C10083v.m14426M0(arrayList);
                }
                C4819i c4819i = abstractC5448L.f18574b;
                return C10083v.m14426M0(c4819i.f16106a.f16088r.m9705c(c4819i, arrayList));
            default:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9708b((String) obj2, C7237Q.f24588b);
                return Unit.f64582a;
        }
    }
}
