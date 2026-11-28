package p456Vi;

import bi.C10085x;
import dj.C18167f;
import fj.C18499q;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p128Fj.C1467p;
import p128Fj.C1471t;
import p515Yi.C8008m;
import p803oi.InterfaceC21233l;
import p838qj.C22834E;
import p903uj.AbstractC23607z;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23572d0;
import sj.AbstractC23226q;

/* JADX INFO: renamed from: Vi.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7270u implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24654a;

    /* JADX INFO: renamed from: b */
    public final Object f24655b;

    public /* synthetic */ C7270u(Object obj, int i10) {
        this.f24654a = i10;
        this.f24655b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f24654a) {
            case 0:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9708b((String) this.f24655b, C7237Q.f24588b);
                return Unit.f64582a;
            case 1:
                InterfaceC23572d0 it = (InterfaceC23572d0) obj;
                C19981l.m26525g(it, "it");
                if (it.mo29882b()) {
                    return "*";
                }
                AbstractC23607z type = it.getType();
                C19981l.m26524f(type, "getType(...)");
                String strM24665Y = ((C18499q) this.f24655b).m24665Y(type);
                if (it.mo29883c() == EnumC23596p0.INVARIANT) {
                    return strM24665Y;
                }
                return it.mo29883c() + ' ' + strM24665Y;
            default:
                C18167f it2 = (C18167f) obj;
                C19981l.m26525g(it2, "it");
                AbstractC23226q.b bVar = (AbstractC23226q.b) this.f24655b;
                LinkedHashMap linkedHashMap = bVar.f77497b;
                C8008m.a PARSER = C8008m.f27601X;
                C19981l.m26524f(PARSER, "PARSER");
                byte[] bArr = (byte[]) linkedHashMap.get(it2);
                AbstractC23226q abstractC23226q = bVar.f77504i;
                Collection<C8008m> collectionM2521M = bArr != null ? C1471t.m2521M(C1467p.m2507w(new AbstractC23226q.b.a(PARSER, new ByteArrayInputStream(bArr), abstractC23226q))) : C10085x.f36819a;
                ArrayList arrayList = new ArrayList(collectionM2521M.size());
                for (C8008m c8008m : collectionM2521M) {
                    C22834E c22834e = abstractC23226q.f77491b.f76184i;
                    C19981l.m26522d(c8008m);
                    arrayList.add(c22834e.m29141f(c8008m));
                }
                abstractC23226q.mo29515k(it2, arrayList);
                return C0236h.m487h(arrayList);
        }
    }
}
