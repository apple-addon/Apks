package p456Vi;

import bi.C10085x;
import dj.C18167f;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p128Fj.C1467p;
import p128Fj.C1471t;
import p515Yi.C8003h;
import p803oi.InterfaceC21233l;
import p838qj.C22834E;
import sj.AbstractC23226q;
import sj.C23231v;

/* JADX INFO: renamed from: Vi.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7269t implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24652a;

    /* JADX INFO: renamed from: b */
    public final Object f24653b;

    public /* synthetic */ C7269t(Object obj, int i10) {
        this.f24652a = i10;
        this.f24653b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f24652a) {
            case 0:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9708b((String) this.f24653b, C7237Q.f24588b);
                return Unit.f64582a;
            default:
                C18167f it = (C18167f) obj;
                C19981l.m26525g(it, "it");
                AbstractC23226q.b bVar = (AbstractC23226q.b) this.f24653b;
                LinkedHashMap linkedHashMap = bVar.f77496a;
                C8003h.a PARSER = C8003h.f27533X;
                C19981l.m26524f(PARSER, "PARSER");
                byte[] bArr = (byte[]) linkedHashMap.get(it);
                AbstractC23226q abstractC23226q = bVar.f77504i;
                Collection<C8003h> collectionM2521M = bArr != null ? C1471t.m2521M(C1467p.m2507w(new AbstractC23226q.b.a(PARSER, new ByteArrayInputStream(bArr), abstractC23226q))) : C10085x.f36819a;
                ArrayList arrayList = new ArrayList(collectionM2521M.size());
                for (C8003h c8003h : collectionM2521M) {
                    C22834E c22834e = abstractC23226q.f77491b.f76184i;
                    C19981l.m26522d(c8003h);
                    C23231v c23231vM29140e = c22834e.m29140e(c8003h);
                    if (!abstractC23226q.mo29520r(c23231vM29140e)) {
                        c23231vM29140e = null;
                    }
                    if (c23231vM29140e != null) {
                        arrayList.add(c23231vM29140e);
                    }
                }
                abstractC23226q.mo29514j(it, arrayList);
                return C0236h.m487h(arrayList);
        }
    }
}
