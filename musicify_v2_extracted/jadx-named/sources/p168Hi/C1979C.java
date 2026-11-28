package p168Hi;

import bi.C10083v;
import dj.C18167f;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p271Mi.EnumC3767c;
import p375Ri.AbstractC5448L;
import p782nj.AbstractC20888c;
import p782nj.C20889d;
import p782nj.C20896k;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Hi.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1979C implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6387a;

    /* JADX INFO: renamed from: b */
    public final Object f6388b;

    public /* synthetic */ C1979C(Object obj, int i10) {
        this.f6387a = i10;
        this.f6388b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f6387a) {
            case 0:
                return (List) this.f6388b;
            default:
                C20889d kindFilter = C20889d.f67770m;
                InterfaceC20897l.f67793a.getClass();
                C20896k c20896k = C20896k.f67792a;
                AbstractC5448L abstractC5448L = (AbstractC5448L) this.f6388b;
                abstractC5448L.getClass();
                C19981l.m26525g(kindFilter, "kindFilter");
                EnumC3767c enumC3767c = EnumC3767c.WHEN_GET_ALL_DESCRIPTORS;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (kindFilter.m27460a(C20889d.f67769l)) {
                    for (C18167f c18167f : abstractC5448L.mo8066h(kindFilter, c20896k)) {
                        c20896k.invoke(c18167f);
                        C0236h.m484e(linkedHashSet, abstractC5448L.mo8065g(c18167f, enumC3767c));
                    }
                }
                boolean zM27460a = kindFilter.m27460a(C20889d.f67766i);
                List<AbstractC20888c> list = kindFilter.f67777a;
                if (zM27460a && !list.contains(AbstractC20888c.a.f67757a)) {
                    for (C18167f c18167f2 : abstractC5448L.mo8067i(kindFilter, c20896k)) {
                        c20896k.invoke(c18167f2);
                        linkedHashSet.addAll(abstractC5448L.mo3367f(c18167f2, enumC3767c));
                    }
                }
                if (kindFilter.m27460a(C20889d.f67767j) && !list.contains(AbstractC20888c.a.f67757a)) {
                    for (C18167f c18167f3 : abstractC5448L.mo8070o(kindFilter)) {
                        c20896k.invoke(c18167f3);
                        linkedHashSet.addAll(abstractC5448L.mo3365b(c18167f3, enumC3767c));
                    }
                }
                return C10083v.m14426M0(linkedHashSet);
        }
    }
}
